package com.amazon.client.metrics.thirdparty.transport;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.DeadSystemException;
import android.os.PowerManager;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Log;
import com.amazon.client.metrics.thirdparty.configuration.CodecConfiguration;
import com.amazon.client.metrics.thirdparty.configuration.CodecType;
import com.amazon.client.metrics.thirdparty.configuration.HttpConfiguration;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.client.metrics.thirdparty.configuration.NetworkType;
import com.amazon.device.utils.thirdparty.DeviceUtil;
import com.amazon.device.utils.thirdparty.NetworkManager;
import com.amazon.identity.auth.device.api.AuthenticatedURLConnection;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes23.dex */
public abstract class AbstractHTTPMetricsTransport implements MetricsTransport, TransportStateNotifier {
    protected static final String BATCH_UPLOAD_PATH = "/metricsBatch";
    protected final String TAG = getClass().getSimpleName();
    protected final Context mContext;
    protected final DeviceUtil mDeviceUtil;
    protected final MetricsTransport mFallbackTransport;
    protected final MetricsConfiguration mMetricsConfiguration;
    protected final URL mURL;

    public AbstractHTTPMetricsTransport(Context context, MetricsConfiguration metricsConfiguration, DeviceUtil deviceUtil, MetricsTransport metricsTransport) {
        validate(context, metricsConfiguration, deviceUtil);
        this.mContext = context;
        this.mMetricsConfiguration = metricsConfiguration;
        this.mDeviceUtil = deviceUtil;
        this.mURL = resolveEndpoint();
        this.mFallbackTransport = metricsTransport;
    }

    private PowerManager.WakeLock acquireWakeLock() {
        long wakeLockTimeout = this.mMetricsConfiguration.getHttpConfiguration().getWakeLockTimeout();
        Log.i(this.TAG, "Acquiring wake lock with timeout: " + wakeLockTimeout + "ms");
        PowerManager.WakeLock wakeLockCreateWakeLock = NetworkManager.instance(this.mContext).createWakeLock("HTTPMetricsTransportWakeLock");
        if (wakeLockCreateWakeLock != null) {
            wakeLockCreateWakeLock.setReferenceCounted(false);
            NetworkManager.instance(this.mContext).acquireWakeLock(wakeLockCreateWakeLock, wakeLockTimeout);
        }
        return wakeLockCreateWakeLock;
    }

    private WifiManager.WifiLock acquireWifiLock() {
        Log.i(this.TAG, "Acquiring wifi lock");
        WifiManager.WifiLock wifiLockCreateWifiLock = NetworkManager.instance(this.mContext).createWifiLock("HTTPMetricsTransport");
        NetworkManager.instance(this.mContext).acquireWifiLock(wifiLockCreateWifiLock);
        return wifiLockCreateWifiLock;
    }

