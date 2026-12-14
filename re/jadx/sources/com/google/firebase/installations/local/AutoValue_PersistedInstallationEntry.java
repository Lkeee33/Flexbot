package com.google.firebase.installations.local;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes14.dex */
public final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {
    public final String authToken;
    public final long expiresInSecs;
    public final String firebaseInstallationId;
    public final String fisError;
    public final String refreshToken;
    public final PersistedInstallation.RegistrationStatus registrationStatus;
    public final long tokenCreationEpochInSecs;

    public static final class Builder extends PersistedInstallationEntry.Builder {
        public String authToken;
        public Long expiresInSecs;
        public String firebaseInstallationId;
        public String fisError;
        public String refreshToken;
        public PersistedInstallation.RegistrationStatus registrationStatus;
        public Long tokenCreationEpochInSecs;

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public final AutoValue_PersistedInstallationEntry build() {
            String strM = this.registrationStatus == null ? " registrationStatus" : "";
            if (this.expiresInSecs == null) {
                strM = strM.concat(" expiresInSecs");
            }
            if (this.tokenCreationEpochInSecs == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " tokenCreationEpochInSecs");
            }
            if (strM.isEmpty()) {
                return new AutoValue_PersistedInstallationEntry(this.firebaseInstallationId, this.registrationStatus, this.authToken, this.refreshToken, this.expiresInSecs.longValue(), this.tokenCreationEpochInSecs.longValue(), this.fisError);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public final Builder setFirebaseInstallationId(String str) {
            this.firebaseInstallationId = str;
            return this;
        }

        public final Builder setRegistrationStatus(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.registrationStatus = registrationStatus;
            return this;
        }
    }

    public AutoValue_PersistedInstallationEntry(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j2, long j3, String str4) {
        this.firebaseInstallationId = str;
        this.registrationStatus = registrationStatus;
        this.authToken = str2;
        this.refreshToken = str3;
        this.expiresInSecs = j2;
        this.tokenCreationEpochInSecs = j3;
        this.fisError = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedInstallationEntry)) {
            return false;
        }
        PersistedInstallationEntry persistedInstallationEntry = (PersistedInstallationEntry) obj;
        String str = this.firebaseInstallationId;
        if (str == null) {
            if (persistedInstallationEntry.getFirebaseInstallationId() != null) {
                return false;
            }
        } else if (!str.equals(persistedInstallationEntry.getFirebaseInstallationId())) {
            return false;
        }
        if (!this.registrationStatus.equals(persistedInstallationEntry.getRegistrationStatus())) {
            return false;
        }
        String str2 = this.authToken;
        if (str2 == null) {
            if (persistedInstallationEntry.getAuthToken() != null) {
                return false;
            }
        } else if (!str2.equals(persistedInstallationEntry.getAuthToken())) {
            return false;
        }
        String str3 = this.refreshToken;
        if (str3 == null) {
            if (persistedInstallationEntry.getRefreshToken() != null) {
                return false;
            }
        } else if (!str3.equals(persistedInstallationEntry.getRefreshToken())) {
            return false;
        }
        if (this.expiresInSecs != persistedInstallationEntry.getExpiresInSecs() || this.tokenCreationEpochInSecs != persistedInstallationEntry.getTokenCreationEpochInSecs()) {
            return false;
        }
        String str4 = this.fisError;
        if (str4 == null) {
            return persistedInstallationEntry.getFisError() == null;
        }
        return str4.equals(persistedInstallationEntry.getFisError());
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public final String getAuthToken() {
        return this.authToken;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public final long getExpiresInSecs() {
        return this.expiresInSecs;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public final String getFirebaseInstallationId() {
        return this.firebaseInstallationId;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public final String getFisError() {
        return this.fisError;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @NonNull
    public final PersistedInstallation.RegistrationStatus getRegistrationStatus() {
        return this.registrationStatus;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public final long getTokenCreationEpochInSecs() {
        return this.tokenCreationEpochInSecs;
    }

    public final int hashCode() {
        String str = this.firebaseInstallationId;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.registrationStatus.hashCode()) * 1000003;
        String str2 = this.authToken;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.refreshToken;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j2 = this.expiresInSecs;
        int i2 = (iHashCode3 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.tokenCreationEpochInSecs;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str4 = this.fisError;
        return i3 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.firebaseInstallationId = this.firebaseInstallationId;
        builder.registrationStatus = this.registrationStatus;
        builder.authToken = this.authToken;
        builder.refreshToken = this.refreshToken;
        builder.expiresInSecs = Long.valueOf(this.expiresInSecs);
        builder.tokenCreationEpochInSecs = Long.valueOf(this.tokenCreationEpochInSecs);
        builder.fisError = this.fisError;
        return builder;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.firebaseInstallationId);
        sb.append(", registrationStatus=");
        sb.append(this.registrationStatus);
        sb.append(", authToken=");
        sb.append(this.authToken);
        sb.append(", refreshToken=");
        sb.append(this.refreshToken);
        sb.append(", expiresInSecs=");
        sb.append(this.expiresInSecs);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.tokenCreationEpochInSecs);
        sb.append(", fisError=");
        return G$$ExternalSyntheticOutline0.m(sb, this.fisError, VectorFormat.DEFAULT_SUFFIX);
    }
}
