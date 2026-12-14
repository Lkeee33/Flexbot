package com.amazon.accesspointdxcore.modules.odin.sessionmanager.dao;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class SessionMetaDataEntity {

    @SerializedName("lct")
    private Long lastCheckedInTimestamp;

    @SerializedName("lgrct")
    private Long lastGroupedRemoteCheckoutTimestamp;

    public static class SessionMetaDataEntityBuilder {
        private Long lastCheckedInTimestamp;
        private Long lastGroupedRemoteCheckoutTimestamp;

        public SessionMetaDataEntity build() {
            return new SessionMetaDataEntity(this.lastGroupedRemoteCheckoutTimestamp, this.lastCheckedInTimestamp);
        }

        public SessionMetaDataEntityBuilder lastCheckedInTimestamp(Long l2) {
            this.lastCheckedInTimestamp = l2;
            return this;
        }

        public SessionMetaDataEntityBuilder lastGroupedRemoteCheckoutTimestamp(Long l2) {
            this.lastGroupedRemoteCheckoutTimestamp = l2;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SessionMetaDataEntity.SessionMetaDataEntityBuilder(lastGroupedRemoteCheckoutTimestamp=");
            sb.append(this.lastGroupedRemoteCheckoutTimestamp);
            sb.append(", lastCheckedInTimestamp=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.lastCheckedInTimestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SessionMetaDataEntity(Long l2, Long l3) {
        this.lastGroupedRemoteCheckoutTimestamp = l2;
        this.lastCheckedInTimestamp = l3;
    }

    public static SessionMetaDataEntityBuilder builder() {
        return new SessionMetaDataEntityBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SessionMetaDataEntity;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SessionMetaDataEntity)) {
            return false;
        }
        SessionMetaDataEntity sessionMetaDataEntity = (SessionMetaDataEntity) obj;
        if (!sessionMetaDataEntity.canEqual(this)) {
            return false;
        }
        Long lastGroupedRemoteCheckoutTimestamp = getLastGroupedRemoteCheckoutTimestamp();
        Long lastGroupedRemoteCheckoutTimestamp2 = sessionMetaDataEntity.getLastGroupedRemoteCheckoutTimestamp();
        if (lastGroupedRemoteCheckoutTimestamp != null ? !lastGroupedRemoteCheckoutTimestamp.equals(lastGroupedRemoteCheckoutTimestamp2) : lastGroupedRemoteCheckoutTimestamp2 != null) {
            return false;
        }
        Long lastCheckedInTimestamp = getLastCheckedInTimestamp();
        Long lastCheckedInTimestamp2 = sessionMetaDataEntity.getLastCheckedInTimestamp();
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

    public String toString() {
        return "SessionMetaDataEntity(lastGroupedRemoteCheckoutTimestamp=" + getLastGroupedRemoteCheckoutTimestamp() + ", lastCheckedInTimestamp=" + getLastCheckedInTimestamp() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
