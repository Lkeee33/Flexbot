package com.amazon.flex.rabbit.sentinel.statemachine.common;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.tools.SentinelSMStatusType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadAssetEventSM.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Jg\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/UploadAssetEventSM;", "", "uploadAttempts", "", "uploadUrl", "", "appVersion", "appPlatform", "failureReason", "Lcom/amazon/flex/rabbit/sentinel/statemachine/common/FailureReason;", "sentinelValue", "instructionId", "status", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/common/FailureReason;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;)V", "getUploadAttempts", "()I", "getUploadUrl", "()Ljava/lang/String;", "getAppVersion", "getAppPlatform", "getFailureReason", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/common/FailureReason;", "getSentinelValue", "getInstructionId", "getStatus", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadAssetEventSM {
    public static final int $stable = 0;
    private final String appPlatform;
    private final String appVersion;
    private final FailureReason failureReason;
    private final String instructionId;
    private final String sentinelValue;
    private final SentinelSMStatusType.InstructionStatus status;
    private final int uploadAttempts;
    private final String uploadUrl;

    public UploadAssetEventSM(int i2, String str, String str2, String str3, FailureReason failureReason, String str4, String str5, SentinelSMStatusType.InstructionStatus instructionStatus) {
        this.uploadAttempts = i2;
        this.uploadUrl = str;
        this.appVersion = str2;
        this.appPlatform = str3;
        this.failureReason = failureReason;
        this.sentinelValue = str4;
        this.instructionId = str5;
        this.status = instructionStatus;
    }

    public static /* synthetic */ UploadAssetEventSM copy$default(UploadAssetEventSM uploadAssetEventSM, int i2, String str, String str2, String str3, FailureReason failureReason, String str4, String str5, SentinelSMStatusType.InstructionStatus instructionStatus, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = uploadAssetEventSM.uploadAttempts;
        }
        if ((i3 & 2) != 0) {
            str = uploadAssetEventSM.uploadUrl;
        }
        if ((i3 & 4) != 0) {
            str2 = uploadAssetEventSM.appVersion;
        }
        if ((i3 & 8) != 0) {
            str3 = uploadAssetEventSM.appPlatform;
        }
        if ((i3 & 16) != 0) {
            failureReason = uploadAssetEventSM.failureReason;
        }
        if ((i3 & 32) != 0) {
            str4 = uploadAssetEventSM.sentinelValue;
        }
        if ((i3 & 64) != 0) {
            str5 = uploadAssetEventSM.instructionId;
        }
        if ((i3 & 128) != 0) {
            instructionStatus = uploadAssetEventSM.status;
        }
        String str6 = str5;
        SentinelSMStatusType.InstructionStatus instructionStatus2 = instructionStatus;
        FailureReason failureReason2 = failureReason;
        String str7 = str4;
        return uploadAssetEventSM.copy(i2, str, str2, str3, failureReason2, str7, str6, instructionStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUploadAttempts() {
        return this.uploadAttempts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppPlatform() {
        return this.appPlatform;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSentinelValue() {
        return this.sentinelValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInstructionId() {
        return this.instructionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
    }

    public final UploadAssetEventSM copy(int uploadAttempts, String uploadUrl, String appVersion, String appPlatform, FailureReason failureReason, String sentinelValue, String instructionId, SentinelSMStatusType.InstructionStatus status) {
        return new UploadAssetEventSM(uploadAttempts, uploadUrl, appVersion, appPlatform, failureReason, sentinelValue, instructionId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadAssetEventSM)) {
            return false;
        }
        UploadAssetEventSM uploadAssetEventSM = (UploadAssetEventSM) other;
        return this.uploadAttempts == uploadAssetEventSM.uploadAttempts && Intrinsics.areEqual(this.uploadUrl, uploadAssetEventSM.uploadUrl) && Intrinsics.areEqual(this.appVersion, uploadAssetEventSM.appVersion) && Intrinsics.areEqual(this.appPlatform, uploadAssetEventSM.appPlatform) && this.failureReason == uploadAssetEventSM.failureReason && Intrinsics.areEqual(this.sentinelValue, uploadAssetEventSM.sentinelValue) && Intrinsics.areEqual(this.instructionId, uploadAssetEventSM.instructionId) && this.status == uploadAssetEventSM.status;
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

    public final String getInstructionId() {
        return this.instructionId;
    }

    public final String getSentinelValue() {
        return this.sentinelValue;
    }

    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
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
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appPlatform;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FailureReason failureReason = this.failureReason;
        int iHashCode5 = (iHashCode4 + (failureReason == null ? 0 : failureReason.hashCode())) * 31;
        String str4 = this.sentinelValue;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.instructionId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SentinelSMStatusType.InstructionStatus instructionStatus = this.status;
        return iHashCode7 + (instructionStatus != null ? instructionStatus.hashCode() : 0);
    }

    public String toString() {
        int i2 = this.uploadAttempts;
        String str = this.uploadUrl;
        String str2 = this.appVersion;
        String str3 = this.appPlatform;
        FailureReason failureReason = this.failureReason;
        String str4 = this.sentinelValue;
        String str5 = this.instructionId;
        SentinelSMStatusType.InstructionStatus instructionStatus = this.status;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "UploadAssetEventSM(uploadAttempts=", ", uploadUrl=", str, ", appVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", appPlatform=", str3, ", failureReason=");
        sbM.append(failureReason);
        sbM.append(", sentinelValue=");
        sbM.append(str4);
        sbM.append(", instructionId=");
        sbM.append(str5);
        sbM.append(", status=");
        sbM.append(instructionStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
