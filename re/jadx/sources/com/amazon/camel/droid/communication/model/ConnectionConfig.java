package com.amazon.camel.droid.communication.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class ConnectionConfig {
    private Integer connectionTimeout;
    private boolean unSecureFlow;

    public static class ConnectionConfigBuilder {
        private Integer connectionTimeout;
        private boolean unSecureFlow;

        public ConnectionConfig build() {
            return new ConnectionConfig(this.connectionTimeout, this.unSecureFlow);
        }

        public ConnectionConfigBuilder connectionTimeout(Integer num) {
            this.connectionTimeout = num;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ConnectionConfig.ConnectionConfigBuilder(connectionTimeout=");
            sb.append(this.connectionTimeout);
            sb.append(", unSecureFlow=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.unSecureFlow, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public ConnectionConfigBuilder unSecureFlow(boolean z2) {
            this.unSecureFlow = z2;
            return this;
        }
    }

    public ConnectionConfig(Integer num, boolean z2) {
        this.connectionTimeout = num;
        this.unSecureFlow = z2;
    }

    public static ConnectionConfigBuilder builder() {
        return new ConnectionConfigBuilder();
    }

    public Integer getConnectionTimeout() {
        return this.connectionTimeout;
    }

    public boolean isUnSecureFlow() {
        return this.unSecureFlow;
    }
}
