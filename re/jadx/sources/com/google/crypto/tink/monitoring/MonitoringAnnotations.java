package com.google.crypto.tink.monitoring;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class MonitoringAnnotations {
    public static final MonitoringAnnotations EMPTY;
    public final Map<String, String> entries;

    public static final class Builder {
        public HashMap<String, String> builderEntries = new HashMap<>();
    }

    static {
        Builder builderNewBuilder = newBuilder();
        HashMap<String, String> map = builderNewBuilder.builderEntries;
        if (map == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        MonitoringAnnotations monitoringAnnotations = new MonitoringAnnotations(Collections.unmodifiableMap(map));
        builderNewBuilder.builderEntries = null;
        EMPTY = monitoringAnnotations;
    }

    public MonitoringAnnotations(Map map) {
        this.entries = map;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MonitoringAnnotations) {
            return this.entries.equals(((MonitoringAnnotations) obj).entries);
        }
        return false;
    }

    public final int hashCode() {
        return this.entries.hashCode();
    }

    public final String toString() {
        return this.entries.toString();
    }
}
