package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ClientMetrics {
    private static final ClientMetrics DEFAULT_INSTANCE;
    public final String app_namespace_;
    public final GlobalMetrics global_metrics_;
    public final List<LogSourceMetrics> log_source_metrics_;
    public final TimeWindow window_;

    public static final class Builder {
        public TimeWindow window_ = null;
        public final ArrayList log_source_metrics_ = new ArrayList();
        public GlobalMetrics global_metrics_ = null;
        public String app_namespace_ = "";
    }

    static {
        Builder builder = new Builder();
        DEFAULT_INSTANCE = new ClientMetrics(builder.window_, Collections.unmodifiableList(builder.log_source_metrics_), builder.global_metrics_, builder.app_namespace_);
    }

    public ClientMetrics(TimeWindow timeWindow, List<LogSourceMetrics> list, GlobalMetrics globalMetrics, String str) {
        this.window_ = timeWindow;
        this.log_source_metrics_ = list;
        this.global_metrics_ = globalMetrics;
        this.app_namespace_ = str;
    }

    public static ClientMetrics getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
