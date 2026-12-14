package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EventInternal {

    public static abstract class Builder {
        public final void addMetadata(String str, String str2) {
            ((HashMap) getAutoMetadata()).put(str, str2);
        }

        public abstract Map<String, String> getAutoMetadata();

        public abstract AutoValue_EventInternal.Builder setEventMillis(long j2);

        public abstract AutoValue_EventInternal.Builder setTransportName(String str);
    }

    public static Builder builder() {
        AutoValue_EventInternal.Builder builder = new AutoValue_EventInternal.Builder();
        builder.autoMetadata = new HashMap();
        return builder;
    }

    public final String get(String str) {
        String str2 = getAutoMetadata().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map<String, String> getAutoMetadata();

    @Nullable
    public abstract Integer getCode();

    public abstract EncodedPayload getEncodedPayload();

    public abstract long getEventMillis();

    public final int getInteger(String str) {
        String str2 = getAutoMetadata().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public final AutoValue_EventInternal.Builder toBuilder() {
        AutoValue_EventInternal.Builder builder = new AutoValue_EventInternal.Builder();
        builder.setTransportName(getTransportName());
        builder.code = getCode();
        EncodedPayload encodedPayload = getEncodedPayload();
        if (encodedPayload == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        builder.encodedPayload = encodedPayload;
        builder.setEventMillis(getEventMillis());
        builder.uptimeMillis = Long.valueOf(getUptimeMillis());
        builder.autoMetadata = new HashMap(getAutoMetadata());
        return builder;
    }
}
