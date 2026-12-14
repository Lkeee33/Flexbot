package com.amazon.flex.rabbit.sentinel.statemachine.common;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.tools.SentinelSMStatusType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.TakeSelfieEventData;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfieEventSM.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0090\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010AJ\u0014\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010E\u001a\u00020FHÖ\u0081\u0004J\n\u0010G\u001a\u00020\u0007HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006H"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/TakeSelfieEventSM;", "", "selfieTakenTime", "", "failureReason", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "executionType", "", "executionVersion", "", "launchType", "captureType", "fallbackReason", "faceDetectorDisabled", "sentinelValue", "instructionId", "status", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "<init>", "(JLcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;)V", "getSelfieTakenTime", "()J", "setSelfieTakenTime", "(J)V", "getFailureReason", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "setFailureReason", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;)V", "getExecutionType", "()Ljava/lang/String;", "setExecutionType", "(Ljava/lang/String;)V", "getExecutionVersion", "()Ljava/lang/Double;", "setExecutionVersion", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLaunchType", "setLaunchType", "getCaptureType", "setCaptureType", "getFallbackReason", "setFallbackReason", "getFaceDetectorDisabled", "setFaceDetectorDisabled", "getSentinelValue", "setSentinelValue", "getInstructionId", "setInstructionId", "getStatus", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "setStatus", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(JLcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;)Lcom/amazon/flex/rabbit/sentinel/statemachine/common/TakeSelfieEventSM;", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TakeSelfieEventSM {
    public static final int $stable = 8;
    private String captureType;
    private String executionType;
    private Double executionVersion;
    private String faceDetectorDisabled;
    private TakeSelfieEventData.FailureReason failureReason;
    private String fallbackReason;
    private String instructionId;
    private String launchType;
    private long selfieTakenTime;
    private String sentinelValue;
    private SentinelSMStatusType.InstructionStatus status;

    public TakeSelfieEventSM(long j2, TakeSelfieEventData.FailureReason failureReason, String str, Double d2, String str2, String str3, String str4, String str5, String str6, String str7, SentinelSMStatusType.InstructionStatus instructionStatus) {
        this.selfieTakenTime = j2;
        this.failureReason = failureReason;
        this.executionType = str;
        this.executionVersion = d2;
        this.launchType = str2;
        this.captureType = str3;
        this.fallbackReason = str4;
        this.faceDetectorDisabled = str5;
        this.sentinelValue = str6;
        this.instructionId = str7;
        this.status = instructionStatus;
    }

    public static /* synthetic */ TakeSelfieEventSM copy$default(TakeSelfieEventSM takeSelfieEventSM, long j2, TakeSelfieEventData.FailureReason failureReason, String str, Double d2, String str2, String str3, String str4, String str5, String str6, String str7, SentinelSMStatusType.InstructionStatus instructionStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = takeSelfieEventSM.selfieTakenTime;
        }
        return takeSelfieEventSM.copy(j2, (i2 & 2) != 0 ? takeSelfieEventSM.failureReason : failureReason, (i2 & 4) != 0 ? takeSelfieEventSM.executionType : str, (i2 & 8) != 0 ? takeSelfieEventSM.executionVersion : d2, (i2 & 16) != 0 ? takeSelfieEventSM.launchType : str2, (i2 & 32) != 0 ? takeSelfieEventSM.captureType : str3, (i2 & 64) != 0 ? takeSelfieEventSM.fallbackReason : str4, (i2 & 128) != 0 ? takeSelfieEventSM.faceDetectorDisabled : str5, (i2 & 256) != 0 ? takeSelfieEventSM.sentinelValue : str6, (i2 & 512) != 0 ? takeSelfieEventSM.instructionId : str7, (i2 & 1024) != 0 ? takeSelfieEventSM.status : instructionStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSelfieTakenTime() {
        return this.selfieTakenTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInstructionId() {
        return this.instructionId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TakeSelfieEventData.FailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExecutionType() {
        return this.executionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getExecutionVersion() {
        return this.executionVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLaunchType() {
        return this.launchType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCaptureType() {
        return this.captureType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFaceDetectorDisabled() {
        return this.faceDetectorDisabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSentinelValue() {
        return this.sentinelValue;
    }

    public final TakeSelfieEventSM copy(long selfieTakenTime, TakeSelfieEventData.FailureReason failureReason, String executionType, Double executionVersion, String launchType, String captureType, String fallbackReason, String faceDetectorDisabled, String sentinelValue, String instructionId, SentinelSMStatusType.InstructionStatus status) {
        return new TakeSelfieEventSM(selfieTakenTime, failureReason, executionType, executionVersion, launchType, captureType, fallbackReason, faceDetectorDisabled, sentinelValue, instructionId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakeSelfieEventSM)) {
            return false;
        }
        TakeSelfieEventSM takeSelfieEventSM = (TakeSelfieEventSM) other;
        return this.selfieTakenTime == takeSelfieEventSM.selfieTakenTime && this.failureReason == takeSelfieEventSM.failureReason && Intrinsics.areEqual(this.executionType, takeSelfieEventSM.executionType) && Intrinsics.areEqual((Object) this.executionVersion, (Object) takeSelfieEventSM.executionVersion) && Intrinsics.areEqual(this.launchType, takeSelfieEventSM.launchType) && Intrinsics.areEqual(this.captureType, takeSelfieEventSM.captureType) && Intrinsics.areEqual(this.fallbackReason, takeSelfieEventSM.fallbackReason) && Intrinsics.areEqual(this.faceDetectorDisabled, takeSelfieEventSM.faceDetectorDisabled) && Intrinsics.areEqual(this.sentinelValue, takeSelfieEventSM.sentinelValue) && Intrinsics.areEqual(this.instructionId, takeSelfieEventSM.instructionId) && this.status == takeSelfieEventSM.status;
    }

    public final String getCaptureType() {
        return this.captureType;
    }

    public final String getExecutionType() {
        return this.executionType;
    }

    public final Double getExecutionVersion() {
        return this.executionVersion;
    }

    public final String getFaceDetectorDisabled() {
        return this.faceDetectorDisabled;
    }

    public final TakeSelfieEventData.FailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    public final String getInstructionId() {
        return this.instructionId;
    }

    public final String getLaunchType() {
        return this.launchType;
    }

    public final long getSelfieTakenTime() {
        return this.selfieTakenTime;
    }

    public final String getSentinelValue() {
        return this.sentinelValue;
    }

    public final SentinelSMStatusType.InstructionStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.selfieTakenTime) * 31;
        TakeSelfieEventData.FailureReason failureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (failureReason == null ? 0 : failureReason.hashCode())) * 31;
        String str = this.executionType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.executionVersion;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str2 = this.launchType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.captureType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fallbackReason;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.faceDetectorDisabled;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sentinelValue;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.instructionId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        SentinelSMStatusType.InstructionStatus instructionStatus = this.status;
        return iHashCode10 + (instructionStatus != null ? instructionStatus.hashCode() : 0);
    }

    public final void setCaptureType(String str) {
        this.captureType = str;
    }

    public final void setExecutionType(String str) {
        this.executionType = str;
    }

    public final void setExecutionVersion(Double d2) {
        this.executionVersion = d2;
    }

    public final void setFaceDetectorDisabled(String str) {
        this.faceDetectorDisabled = str;
    }

    public final void setFailureReason(TakeSelfieEventData.FailureReason failureReason) {
        this.failureReason = failureReason;
    }

    public final void setFallbackReason(String str) {
        this.fallbackReason = str;
    }

    public final void setInstructionId(String str) {
        this.instructionId = str;
    }

    public final void setLaunchType(String str) {
        this.launchType = str;
    }

    public final void setSelfieTakenTime(long j2) {
        this.selfieTakenTime = j2;
    }

    public final void setSentinelValue(String str) {
        this.sentinelValue = str;
    }

    public final void setStatus(SentinelSMStatusType.InstructionStatus instructionStatus) {
        this.status = instructionStatus;
    }

    public String toString() {
        long j2 = this.selfieTakenTime;
        TakeSelfieEventData.FailureReason failureReason = this.failureReason;
        String str = this.executionType;
        Double d2 = this.executionVersion;
        String str2 = this.launchType;
        String str3 = this.captureType;
        String str4 = this.fallbackReason;
        String str5 = this.faceDetectorDisabled;
        String str6 = this.sentinelValue;
        String str7 = this.instructionId;
        SentinelSMStatusType.InstructionStatus instructionStatus = this.status;
        StringBuilder sb = new StringBuilder("TakeSelfieEventSM(selfieTakenTime=");
        sb.append(j2);
        sb.append(", failureReason=");
        sb.append(failureReason);
        sb.append(", executionType=");
        sb.append(str);
        sb.append(", executionVersion=");
        sb.append(d2);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, ", launchType=", str2, ", captureType=", str3);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, ", fallbackReason=", str4, ", faceDetectorDisabled=", str5);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, ", sentinelValue=", str6, ", instructionId=", str7);
        sb.append(", status=");
        sb.append(instructionStatus);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
