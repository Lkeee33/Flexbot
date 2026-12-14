package com.bugsnag.android;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bugsnag.android.internal.ImmutableConfig;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes27.dex */
public final class Event implements JsonStream.Streamable {
    public final EventInternal impl;
    public final Logger logger;

    public Event(@NonNull EventInternal eventInternal, @NonNull Logger logger) {
        this.impl = eventInternal;
        this.logger = logger;
    }

    public Event(@Nullable Throwable th, @NonNull ImmutableConfig immutableConfig, @NonNull SeverityReason severityReason, @NonNull Metadata metadata, @NonNull FeatureFlags featureFlags, @NonNull Logger logger) {
        this(new EventInternal(th, immutableConfig, severityReason, metadata, featureFlags, 96), logger);
    }

    public final void addMetadata(@NonNull String str, @NonNull String str2, @Nullable Object obj) {
        this.impl.metadata.addMetadata(str, str2, obj);
    }

    public final void addMetadata(@NonNull String str, @NonNull Map<String, ?> map) {
        if (str == null || map == null) {
            logNull$1("addMetadata");
        } else {
            this.impl.metadata.addMetadata(str, map);
        }
    }

    public final void logNull$1(String str) {
        this.logger.e("Invalid null value supplied to event." + str + ", ignoring");
    }

    public final void setTraceCorrelation(@NonNull UUID uuid, long j2) {
        if (uuid != null) {
            this.impl.traceCorrelation = new TraceCorrelation(uuid, j2);
        } else {
            logNull$1("traceId");
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(@NonNull JsonStream jsonStream) throws Throwable {
        this.impl.toStream(jsonStream);
    }
}
