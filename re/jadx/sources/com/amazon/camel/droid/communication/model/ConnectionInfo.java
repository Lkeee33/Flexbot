package com.amazon.camel.droid.communication.model;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class ConnectionInfo {
    private ConnectionConfig connectionConfig;
    private int protocolVersion;
    private SecurityCredentials securityCredentials;

    public static class ConnectionInfoBuilder {
        private ConnectionConfig connectionConfig;
        private int protocolVersion;
        private SecurityCredentials securityCredentials;

        public ConnectionInfo build() {
            return new ConnectionInfo(this.securityCredentials, this.connectionConfig, this.protocolVersion);
        }

        public ConnectionInfoBuilder connectionConfig(ConnectionConfig connectionConfig) {
            this.connectionConfig = connectionConfig;
            return this;
        }

        public ConnectionInfoBuilder protocolVersion(int i2) {
            this.protocolVersion = i2;
            return this;
        }

        public ConnectionInfoBuilder securityCredentials(SecurityCredentials securityCredentials) {
            this.securityCredentials = securityCredentials;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ConnectionInfo.ConnectionInfoBuilder(securityCredentials=");
            sb.append(this.securityCredentials);
            sb.append(", connectionConfig=");
            sb.append(this.connectionConfig);
            sb.append(", protocolVersion=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.protocolVersion, sb);
        }
    }

    public ConnectionInfo(SecurityCredentials securityCredentials, ConnectionConfig connectionConfig, int i2) {
        this.securityCredentials = securityCredentials;
        this.connectionConfig = connectionConfig;
        this.protocolVersion = i2;
    }

    public static ConnectionInfoBuilder builder() {
        return new ConnectionInfoBuilder();
    }

    public ConnectionConfig getConnectionConfig() {
        return this.connectionConfig;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    public SecurityCredentials getSecurityCredentials() {
        return this.securityCredentials;
    }
}
