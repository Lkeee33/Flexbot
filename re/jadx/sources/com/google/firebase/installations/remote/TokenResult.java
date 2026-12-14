package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public abstract class TokenResult {

    public static abstract class Builder {
        @NonNull
        public abstract AutoValue_TokenResult build();

        @NonNull
        public abstract AutoValue_TokenResult.Builder setResponseCode(@NonNull ResponseCode responseCode);

        @NonNull
        public abstract AutoValue_TokenResult.Builder setToken(@NonNull String str);

        @NonNull
        public abstract AutoValue_TokenResult.Builder setTokenExpirationTimestamp(long j2);
    }

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @NonNull
    public static Builder builder() {
        AutoValue_TokenResult.Builder builder = new AutoValue_TokenResult.Builder();
        builder.tokenExpirationTimestamp = 0L;
        return builder;
    }

    @Nullable
    public abstract ResponseCode getResponseCode();

    @Nullable
    public abstract String getToken();

    @NonNull
    public abstract long getTokenExpirationTimestamp();
}