    private void addProtobufHeaders(HttpURLConnection httpURLConnection) {
        CodecConfiguration codecConfiguration = this.mMetricsConfiguration.getCodecConfiguration();
        if (codecConfiguration.getCodecType() == CodecType.PROTOCOL_BUFFERS) {
            httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
            httpURLConnection.setRequestProperty(MetricsConfiguration.PROTOCOL_BUFFER_CODEC_FORMAT_HEADER, codecConfiguration.getCodecType().getName());
            httpURLConnection.setRequestProperty(MetricsConfiguration.PROTOCOL_BUFFER_CODEC_VERSION_HEADER, codecConfiguration.getCodecVersion());
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void consumeInputStream(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream errorStream;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (Throwable th) {
                th = th;
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException e2) {
                        Log.e(this.TAG, "IOException closing response InputStream", e2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            errorStream = httpURLConnection.getErrorStream();
        } catch (IOException e3) {
            Log.w(this.TAG, "IOException opening response InputStream", e3);
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream != null) {
            InputStreamReader inputStreamReader2 = new InputStreamReader(errorStream);
            try {
                try {
                    char[] cArr = new char[1024];
                    StringBuilder sb = new StringBuilder();
                    InputStreamReader inputStreamReader3 = new InputStreamReader(errorStream, "UTF-8");
                    int i2 = 0;
                    while (true) {
                        int i3 = inputStreamReader3.read(cArr);
                        if (i3 < 0 || i2 >= 4) {
                            break;
                        }
                        sb.append(cArr, 0, i3);
                        i2++;
                    }
                    Log.i(this.TAG, "Response body: " + sb.toString());
                } catch (IOException e4) {
                    Log.e(this.TAG, "IOException reading response InputStream", e4);
                }
                inputStreamReader = inputStreamReader2;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = inputStreamReader2;
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                throw th;
            }
        }
        if (inputStreamReader != null) {
            try {
                inputStreamReader.close();
            } catch (IOException e5) {
                Log.e(this.TAG, "IOException closing response InputStream", e5);
            }
        }
    }

    private UploadResult handleResponse(HttpURLConnection httpURLConnection) throws Throwable {
        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        consumeInputStream(httpURLConnection);
        if (responseCode != 400 && responseCode != 401) {
            switch (responseCode) {
                case 200:
                case 201:
                case 202:
                    Log.i(this.TAG, "Successfully uploaded metrics data; code: " + responseCode + ", message: " + responseMessage);
                    return new UploadResult(1, responseCode);
                default:
                    switch (responseCode) {
                        case 403:
                        case 404:
                        case 405:
                            break;
                        default:
                            switch (responseCode) {
                                case 500:
                                case 501:
                                case 502:
                                case 503:
                                case 504:
                                    Log.e(this.TAG, "Server error while uploading metrics; code: " + responseCode + ", message: " + responseMessage);
                                    return new UploadResult(4, responseCode);
                                default:
                                    Log.i(this.TAG, "Unexpected response code while uploading metrics; code: " + responseCode + ", message: " + responseMessage);
                                    return new UploadResult(6, responseCode);
                            }
                    }
                    break;
            }
        }
        Log.e(this.TAG, "Client error while uploading metrics; code: " + responseCode + ", message: " + responseMessage);
        return new UploadResult(3, responseCode);
    }

    private void validate(Context context, MetricsConfiguration metricsConfiguration, DeviceUtil deviceUtil) {
        if (context == null) {
            throw new IllegalArgumentException("Context may not be null");
        }
        if (metricsConfiguration == null) {
            throw new IllegalArgumentException("MetricsConfiguration may not be null");
        }
        if (deviceUtil == null) {
            throw new IllegalArgumentException("DeviceUtil may not be null");
        }
    }

    public UploadResult attemptTransmit(byte[] bArr) throws Exception {
        PowerManager.WakeLock wakeLockAcquireWakeLock;
        WifiManager.WifiLock wifiLock;
        WifiManager.WifiLock wifiLockAcquireWifiLock;
        UploadResult uploadResultHandleResponse;
        if (bArr == null || bArr.length == 0) {
            Log.e(this.TAG, "Transmitted metricBatch cannot be null or empty");
            return new UploadResult(8);
        }
        try {
            if (!isWifiAvailable() && !isEthernetAvailable() && !isWANAvailable()) {
                Log.w(this.TAG, "Aborting metrics transmission because there is no usable connection");
                return new UploadResult(7);
            }
            HttpConfiguration httpConfiguration = this.mMetricsConfiguration.getHttpConfiguration();
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    wakeLockAcquireWakeLock = acquireWakeLock();
                    try {
                        wifiLockAcquireWifiLock = acquireWifiLock();
                        try {
                            HttpURLConnection httpURLConnectionOpenConnection = openConnection(this.mURL);
                            httpURLConnectionOpenConnection.setConnectTimeout(httpConfiguration.getConnectTimeout());
                            httpURLConnectionOpenConnection.setReadTimeout(httpConfiguration.getConnectTimeout());
                            httpURLConnectionOpenConnection.setFixedLengthStreamingMode(bArr.length);
                            httpURLConnectionOpenConnection.setDoOutput(true);
                            httpURLConnectionOpenConnection.setRequestMethod("POST");
                            addProtobufHeaders(httpURLConnectionOpenConnection);
                            if (!signRequest(httpURLConnectionOpenConnection)) {
                                uploadResultHandleResponse = new UploadResult(5);
                                httpURLConnectionOpenConnection.disconnect();
                                Log.i(this.TAG, "Manually releasing wifi lock");
                                if (wifiLockAcquireWifiLock != null) {
                                    NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                                }
                                Log.i(this.TAG, "Manually releasing wake lock");
                                if (wakeLockAcquireWakeLock != null) {
                                }
                                return uploadResultHandleResponse;
                            }
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionOpenConnection.getOutputStream());
                            bufferedOutputStream.write(bArr);
                            bufferedOutputStream.flush();
                            uploadResultHandleResponse = handleResponse(httpURLConnectionOpenConnection);
                            httpURLConnectionOpenConnection.disconnect();
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock == null) {
                                return uploadResultHandleResponse;
                            }
                            NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            return uploadResultHandleResponse;
                        } catch (AuthenticatedURLConnection.NoCredentialsException e2) {
                            e = e2;
                            Log.w(this.TAG, "NoCredentialsException thrown while uploading", e);
                            UploadResult uploadResult = new UploadResult(5, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult;
                        } catch (SocketTimeoutException e3) {
                            e = e3;
                            Log.w(this.TAG, "SocketTimeoutException thrown while uploading", e);
                            UploadResult uploadResult2 = new UploadResult(2, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult2;
                        } catch (UnknownHostException e4) {
                            e = e4;
                            Log.w(this.TAG, "UnknownHostException thrown while uploading", e);
                            UploadResult uploadResult3 = new UploadResult(7, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult3;
                        } catch (IOException e5) {
                            e = e5;
                            Log.w(this.TAG, "IOException thrown while uploading", e);
                            if (!isConnectionRefusedError(e)) {
                                UploadResult uploadResult4 = new UploadResult(10, e);
                                if (0 != 0) {
                                    httpURLConnection.disconnect();
                                }
                                Log.i(this.TAG, "Manually releasing wifi lock");
                                if (wifiLockAcquireWifiLock != null) {
                                    NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                                }
                                Log.i(this.TAG, "Manually releasing wake lock");
                                if (wakeLockAcquireWakeLock != null) {
                                    NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                                }
                                return uploadResult4;
                            }
                            Log.w(this.TAG, "IOException is an ECONNREFUSED. Reporting unusable connection.");
                            UploadResult uploadResult5 = new UploadResult(7, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult5;
                        } catch (IllegalStateException e6) {
                            e = e6;
                            Log.w(this.TAG, "IllegalStateException thrown while uploading", e);
                            UploadResult uploadResult6 = new UploadResult(9, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult6;
                        } catch (Exception e7) {
                            e = e7;
                            if (!(e instanceof DeadSystemException)) {
                                throw e;
                            }
                            Log.w(this.TAG, "DeadSystemException thrown while uploading", e);
                            UploadResult uploadResult7 = new UploadResult(6, e);
                            if (0 != 0) {
                                httpURLConnection.disconnect();
                            }
                            Log.i(this.TAG, "Manually releasing wifi lock");
                            if (wifiLockAcquireWifiLock != null) {
                                NetworkManager.instance(this.mContext).releaseWifiLock(wifiLockAcquireWifiLock);
                            }
                            Log.i(this.TAG, "Manually releasing wake lock");
                            if (wakeLockAcquireWakeLock != null) {
                                NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                            }
                            return uploadResult7;
                        }
                    } catch (AuthenticatedURLConnection.NoCredentialsException e8) {
                        e = e8;
                        wifiLockAcquireWifiLock = null;
                    } catch (IllegalStateException e9) {
                        e = e9;
                        wifiLockAcquireWifiLock = null;
                    } catch (SocketTimeoutException e10) {
                        e = e10;
                        wifiLockAcquireWifiLock = null;
                    } catch (UnknownHostException e11) {
                        e = e11;
                        wifiLockAcquireWifiLock = null;
                    } catch (IOException e12) {
                        e = e12;
                        wifiLockAcquireWifiLock = null;
                    } catch (Exception e13) {
                        e = e13;
                        wifiLockAcquireWifiLock = null;
                    } catch (Throwable th) {
                        th = th;
                        wifiLock = null;
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        Log.i(this.TAG, "Manually releasing wifi lock");
                        if (wifiLock != null) {
                            NetworkManager.instance(this.mContext).releaseWifiLock(wifiLock);
                        }
                        Log.i(this.TAG, "Manually releasing wake lock");
                        if (wakeLockAcquireWakeLock != null) {
                            NetworkManager.instance(this.mContext).releaseWakeLock(wakeLockAcquireWakeLock);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (AuthenticatedURLConnection.NoCredentialsException e14) {
                e = e14;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (SocketTimeoutException e15) {
                e = e15;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (UnknownHostException e16) {
                e = e16;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (IOException e17) {
                e = e17;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (IllegalStateException e18) {
                e = e18;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (Exception e19) {
                e = e19;
                wakeLockAcquireWakeLock = null;
                wifiLockAcquireWifiLock = null;
            } catch (Throwable th3) {
                th = th3;
                wakeLockAcquireWakeLock = null;
                wifiLock = null;
            }
        } catch (Exception e20) {
            if (!(e20 instanceof DeadSystemException)) {
                throw e20;
            }
            Log.w(this.TAG, "DeadSystemException thrown while checking network available", e20);
            return new UploadResult(6, e20);
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.MetricsTransport
    public void close() {
    }

    public boolean isConnectionRefusedError(IOException iOException) {
        if (!(iOException instanceof ConnectException)) {
            return false;
        }
        Throwable cause = iOException.getCause();
        if ((cause instanceof ErrnoException) && OsConstants.ECONNREFUSED == ((ErrnoException) cause).errno) {
            return true;
        }
        String message = iOException.getMessage();
        return message != null && message.contains("ECONNREFUSED");
    }

    public boolean isEthernetAvailable() throws IllegalStateException {
        return this.mMetricsConfiguration.getNetworkConfiguration().getNetworkTypes().contains(NetworkType.ETHERNET) && NetworkManager.instance(this.mContext).isEthernetConnected();
    }

    public boolean isWANAvailable() throws IllegalStateException {
        boolean zContains = this.mMetricsConfiguration.getNetworkConfiguration().getNetworkTypes().contains(NetworkType.WAN);
        String strFetchWANSupportedDeviceMode = this.mDeviceUtil.fetchWANSupportedDeviceMode();
        if (strFetchWANSupportedDeviceMode != null) {
            zContains = zContains || strFetchWANSupportedDeviceMode.equals(this.mDeviceUtil.fetchDeviceMode());
        }
        return zContains && NetworkManager.instance(this.mContext).isWanConnected();
    }

    public boolean isWifiAvailable() throws IllegalStateException {
        return this.mMetricsConfiguration.getNetworkConfiguration().getNetworkTypes().contains(NetworkType.WIFI) && NetworkManager.instance(this.mContext).isWifiConnected();
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.TransportStateNotifier
    public void listenForTransportWarmed(TransportStateNotifier.TransportWarmedListener transportWarmedListener) {
    }

    public abstract HttpURLConnection openConnection(URL url) throws IOException;

    public URL resolveEndpoint() {
        try {
            return new URL(this.mMetricsConfiguration.getHttpConfiguration().getUrlEndpoint() + BATCH_UPLOAD_PATH);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException("Malformed URL provided: " + this.mMetricsConfiguration.getHttpConfiguration().getUrlEndpoint(), e2);
        }
    }

    public abstract boolean signRequest(HttpURLConnection httpURLConnection);

    @Override // com.amazon.client.metrics.thirdparty.transport.MetricsTransport
    public UploadResult transmit(byte[] bArr) throws Exception {
        UploadResult uploadResultAttemptTransmit = attemptTransmit(bArr);
        if (this.mFallbackTransport == null || uploadResultAttemptTransmit.getUploadStatus() != 5) {
            return uploadResultAttemptTransmit;
        }
        Log.i(this.TAG, "Attempting transmission using fallback transport");
        return this.mFallbackTransport.transmit(bArr);
    }
}
