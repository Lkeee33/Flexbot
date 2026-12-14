package com.amazon.accesspoint.security.session.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.security.PublicKey;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes22.dex */
public class SessionCredentialsWrapper {
    private SecretKey secondarySessionKey;
    private SessionCredentials sessionCredentials;
    private PublicKey targetPublicKey;

    public static class SessionCredentialsWrapperBuilder {
        private SecretKey secondarySessionKey;
        private SessionCredentials sessionCredentials;
        private PublicKey targetPublicKey;

        public SessionCredentialsWrapper build() {
            return new SessionCredentialsWrapper(this.sessionCredentials, this.secondarySessionKey, this.targetPublicKey);
        }

        public SessionCredentialsWrapperBuilder secondarySessionKey(SecretKey secretKey) {
            if (secretKey == null) {
                throw new NullPointerException("secondarySessionKey is marked non-null but is null");
            }
            this.secondarySessionKey = secretKey;
            return this;
        }

        public SessionCredentialsWrapperBuilder sessionCredentials(SessionCredentials sessionCredentials) {
            if (sessionCredentials == null) {
                throw new NullPointerException("sessionCredentials is marked non-null but is null");
            }
            this.sessionCredentials = sessionCredentials;
            return this;
        }

        public SessionCredentialsWrapperBuilder targetPublicKey(PublicKey publicKey) {
            if (publicKey == null) {
                throw new NullPointerException("targetPublicKey is marked non-null but is null");
            }
            this.targetPublicKey = publicKey;
            return this;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.sessionCredentials);
            String strValueOf2 = String.valueOf(this.secondarySessionKey);
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SessionCredentialsWrapper.SessionCredentialsWrapperBuilder(sessionCredentials=", strValueOf, ", secondarySessionKey=", strValueOf2, ", targetPublicKey="), String.valueOf(this.targetPublicKey), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SessionCredentialsWrapper(SessionCredentials sessionCredentials, SecretKey secretKey, PublicKey publicKey) {
        if (sessionCredentials == null) {
            throw new NullPointerException("sessionCredentials is marked non-null but is null");
        }
        if (secretKey == null) {
            throw new NullPointerException("secondarySessionKey is marked non-null but is null");
        }
        if (publicKey == null) {
            throw new NullPointerException("targetPublicKey is marked non-null but is null");
        }
        this.sessionCredentials = sessionCredentials;
        this.secondarySessionKey = secretKey;
        this.targetPublicKey = publicKey;
    }

    public static SessionCredentialsWrapperBuilder builder() {
        return new SessionCredentialsWrapperBuilder();
    }

    public SecretKey getSecondarySessionKey() {
        return this.secondarySessionKey;
    }

    public SessionCredentials getSessionCredentials() {
        return this.sessionCredentials;
    }

    public PublicKey getTargetPublicKey() {
        return this.targetPublicKey;
    }
}
