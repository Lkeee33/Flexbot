package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class LogSourceMetrics {
    private static final LogSourceMetrics DEFAULT_INSTANCE;
    public final List<LogEventDropped> log_event_dropped_;
    public final String log_source_;

    public static final class Builder {
        public String log_source_ = "";
        public List<LogEventDropped> log_event_dropped_ = new ArrayList();
    }

    static {
        Builder builder = new Builder();
        DEFAULT_INSTANCE = new LogSourceMetrics(builder.log_source_, Collections.unmodifiableList(builder.log_event_dropped_));
    }

    public LogSourceMetrics(String str, List<LogEventDropped> list) {
        this.log_source_ = str;
        this.log_event_dropped_ = list;
    }

    public static LogSourceMetrics getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
