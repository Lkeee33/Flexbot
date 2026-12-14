package com.amazon.accesspoint.security.authentication.model;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.accesspoint.security.session.model.SessionCredentials;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class AuthenticationConnectionInfo {
    private Integer connectionTimeout;
    private final Integer protocolVersion;
    private final SessionCredentials sessionCredentials;

    public static class AuthenticationConnectionInfoBuilder {
        private Integer connectionTimeout;
        private Integer protocolVersion;
        private SessionCredentials sessionCredentials;

        public AuthenticationConnectionInfo build() {
            return new AuthenticationConnectionInfo(this.sessionCredentials, this.connectionTimeout, this.protocolVersion);
        }

        public AuthenticationConnectionInfoBuilder connectionTimeout(Integer num) {
            if (num == null) {
                throw new NullPointerException("connectionTimeout is marked non-null but is null");
            }
            this.connectionTimeout = num;
            return this;
        }

        public AuthenticationConnectionInfoBuilder protocolVersion(Integer num) {
            if (num == null) {
                throw new NullPointerException("protocolVersion is marked non-null but is null");
            }
            this.protocolVersion = num;
            return this;
        }

        public AuthenticationConnectionInfoBuilder sessionCredentials(SessionCredentials sessionCredentials) {
            if (sessionCredentials == null) {
                throw new NullPointerException("sessionCredentials is marked non-null but is null");
            }
            this.sessionCredentials = sessionCredentials;
            return this;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.sessionCredentials);
            Integer num = this.connectionTimeout;
            Integer num2 = this.protocolVersion;
            StringBuilder sb = new StringBuilder("AuthenticationConnectionInfo.AuthenticationConnectionInfoBuilder(sessionCredentials=");
            sb.append(strValueOf);
            sb.append(", connectionTimeout=");
            sb.append(num);
            sb.append(", protocolVersion=");
            return Transition$$ExternalSyntheticLambda2.m(sb, num2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public AuthenticationConnectionInfo(SessionCredentials sessionCredentials, Integer num, Integer num2) {
        if (sessionCredentials == null) {
            throw new NullPointerException("sessionCredentials is marked non-null but is null");
        }
        if (num == null) {
            throw new NullPointerException("connectionTimeout is marked non-null but is null");
        }
        if (num2 == null) {
            throw new NullPointerException("protocolVersion is marked non-null but is null");
        }
        this.sessionCredentials = sessionCredentials;
        this.connectionTimeout = num;
        this.protocolVersion = num2;
    }

    public static AuthenticationConnectionInfoBuilder builder() {
        return new AuthenticationConnectionInfoBuilder();
    }

    public Integer getConnectionTimeout() {
        return this.connectionTimeout;
    }

    public Integer getProtocolVersion() {
        return this.protocolVersion;
    }

    public SessionCredentials getSessionCredentials() {
        return this.sessionCredentials;
    }
}
