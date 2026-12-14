package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public abstract class PersistedInstallationEntry {

    @NonNull
    public static PersistedInstallationEntry INSTANCE = builder().build();

    public static abstract class Builder {
        @NonNull
        public abstract AutoValue_PersistedInstallationEntry build();

        @NonNull
        public abstract AutoValue_PersistedInstallationEntry.Builder setFirebaseInstallationId(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        AutoValue_PersistedInstallationEntry.Builder builder = new AutoValue_PersistedInstallationEntry.Builder();
        builder.tokenCreationEpochInSecs = 0L;
        builder.setRegistrationStatus(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION);
        builder.expiresInSecs = 0L;
        return builder;
    }

    @Nullable
    public abstract String getAuthToken();

    public abstract long getExpiresInSecs();

    @Nullable
    public abstract String getFirebaseInstallationId();

    @Nullable
    public abstract String getFisError();

    @Nullable
    public abstract String getRefreshToken();

    @NonNull
    public abstract PersistedInstallation.RegistrationStatus getRegistrationStatus();

    public abstract long getTokenCreationEpochInSecs();

    @NonNull
    public abstract AutoValue_PersistedInstallationEntry.Builder toBuilder();
}
