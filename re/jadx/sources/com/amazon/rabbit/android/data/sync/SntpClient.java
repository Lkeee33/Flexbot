package com.amazon.rabbit.android.data.sync;

import android.os.SystemClock;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.google.common.base.Ascii;
import dagger.Lazy;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

/* JADX INFO: loaded from: classes28.dex */
public abstract class SntpClient {
    private static final String METRIC_COUNTER_NTP_TIME_USING_CACHED_SKEW_VALUE = "SyncNTPTimeCachedSkewValue";
    private static final String METRIC_COUNTER_NTP_TIME_USING_DEVICE_CACHED_SKEW_VALUE = "SyncNTPTimeCachedDeviceSkewValue";
    public static final String METRIC_COUNTER_SYNC_FAILURE_NTP = "SyncNTPError";
    public static final String METRIC_COUNTER_SYNC_NTP_TIME_SKEW = "SyncNTPTimeSkewCounter";
    public static final String METRIC_SYNC_NTP_TIME_SKEW_VALUE = "SyncNTPTimeSkewValue";
    private static final int NTP_MODE_CLIENT = 3;
    private static final int NTP_PACKET_SIZE = 48;
    private static final int NTP_PORT = 123;
    private static final int NTP_VERSION = 3;
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int ORIGINATE_TIME_OFFSET = 24;
    private static final int RECEIVE_TIME_OFFSET = 32;
    private static final String SERVICE_NAME = "NTP";
    private static final String TAG = "SntpClient";
    protected static final int TIME_SKEW_MAX_DIFF = 300000;
    private static final int TRANSMIT_TIME_OFFSET = 40;
    private long mElapsedTimeAtLastNtpFetch;
    private final Lazy<IRabbitEventClient> mEventClient;
    private SntpAttributeStore mSntpAttributeStore;
    private long mTimeSkew;
    private boolean useNtpCache;
    private static final Object LOCK = new Object();
    private static final long MIN_NTP_UPDATE_FREQ = TimeUnit.HOURS.toMillis(1);
    private static final Random RANDOM = new Random();
    protected static final long CACHED_SKEW_TIME_DIFF = TimeUnit.MINUTES.toMillis(1);

    public SntpClient(SntpAttributeStore sntpAttributeStore, Lazy<IRabbitEventClient> lazy) {
        this.mSntpAttributeStore = sntpAttributeStore;
        this.mEventClient = lazy;
    }

    private String getCurrentHost() {
        return getHosts().get(this.mSntpAttributeStore.getCurrentHostIndex() >= getHosts().size() ? 0 : this.mSntpAttributeStore.getCurrentHostIndex());
    }

    private long read32(byte[] bArr, int i2) {
        int i3 = bArr[i2];
        int i4 = bArr[i2 + 1];
        int i5 = bArr[i2 + 2];
        int i6 = bArr[i2 + 3];
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        return (((long) i3) << 24) + (((long) i4) << 16) + (((long) i5) << 8) + ((long) i6);
    }

    private long readTimeStamp(byte[] bArr, int i2) {
        long j2 = read32(bArr, i2);
        return ((read32(bArr, i2 + 4) * 1000) / 4294967296L) + ((j2 - OFFSET_1900_TO_1970) * 1000);
    }

    private void writeTimeStamp(byte[] bArr, long j2) {
        long j3 = j2 / 1000;
        long j4 = j2 - (j3 * 1000);
        long j5 = j3 + OFFSET_1900_TO_1970;
        bArr[40] = (byte) (j5 >> 24);
        bArr[41] = (byte) (j5 >> 16);
        bArr[42] = (byte) (j5 >> 8);
        bArr[43] = (byte) j5;
        long j6 = (j4 * 4294967296L) / 1000;
        bArr[44] = (byte) (j6 >> 24);
        bArr[45] = (byte) (j6 >> 16);
        bArr[46] = (byte) (j6 >> 8);
        bArr[47] = (byte) RANDOM.nextInt(255);
    }

