package com.amazon.rabbitmetrics.telemetry;

/* JADX INFO: loaded from: classes17.dex */
public class TelemetryException extends RuntimeException {
    public TelemetryException() {
    }

    public TelemetryException(String str) {
        super(str);
    }

    public TelemetryException(String str, Throwable th) {
        super(str, th);
    }

    public TelemetryException(Throwable th) {
        super(th);
    }
}
