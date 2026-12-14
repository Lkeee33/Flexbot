package com.bugsnag.reactnative.performance;

import androidx.annotation.NonNull;
import com.bugsnag.android.performance.SpanContext;
import java.util.UUID;

/* JADX INFO: loaded from: classes27.dex */
public final class ReactNativeSpanContext implements SpanContext {
    private static final int HEX_RADIX = 16;
    private static final int TRACE_ID_MIDPOINT = 16;
    public final long nativeSpanId;
    public final UUID nativeTraceId;

    public ReactNativeSpanContext(String str, String str2) {
        this.nativeSpanId = Long.parseUnsignedLong(str, 16);
        this.nativeTraceId = new UUID(Long.parseUnsignedLong(str2.substring(0, 16), 16), Long.parseUnsignedLong(str2.substring(16), 16));
    }

    @Override // com.bugsnag.android.performance.SpanContext
    public final long getSpanId() {
        return this.nativeSpanId;
    }

    @Override // com.bugsnag.android.performance.SpanContext
    @NonNull
    public final UUID getTraceId() {
        return this.nativeTraceId;
    }
}
