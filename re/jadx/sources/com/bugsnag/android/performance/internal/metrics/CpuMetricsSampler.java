package com.bugsnag.android.performance.internal.metrics;

import android.os.SystemClock;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CpuMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class CpuMetricsSampler {
    public double previousCpuTime;
    public double previousUptime;
    public final ProcStatReader.Stat stat;
    public final ProcStatReader statReader;

    public CpuMetricsSampler(int i2, int i3) {
        this(ExternalValue$$ExternalSyntheticOutline0.m("/proc/", i2, "/task/", i3, "/stat"));
    }

    public CpuMetricsSampler(String statFile) {
        Intrinsics.checkNotNullParameter(statFile, "statFile");
        this.statReader = new ProcStatReader(statFile);
        this.stat = new ProcStatReader.Stat();
    }

    public final double sampleCpuUse() {
        ProcStatReader procStatReader = this.statReader;
        ByteBuffer buffer = procStatReader.buffer;
        ByteBuffer buffer2 = procStatReader.buffer;
        ProcStatReader.Stat target = this.stat;
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            buffer.rewind();
            FileChannel channel = new FileInputStream(procStatReader.path).getChannel();
            try {
                channel.read(buffer);
                CloseableKt.closeFinally(channel, null);
                buffer.rewind();
                while (buffer2.hasRemaining()) {
                    Intrinsics.checkNotNullExpressionValue(buffer2, "buffer");
                    if ((buffer2.get() & 255) == 41) {
                        break;
                    }
                }
                buffer.get();
                Intrinsics.checkNotNullExpressionValue(buffer, "buffer");
                target.state = (char) (buffer.get() & 255);
                buffer.get();
                for (int i2 = 0; i2 < 10; i2++) {
                    while (buffer2.hasRemaining()) {
                        Intrinsics.checkNotNullExpressionValue(buffer2, "buffer");
                        if ((buffer2.get() & 255) == 32) {
                            break;
                        }
                    }
                }
                target.utime = procStatReader.parseLong();
                target.stime = procStatReader.parseLong();
                target.cutime = procStatReader.parseLong();
                target.cstime = procStatReader.parseLong();
                target.counter = (int) procStatReader.parseLong();
                target.priority = (int) procStatReader.parseLong();
                target.timeout = procStatReader.parseLong();
                target.itrealvalue = procStatReader.parseLong();
                target.starttime = procStatReader.parseLong();
                target.vsize = procStatReader.parseLong();
                target.rss = procStatReader.parseLong();
                double dElapsedRealtime = SystemClock.elapsedRealtime() / 1000.0d;
                double d2 = target.utime + target.stime + target.cutime + target.cstime;
                SystemConfig.INSTANCE.getClass();
                double clockTickHz = d2 / SystemConfig.getClockTickHz();
                double d3 = clockTickHz - this.previousCpuTime;
                double d4 = dElapsedRealtime - this.previousUptime;
                this.previousCpuTime = clockTickHz;
                this.previousUptime = dElapsedRealtime;
                double numCores = ((d3 / d4) * 100.0d) / ((double) SystemConfig.getNumCores());
                if (Double.isInfinite(numCores) || Double.isNaN(numCores)) {
                    return 0.0d;
                }
                return numCores;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(channel, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return -1.0d;
        }
    }
}
