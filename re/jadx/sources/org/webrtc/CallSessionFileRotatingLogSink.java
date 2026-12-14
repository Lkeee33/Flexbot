package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public class CallSessionFileRotatingLogSink {
    private long nativeSink;

    public CallSessionFileRotatingLogSink(String str, int i2, Logging.Severity severity) {
        if (str == null) {
            throw new IllegalArgumentException("dirPath may not be null.");
        }
        this.nativeSink = nativeAddSink(str, i2, severity.ordinal());
    }

    public static byte[] getLogData(String str) {
        if (str != null) {
            return nativeGetLogData(str);
        }
        throw new IllegalArgumentException("dirPath may not be null.");
    }

    private static native long nativeAddSink(String str, int i2, int i3);

    private static native void nativeDeleteSink(long j2);

    private static native byte[] nativeGetLogData(String str);

    public void dispose() {
        long j2 = this.nativeSink;
        if (j2 != 0) {
            nativeDeleteSink(j2);
            this.nativeSink = 0L;
        }
    }
}
