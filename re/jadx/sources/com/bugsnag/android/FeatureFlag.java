package com.bugsnag.android;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes27.dex */
public final class FeatureFlag implements Map.Entry<String, String> {
    public final String name;
    public final String variant;

    public FeatureFlag(@NonNull String str, @Nullable String str2) {
        if (str == null) {
            throw new NullPointerException("FeatureFlags cannot have null name");
        }
        this.name = str;
        this.variant = str2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.name.equals(entry.getKey()) && ((str = this.variant) != null ? str.equals(entry.getValue()) : entry.getValue() == null);
    }

    @Override // java.util.Map.Entry
    @NonNull
    public final String getKey() {
        return this.name;
    }

    @Override // java.util.Map.Entry
    @Nullable
    public final String getValue() {
        return this.variant;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode = this.name.hashCode();
        String str = this.variant;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    @Nullable
    public final String setValue(@Nullable String str) {
        throw new UnsupportedOperationException("FeatureFlag is immutable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureFlag{name='");
        sb.append(this.name);
        sb.append("', variant='");
        return G$$ExternalSyntheticOutline0.m(sb, this.variant, "'}");
    }
}
