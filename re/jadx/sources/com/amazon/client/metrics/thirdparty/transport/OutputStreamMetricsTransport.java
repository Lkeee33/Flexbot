package com.amazon.client.metrics.thirdparty.transport;

import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes23.dex */
public class OutputStreamMetricsTransport implements MetricsTransport, TransportStateNotifier {
    private static final String TAG = "Metrics:OutputStreamMetricsTransport";
    private final OutputStream mOutputStream;

    public OutputStreamMetricsTransport(OutputStream outputStream) {
        if (outputStream == null) {
            throw new NullPointerException("The OutputStream may not be null.");
        }
        this.mOutputStream = outputStream;
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.MetricsTransport
    public void close() {
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.TransportStateNotifier
    public void listenForTransportWarmed(TransportStateNotifier.TransportWarmedListener transportWarmedListener) {
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.MetricsTransport
    public void shutdown() {
        try {
            this.mOutputStream.close();
        } catch (IOException e2) {
            Log.e(TAG, "Unable to shutdown transport.", e2);
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.transport.MetricsTransport
    public UploadResult transmit(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new UploadResult(8);
        }
        try {
            this.mOutputStream.write(bArr);
            this.mOutputStream.flush();
            return new UploadResult(1);
        } catch (IOException e2) {
            Log.e(TAG, "Unable to transmit.", e2);
            return new UploadResult(10, e2);
        }
    }
}
