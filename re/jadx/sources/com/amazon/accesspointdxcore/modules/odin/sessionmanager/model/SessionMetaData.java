package com.amazon.accesspointdxcore.modules.odin.sessionmanager.model;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class SessionMetaData {
    private Long lastCheckedInTimestamp;
    private Long lastGroupedRemoteCheckoutTimestamp;

    public static class SessionMetaDataBuilder {
        private Long lastCheckedInTimestamp;
        private Long lastGroupedRemoteCheckoutTimestamp;

        public SessionMetaData build() {
            return new SessionMetaData(this.lastGroupedRemoteCheckoutTimestamp, this.lastCheckedInTimestamp);
        }

        public SessionMetaDataBuilder lastCheckedInTimestamp(Long l2) {
            this.lastCheckedInTimestamp = l2;
            return this;
        }

        public SessionMetaDataBuilder lastGroupedRemoteCheckoutTimestamp(Long l2) {
            this.lastGroupedRemoteCheckoutTimestamp = l2;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SessionMetaData.SessionMetaDataBuilder(lastGroupedRemoteCheckoutTimestamp=");
            sb.append(this.lastGroupedRemoteCheckoutTimestamp);
            sb.append(", lastCheckedInTimestamp=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.lastCheckedInTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SessionMetaData(Long l2, Long l3) {
        this.lastGroupedRemoteCheckoutTimestamp = l2;
        this.lastCheckedInTimestamp = l3;
    }

    public static SessionMetaDataBuilder builder() {
        return new SessionMetaDataBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SessionMetaData;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SessionMetaData)) {
            return false;
        }
        SessionMetaData sessionMetaData = (SessionMetaData) obj;
        if (!sessionMetaData.canEqual(this)) {
            return false;
        }
        Long lastGroupedRemoteCheckoutTimestamp = getLastGroupedRemoteCheckoutTimestamp();
        Long lastGroupedRemoteCheckoutTimestamp2 = sessionMetaData.getLastGroupedRemoteCheckoutTimestamp();
        if (lastGroupedRemoteCheckoutTimestamp != null ? !lastGroupedRemoteCheckoutTimestamp.equals(lastGroupedRemoteCheckoutTimestamp2) : lastGroupedRemoteCheckoutTimestamp2 != null) {
            return false;
        }
        Long lastCheckedInTimestamp = getLastCheckedInTimestamp();
        Long lastCheckedInTimestamp2 = sessionMetaData.getLastCheckedInTimestamp();
        return lastCheckedInTimestamp != null ? lastCheckedInTimestamp.equals(lastCheckedInTimestamp2) : lastCheckedInTimestamp2 == null;
    }

    public Long getLastCheckedInTimestamp() {
        return this.lastCheckedInTimestamp;
    }

    public Long getLastGroupedRemoteCheckoutTimestamp() {
        return this.lastGroupedRemoteCheckoutTimestamp;
    }

    public int hashCode() {
        Long lastGroupedRemoteCheckoutTimestamp = getLastGroupedRemoteCheckoutTimestamp();
        int iHashCode = lastGroupedRemoteCheckoutTimestamp == null ? 43 : lastGroupedRemoteCheckoutTimestamp.hashCode();
        Long lastCheckedInTimestamp = getLastCheckedInTimestamp();
        return ((iHashCode + 59) * 59) + (lastCheckedInTimestamp != null ? lastCheckedInTimestamp.hashCode() : 43);
    }

    public void setLastCheckedInTimestamp(Long l2) {
        this.lastCheckedInTimestamp = l2;
    }

    public void setLastGroupedRemoteCheckoutTimestamp(Long l2) {
        this.lastGroupedRemoteCheckoutTimestamp = l2;
    }
}
