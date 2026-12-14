package com.amplifyframework.predictions.aws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.geo.client.navigation.OfflineRegionConstants;

/* JADX INFO: loaded from: classes18.dex */
public enum NetworkPolicy {
    OFFLINE(OfflineRegionConstants.OFFLINEDIR),
    AUTO("auto");

    private final String configurationKey;

    NetworkPolicy(String str) {
        this.configurationKey = str;
    }

    @NonNull
    public static NetworkPolicy fromKey(@Nullable String str) {
        for (NetworkPolicy networkPolicy : values()) {
            if (networkPolicy.getConfigurationKey().equals(str)) {
                return networkPolicy;
            }
        }
        throw new IllegalArgumentException("There is no network policy that matches the provided key.");
    }

    @NonNull
    public String getConfigurationKey() {
        return this.configurationKey;
    }
}
