package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeWindow {
    private static final TimeWindow DEFAULT_INSTANCE;
    public final long end_ms_;
    public final long start_ms_;

    public static final class Builder {
        public long start_ms_ = 0;
        public long end_ms_ = 0;
    }

    static {
        Builder builder = new Builder();
        DEFAULT_INSTANCE = new TimeWindow(builder.start_ms_, builder.end_ms_);
    }

    public TimeWindow(long j2, long j3) {
        this.start_ms_ = j2;
        this.end_ms_ = j3;
    }

    public static TimeWindow getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
