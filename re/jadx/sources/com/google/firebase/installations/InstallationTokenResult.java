package com.google.firebase.installations;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes14.dex */
public abstract class InstallationTokenResult {

    public static abstract class Builder {
        @NonNull
        public abstract AutoValue_InstallationTokenResult.Builder setToken(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_InstallationTokenResult.Builder();
    }

    @NonNull
    public abstract String getToken();

    @NonNull
    public abstract long getTokenCreationTimestamp();

    @NonNull
    public abstract long getTokenExpirationTimestamp();
}
