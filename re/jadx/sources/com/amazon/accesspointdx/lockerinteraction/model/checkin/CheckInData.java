package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.callercontext.ContextChain;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class CheckInData {

    @SerializedName("apid")
    private String accessPointId;

    @SerializedName("ct")
    private Long createdTime;

    @SerializedName(ContextChain.TAG_PRODUCT)
    private List<CheckInPackage> packages;

    @SerializedName("rd")
    private RecommenderData recommenderData;

    @SerializedName("rcmt")
    private Long resetConnectionMaxTimerValueInMs;

    @SerializedName("s")
    private List<Session> sessions;

    @SerializedName("ver")
    private Double version;

    public static class CheckInDataBuilder {
        private String accessPointId;
        private Long createdTime;
        private List<CheckInPackage> packages;
        private RecommenderData recommenderData;
        private Long resetConnectionMaxTimerValueInMs;
        private List<Session> sessions;
        private Double version;

        public CheckInDataBuilder accessPointId(String str) {
            if (str == null) {
                throw new NullPointerException("accessPointId is marked non-null but is null");
            }
            this.accessPointId = str;
            return this;
        }

        public CheckInData build() {
            return new CheckInData(this.version, this.createdTime, this.sessions, this.packages, this.accessPointId, this.recommenderData, this.resetConnectionMaxTimerValueInMs);
        }

        public CheckInDataBuilder createdTime(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("createdTime is marked non-null but is null");
            }
            this.createdTime = l2;
            return this;
        }

        public CheckInDataBuilder packages(List<CheckInPackage> list) {
            if (list == null) {
                throw new NullPointerException("packages is marked non-null but is null");
            }
            this.packages = list;
            return this;
        }

        public CheckInDataBuilder recommenderData(RecommenderData recommenderData) {
            if (recommenderData == null) {
                throw new NullPointerException("recommenderData is marked non-null but is null");
            }
            this.recommenderData = recommenderData;
            return this;
        }

        public CheckInDataBuilder resetConnectionMaxTimerValueInMs(Long l2) {
            this.resetConnectionMaxTimerValueInMs = l2;
            return this;
        }

        public CheckInDataBuilder sessions(List<Session> list) {
            if (list == null) {
                throw new NullPointerException("sessions is marked non-null but is null");
            }
            this.sessions = list;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CheckInData.CheckInDataBuilder(version=");
            sb.append(this.version);
            sb.append(", createdTime=");
            sb.append(this.createdTime);
            sb.append(", sessions=");
            sb.append(this.sessions);
            sb.append(", packages=");
            sb.append(this.packages);
            sb.append(", accessPointId=");
            sb.append(this.accessPointId);
            sb.append(", recommenderData=");
            sb.append(this.recommenderData);
            sb.append(", resetConnectionMaxTimerValueInMs=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.resetConnectionMaxTimerValueInMs, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public CheckInDataBuilder version(Double d2) {
            if (d2 == null) {
                throw new NullPointerException("version is marked non-null but is null");
            }
            this.version = d2;
            return this;
        }
    }

    public CheckInData(Double d2, Long l2, List<Session> list, List<CheckInPackage> list2, String str, RecommenderData recommenderData, Long l3) {
        if (d2 == null) {
            throw new NullPointerException("version is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("createdTime is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("sessions is marked non-null but is null");
        }
        if (list2 == null) {
            throw new NullPointerException("packages is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("accessPointId is marked non-null but is null");
        }
        if (recommenderData == null) {
            throw new NullPointerException("recommenderData is marked non-null but is null");
        }
        this.version = d2;
        this.createdTime = l2;
        this.sessions = list;
        this.packages = list2;
        this.accessPointId = str;
        this.recommenderData = recommenderData;
        this.resetConnectionMaxTimerValueInMs = l3;
    }

    public static CheckInDataBuilder builder() {
        return new CheckInDataBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CheckInData;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckInData)) {
            return false;
        }
        CheckInData checkInData = (CheckInData) obj;
        if (!checkInData.canEqual(this)) {
            return false;
        }
        Double version = getVersion();
        Double version2 = checkInData.getVersion();
        if (version != null ? !version.equals(version2) : version2 != null) {
            return false;
        }
        Long createdTime = getCreatedTime();
        Long createdTime2 = checkInData.getCreatedTime();
        if (createdTime != null ? !createdTime.equals(createdTime2) : createdTime2 != null) {
            return false;
        }
        Long resetConnectionMaxTimerValueInMs = getResetConnectionMaxTimerValueInMs();
        Long resetConnectionMaxTimerValueInMs2 = checkInData.getResetConnectionMaxTimerValueInMs();
        if (resetConnectionMaxTimerValueInMs != null ? !resetConnectionMaxTimerValueInMs.equals(resetConnectionMaxTimerValueInMs2) : resetConnectionMaxTimerValueInMs2 != null) {
            return false;
        }
        List<Session> sessions = getSessions();
        List<Session> sessions2 = checkInData.getSessions();
        if (sessions != null ? !sessions.equals(sessions2) : sessions2 != null) {
            return false;
        }
        List<CheckInPackage> packages = getPackages();
        List<CheckInPackage> packages2 = checkInData.getPackages();
        if (packages != null ? !packages.equals(packages2) : packages2 != null) {
            return false;
        }
        String accessPointId = getAccessPointId();
        String accessPointId2 = checkInData.getAccessPointId();
        if (accessPointId != null ? !accessPointId.equals(accessPointId2) : accessPointId2 != null) {
            return false;
        }
        RecommenderData recommenderData = getRecommenderData();
        RecommenderData recommenderData2 = checkInData.getRecommenderData();
        return recommenderData != null ? recommenderData.equals(recommenderData2) : recommenderData2 == null;
    }

    public String getAccessPointId() {
        return this.accessPointId;
    }

    public Long getCreatedTime() {
        return this.createdTime;
    }

    public List<CheckInPackage> getPackages() {
        return this.packages;
    }

    public RecommenderData getRecommenderData() {
        return this.recommenderData;
    }

    public Long getResetConnectionMaxTimerValueInMs() {
        return this.resetConnectionMaxTimerValueInMs;
    }

    public List<Session> getSessions() {
        return this.sessions;
    }

    public Double getVersion() {
        return this.version;
    }

    public int hashCode() {
        Double version = getVersion();
        int iHashCode = version == null ? 43 : version.hashCode();
        Long createdTime = getCreatedTime();
        int iHashCode2 = ((iHashCode + 59) * 59) + (createdTime == null ? 43 : createdTime.hashCode());
        Long resetConnectionMaxTimerValueInMs = getResetConnectionMaxTimerValueInMs();
        int iHashCode3 = (iHashCode2 * 59) + (resetConnectionMaxTimerValueInMs == null ? 43 : resetConnectionMaxTimerValueInMs.hashCode());
        List<Session> sessions = getSessions();
        int iHashCode4 = (iHashCode3 * 59) + (sessions == null ? 43 : sessions.hashCode());
        List<CheckInPackage> packages = getPackages();
        int iHashCode5 = (iHashCode4 * 59) + (packages == null ? 43 : packages.hashCode());
        String accessPointId = getAccessPointId();
        int i2 = iHashCode5 * 59;
        int iHashCode6 = accessPointId == null ? 43 : accessPointId.hashCode();
        RecommenderData recommenderData = getRecommenderData();
        return ((i2 + iHashCode6) * 59) + (recommenderData != null ? recommenderData.hashCode() : 43);
    }

    public String toString() {
        return "CheckInData(version=" + getVersion() + ", createdTime=" + getCreatedTime() + ", sessions=" + getSessions() + ", packages=" + getPackages() + ", accessPointId=" + getAccessPointId() + ", recommenderData=" + getRecommenderData() + ", resetConnectionMaxTimerValueInMs=" + getResetConnectionMaxTimerValueInMs() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
