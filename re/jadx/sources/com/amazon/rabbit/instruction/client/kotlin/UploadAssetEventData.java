package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.minerva.client.thirdparty.transport.UploadResult;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.utils.NewsFeedMetrics;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadAssetEventData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData;", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$Builder;)V", "uploadAttempts", "", "getUploadAttempts", "()I", "uploadUrl", "", "getUploadUrl", "()Ljava/lang/String;", "appVersion", "getAppVersion", "appPlatform", "getAppPlatform", "failureReason", "Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;", "getFailureReason", "()Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;", "sentinelValue", "getSentinelValue", "equals", "", "other", "", "hashCode", "FailureReason", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UploadAssetEventData extends TypeSpecificEventData {
    private final String appPlatform;
    private final String appVersion;
    private final FailureReason failureReason;
    private final String sentinelValue;
    private final int uploadAttempts;
    private final String uploadUrl;

    /* JADX INFO: compiled from: UploadAssetEventData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\fJ\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\fJ\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\fJ\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0018J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\fJ\u0006\u0010'\u001a\u00020(R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$Builder;", "", "<init>", "()V", "internaluploadAttempts", "", "getInternaluploadAttempts$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternaluploadAttempts$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaluploadUrl", "", "getInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalappVersion", "getInternalappVersion$RabbitInstructionServiceClient_Kotlin_release", "setInternalappVersion$RabbitInstructionServiceClient_Kotlin_release", "internalappPlatform", "getInternalappPlatform$RabbitInstructionServiceClient_Kotlin_release", "setInternalappPlatform$RabbitInstructionServiceClient_Kotlin_release", "internalfailureReason", "Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;", "getInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;", "setInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;)V", "internalsentinelValue", "getInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release", "setInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release", "uploadAttempts", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$Builder;", "uploadUrl", "appVersion", "appPlatform", "failureReason", "sentinelValue", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalappPlatform;
        private String internalappVersion;
        private FailureReason internalfailureReason;
        private String internalsentinelValue;
        private Integer internaluploadAttempts;
        private String internaluploadUrl;

        public final Builder appPlatform(String appPlatform) {
            this.internalappPlatform = appPlatform;
            return this;
        }

        public final Builder appVersion(String appVersion) {
            this.internalappVersion = appVersion;
            return this;
        }

        public final UploadAssetEventData build() {
            return new UploadAssetEventData(this, null);
        }

        public final Builder failureReason(FailureReason failureReason) {
            this.internalfailureReason = failureReason;
            return this;
        }

        /* JADX INFO: renamed from: getInternalappPlatform$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalappPlatform() {
            return this.internalappPlatform;
        }

        /* JADX INFO: renamed from: getInternalappVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalappVersion() {
            return this.internalappVersion;
        }

        /* JADX INFO: renamed from: getInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final FailureReason getInternalfailureReason() {
            return this.internalfailureReason;
        }

        /* JADX INFO: renamed from: getInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsentinelValue() {
            return this.internalsentinelValue;
        }

        /* JADX INFO: renamed from: getInternaluploadAttempts$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaluploadAttempts() {
            return this.internaluploadAttempts;
        }

        /* JADX INFO: renamed from: getInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaluploadUrl() {
            return this.internaluploadUrl;
        }

        public final Builder sentinelValue(String sentinelValue) {
            this.internalsentinelValue = sentinelValue;
            return this;
        }

        public final void setInternalappPlatform$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalappPlatform = str;
        }

        public final void setInternalappVersion$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalappVersion = str;
        }

        public final void setInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release(FailureReason failureReason) {
            this.internalfailureReason = failureReason;
        }

        public final void setInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsentinelValue = str;
        }

        public final void setInternaluploadAttempts$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaluploadAttempts = num;
        }

        public final void setInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaluploadUrl = str;
        }

        public final Builder uploadAttempts(Integer uploadAttempts) {
            this.internaluploadAttempts = uploadAttempts;
            return this;
        }

        public final Builder uploadUrl(String uploadUrl) {
            this.internaluploadUrl = uploadUrl;
            return this;
        }
    }

    /* JADX INFO: compiled from: UploadAssetEventData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/UploadAssetEventData$FailureReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "EXPIRED_URL", NewsFeedMetrics.ERROR_TYPE_INVALID_URL, "NETWORK_ISSUE", UploadResult.SERVER_ERROR, UploadResult.CLIENT_ERROR, "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FailureReason {
        EXPIRED_URL("EXPIRED_URL"),
        MALFORMED_URL(NewsFeedMetrics.ERROR_TYPE_INVALID_URL),
        NETWORK_ISSUE("NETWORK_ISSUE"),
        SERVER_ERROR(UploadResult.SERVER_ERROR),
        CLIENT_ERROR(UploadResult.CLIENT_ERROR);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        FailureReason(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<FailureReason> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private UploadAssetEventData(Builder builder) {
        Integer internaluploadAttempts = builder.getInternaluploadAttempts();
        Intrinsics.checkNotNull(internaluploadAttempts);
        this.uploadAttempts = internaluploadAttempts.intValue();
        this.uploadUrl = builder.getInternaluploadUrl();
        this.appVersion = builder.getInternalappVersion();
        this.appPlatform = builder.getInternalappPlatform();
        this.failureReason = builder.getInternalfailureReason();
        this.sentinelValue = builder.getInternalsentinelValue();
    }

    public /* synthetic */ UploadAssetEventData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, UploadAssetEventData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.UploadAssetEventData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((UploadAssetEventData) other).hashCode()));
    }

    public final String getAppPlatform() {
        return this.appPlatform;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getSentinelValue() {
        return this.sentinelValue;
    }

    public final int getUploadAttempts() {
        return this.uploadAttempts;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.uploadAttempts) * 31;
        String str = this.uploadUrl;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.appVersion;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appPlatform;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        FailureReason failureReason = this.failureReason;
        int iHashCode5 = (iHashCode4 + (failureReason != null ? failureReason.hashCode() : 0)) * 31;
        String str4 = this.sentinelValue;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }
}