    public boolean canSkipNTPsync() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.mTimeSkew == 0) {
            return false;
        }
        long j2 = this.mElapsedTimeAtLastNtpFetch;
        return jElapsedRealtime - j2 < MIN_NTP_UPDATE_FREQ && jElapsedRealtime > j2;
    }

    public void emitMetricIfNegative(long j2) {
        if (j2 <= 0) {
            IRabbitEvent iRabbitEventCreate = this.mEventClient.get().create(EventNames.APP_MADE_NETWORKCALL);
            iRabbitEventCreate.addAttribute(EventAttributes.END_TIMESTAMP, Long.toString(j2));
            iRabbitEventCreate.addAttribute(EventAttributes.SERVICE_NAME, getCurrentHost());
            iRabbitEventCreate.addAttribute(EventAttributes.ACTION_SOURCE, getClass().getSimpleName());
            this.mEventClient.get().record(iRabbitEventCreate);
        }
    }

    public abstract List<String> getHosts();

    public abstract int getNtpTimeoutMillis();

    @Deprecated
    public long getTimeSkew() {
        return now().getMillis() - DateTime.now().getMillis();
    }

    public boolean isDeviceTimeSkewed(long j2) {
        return Math.abs(getTimeSkew()) >= 300000 && j2 < 300000;
    }

    public DateTime now() {
        if (this.mTimeSkew != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() + this.mTimeSkew;
            emitMetricIfNegative(jElapsedRealtime);
            DateTime dateTime = new DateTime(jElapsedRealtime);
            if (jElapsedRealtime <= 0) {
                RLog.i(TAG, "sntp client now() call returns value = " + dateTime + ", mTimeSkew = " + this.mTimeSkew + ", SystemClock.elapsedRealtime() = " + SystemClock.elapsedRealtime());
            }
            return dateTime;
        }
        if (this.useNtpCache) {
            long skew = this.mSntpAttributeStore.getSkew();
            if (skew > 0) {
                String str = TAG;
                StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(skew, "We do not have in memory NTP time, using cached skew from preferences. cachedSkew = ", "mTimeSkew = ");
                sbM.append(this.mTimeSkew);
                RLog.i(str, sbM.toString());
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + skew;
                DateTime dateTime2 = new DateTime(jElapsedRealtime2);
                emitMetricIfNegative(jElapsedRealtime2);
                RLog.i(str, "sntp client now() call returns value = " + dateTime2);
                return dateTime2;
            }
        }
        String str2 = TAG;
        RLog.w(str2, "We do not have NTP time, using device time. mTimeSkew = " + this.mTimeSkew);
        DateTime dateTimeNow = DateTime.now();
        RLog.i(str2, "sntp client now() call returns value = " + dateTimeNow);
        return dateTimeNow;
    }

    public boolean requestTime(String str, int i2) throws Throwable {
        IRabbitEvent iRabbitEventCreate = this.mEventClient.get().create(EventNames.APP_MADE_NETWORKCALL);
        iRabbitEventCreate.addAttribute(EventAttributes.NETWORK_CALL_PATH, str);
        iRabbitEventCreate.addAttribute(EventAttributes.NETWORK_CALL_SERVICE, SERVICE_NAME);
        EventMetrics eventMetrics = EventMetrics.DURATION;
        iRabbitEventCreate.startTimer(eventMetrics);
        DatagramSocket datagramSocket = null;
        try {
            try {
                DatagramSocket datagramSocket2 = new DatagramSocket();
                try {
                    datagramSocket2.setSoTimeout(i2);
                    String str2 = TAG;
                    RLog.i(str2, "Getting date from host: " + str);
                    byte[] bArr = new byte[48];
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, InetAddress.getByName(str), 123);
                    bArr[0] = Ascii.ESC;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    writeTimeStamp(bArr, jCurrentTimeMillis);
                    datagramSocket2.send(datagramPacket);
                    DatagramPacket datagramPacket2 = new DatagramPacket(bArr, 48);
                    datagramSocket2.receive(datagramPacket2);
                    long jElapsedRealtime2 = (SystemClock.elapsedRealtime() - jElapsedRealtime) + jCurrentTimeMillis;
                    RLog.i(str2, "Datagram Packet received from NTP server: " + Arrays.toString(datagramPacket2.getData()));
                    long timeStamp = readTimeStamp(bArr, 24);
                    long timeStamp2 = (jElapsedRealtime2 + (((readTimeStamp(bArr, 40) - jElapsedRealtime2) + (readTimeStamp(bArr, 32) - timeStamp)) / 2)) - SystemClock.elapsedRealtime();
                    this.mTimeSkew = timeStamp2;
                    this.mSntpAttributeStore.saveSkew(timeStamp2);
                    SystemClock.elapsedRealtime();
                    iRabbitEventCreate.addSuccessMetric();
                    iRabbitEventCreate.stopTimer(eventMetrics);
                    datagramSocket2.close();
                    this.mElapsedTimeAtLastNtpFetch = SystemClock.elapsedRealtime();
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    datagramSocket = datagramSocket2;
                    iRabbitEventCreate.stopTimer(EventMetrics.DURATION);
                    RLog.e(TAG, "Error syncing NTP from " + str + " with timeout " + i2, e);
                    iRabbitEventCreate.addFailureMetric();
                    iRabbitEventCreate.addAttribute(EventAttributes.NETWORK_CALL_EXCEPTION, e.getClass().getName());
                    iRabbitEventCreate.addAttribute(EventAttributes.ACTION_SOURCE, getClass().getSimpleName());
                    this.mEventClient.get().record(iRabbitEventCreate);
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    datagramSocket = datagramSocket2;
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public boolean syncNTP(MetricEvent metricEvent, int i2) {
        boolean z2;
        synchronized (LOCK) {
            try {
                z2 = canSkipNTPsync() || syncNTPInternal(metricEvent, i2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public boolean syncNTPInternal(MetricEvent metricEvent, int i2) {
        metricEvent.startTimer("SyncNTPTime");
        long timeSkew = getTimeSkew();
        int currentHostIndex = this.mSntpAttributeStore.getCurrentHostIndex() >= getHosts().size() ? 0 : this.mSntpAttributeStore.getCurrentHostIndex();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DateTime dateTimeNow = now();
        boolean z2 = this.mTimeSkew == 0;
        boolean z3 = z2 && this.useNtpCache && this.mSntpAttributeStore.getSkew() > 0;
        for (int i3 = 0; i3 < i2; i3++) {
            if (requestTime(getHosts().get(currentHostIndex), getNtpTimeoutMillis())) {
                metricEvent.incrementCounter(METRIC_COUNTER_SYNC_FAILURE_NTP, 0.0d);
                if (isDeviceTimeSkewed(timeSkew)) {
                    metricEvent.addCounter(METRIC_COUNTER_SYNC_NTP_TIME_SKEW, 1.0d);
                    metricEvent.addCounter(METRIC_SYNC_NTP_TIME_SKEW_VALUE, getTimeSkew());
                } else {
                    metricEvent.addCounter(METRIC_COUNTER_SYNC_NTP_TIME_SKEW, 0.0d);
                }
                if (z2) {
                    long jAbs = Math.abs(now().getMillis() - ((SystemClock.elapsedRealtime() - jElapsedRealtime) + dateTimeNow.getMillis()));
                    if (jAbs > CACHED_SKEW_TIME_DIFF) {
                        if (z3) {
                            metricEvent.addCounter(METRIC_COUNTER_NTP_TIME_USING_CACHED_SKEW_VALUE, jAbs);
                        } else {
                            metricEvent.addCounter(METRIC_COUNTER_NTP_TIME_USING_DEVICE_CACHED_SKEW_VALUE, jAbs);
                        }
                    }
                }
                metricEvent.stopTimer("SyncNTPTime");
                return true;
            }
            currentHostIndex = (currentHostIndex + 1) % getHosts().size();
            this.mSntpAttributeStore.saveCurrentHostIndex(currentHostIndex);
        }
        metricEvent.incrementCounter(METRIC_COUNTER_SYNC_FAILURE_NTP, 1.0d);
        metricEvent.stopTimer("SyncNTPTime");
        return false;
    }

    public LocalDate today() {
        return now().toLocalDate();
    }

    public void useCachedSkew() {
        this.useNtpCache = true;
    }
}
