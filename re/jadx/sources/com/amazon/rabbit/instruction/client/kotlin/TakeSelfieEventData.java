package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfieEventData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002'(B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0096\u0082\u0004J\n\u0010%\u001a\u00020&H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData;", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$Builder;)V", "selfieTakenTime", "", "getSelfieTakenTime", "()J", "failureReason", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "getFailureReason", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "executionType", "", "getExecutionType", "()Ljava/lang/String;", "executionVersion", "", "getExecutionVersion", "()Ljava/lang/Double;", "Ljava/lang/Double;", "launchType", "getLaunchType", "captureType", "getCaptureType", "fallbackReason", "getFallbackReason", "faceDetectorDisabled", "getFaceDetectorDisabled", "sentinelValue", "getSentinelValue", "equals", "", "other", "", "hashCode", "", "FailureReason", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeSelfieEventData extends TypeSpecificEventData {
    private final String captureType;
    private final String executionType;
    private final Double executionVersion;
    private final String faceDetectorDisabled;
    private final FailureReason failureReason;
    private final String fallbackReason;
    private final String launchType;
    private final long selfieTakenTime;
    private final String sentinelValue;

    /* JADX INFO: compiled from: TakeSelfieEventData.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\fJ\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0012J\u0015\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0012J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0012J\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\u0012J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0012J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0012J\u0006\u00108\u001a\u000209R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010!\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010$\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001c\u0010'\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R\u001c\u0010*\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$Builder;", "", "<init>", "()V", "internalselfieTakenTime", "", "getInternalselfieTakenTime$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalselfieTakenTime$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalfailureReason", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "getInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "setInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;)V", "internalexecutionType", "", "getInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalexecutionVersion", "", "getInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internallaunchType", "getInternallaunchType$RabbitInstructionServiceClient_Kotlin_release", "setInternallaunchType$RabbitInstructionServiceClient_Kotlin_release", "internalcaptureType", "getInternalcaptureType$RabbitInstructionServiceClient_Kotlin_release", "setInternalcaptureType$RabbitInstructionServiceClient_Kotlin_release", "internalfallbackReason", "getInternalfallbackReason$RabbitInstructionServiceClient_Kotlin_release", "setInternalfallbackReason$RabbitInstructionServiceClient_Kotlin_release", "internalfaceDetectorDisabled", "getInternalfaceDetectorDisabled$RabbitInstructionServiceClient_Kotlin_release", "setInternalfaceDetectorDisabled$RabbitInstructionServiceClient_Kotlin_release", "internalsentinelValue", "getInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release", "setInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release", "selfieTakenTime", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$Builder;", "failureReason", "executionType", "executionVersion", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$Builder;", "launchType", "captureType", "fallbackReason", "faceDetectorDisabled", "sentinelValue", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalcaptureType;
        private String internalexecutionType;
        private Double internalexecutionVersion;
        private String internalfaceDetectorDisabled;
        private FailureReason internalfailureReason;
        private String internalfallbackReason;
        private String internallaunchType;
        private Long internalselfieTakenTime;
        private String internalsentinelValue;

        public final TakeSelfieEventData build() {
            return new TakeSelfieEventData(this, null);
        }

        public final Builder captureType(String captureType) {
            this.internalcaptureType = captureType;
            return this;
        }

        public final Builder executionType(String executionType) {
            this.internalexecutionType = executionType;
            return this;
        }

        public final Builder executionVersion(Double executionVersion) {
            this.internalexecutionVersion = executionVersion;
            return this;
        }

        public final Builder faceDetectorDisabled(String faceDetectorDisabled) {
            this.internalfaceDetectorDisabled = faceDetectorDisabled;
            return this;
        }

        public final Builder failureReason(FailureReason failureReason) {
            this.internalfailureReason = failureReason;
            return this;
        }

        public final Builder fallbackReason(String fallbackReason) {
            this.internalfallbackReason = fallbackReason;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcaptureType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcaptureType() {
            return this.internalcaptureType;
        }

        /* JADX INFO: renamed from: getInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexecutionType() {
            return this.internalexecutionType;
        }

        /* JADX INFO: renamed from: getInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternalexecutionVersion() {
            return this.internalexecutionVersion;
        }

        /* JADX INFO: renamed from: getInternalfaceDetectorDisabled$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfaceDetectorDisabled() {
            return this.internalfaceDetectorDisabled;
        }

        /* JADX INFO: renamed from: getInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final FailureReason getInternalfailureReason() {
            return this.internalfailureReason;
        }

        /* JADX INFO: renamed from: getInternalfallbackReason$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfallbackReason() {
            return this.internalfallbackReason;
        }

        /* JADX INFO: renamed from: getInternallaunchType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallaunchType() {
            return this.internallaunchType;
        }

        /* JADX INFO: renamed from: getInternalselfieTakenTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalselfieTakenTime() {
            return this.internalselfieTakenTime;
        }

        /* JADX INFO: renamed from: getInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsentinelValue() {
            return this.internalsentinelValue;
        }

        public final Builder launchType(String launchType) {
            this.internallaunchType = launchType;
            return this;
        }

        public final Builder selfieTakenTime(Long selfieTakenTime) {
            this.internalselfieTakenTime = selfieTakenTime;
            return this;
        }

        public final Builder sentinelValue(String sentinelValue) {
            this.internalsentinelValue = sentinelValue;
            return this;
        }

        public final void setInternalcaptureType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcaptureType = str;
        }

        public final void setInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexecutionType = str;
        }

        public final void setInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internalexecutionVersion = d2;
        }

        public final void setInternalfaceDetectorDisabled$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfaceDetectorDisabled = str;
        }

        public final void setInternalfailureReason$RabbitInstructionServiceClient_Kotlin_release(FailureReason failureReason) {
            this.internalfailureReason = failureReason;
        }

        public final void setInternalfallbackReason$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfallbackReason = str;
        }

        public final void setInternallaunchType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallaunchType = str;
        }

        public final void setInternalselfieTakenTime$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalselfieTakenTime = l2;
        }

        public final void setInternalsentinelValue$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsentinelValue = str;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieEventData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfieEventData$FailureReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NO_FRONT_CAMERA", "PROBLEM_REPORTED", "FACE_DETECTOR_ERROR", "INCONCLUSIVE", "FACE_API_NOT_AVAILABLE", "GOOGLE_PLAY_SERVICE_NOT_AVAILABLE", "BY_PASSING_SELFIE_WITHOUT_FACE_DETECTOR", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FailureReason {
        NO_FRONT_CAMERA("NO_FRONT_CAMERA"),
        PROBLEM_REPORTED("PROBLEM_REPORTED"),
        FACE_DETECTOR_ERROR("FACE_DETECTOR_ERROR"),
        INCONCLUSIVE("INCONCLUSIVE"),
        FACE_API_NOT_AVAILABLE("FACE_API_NOT_AVAILABLE"),
        GOOGLE_PLAY_SERVICE_NOT_AVAILABLE("GOOGLE_PLAY_SERVICE_NOT_AVAILABLE"),
        BY_PASSING_SELFIE_WITHOUT_FACE_DETECTOR("BY_PASSING_SELFIE_WITHOUT_FACE_DETECTOR");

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

    private TakeSelfieEventData(Builder builder) {
        Long internalselfieTakenTime = builder.getInternalselfieTakenTime();
        Intrinsics.checkNotNull(internalselfieTakenTime);
        this.selfieTakenTime = internalselfieTakenTime.longValue();
        this.failureReason = builder.getInternalfailureReason();
        this.executionType = builder.getInternalexecutionType();
        this.executionVersion = builder.getInternalexecutionVersion();
        this.launchType = builder.getInternallaunchType();
        this.captureType = builder.getInternalcaptureType();
        this.fallbackReason = builder.getInternalfallbackReason();
        this.faceDetectorDisabled = builder.getInternalfaceDetectorDisabled();
        this.sentinelValue = builder.getInternalsentinelValue();
    }

    public /* synthetic */ TakeSelfieEventData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TakeSelfieEventData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TakeSelfieEventData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TakeSelfieEventData) other).hashCode()));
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

    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getFallbackReason() {
        return this.fallbackReason;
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

    public int hashCode() {
        int iHashCode = Long.hashCode(this.selfieTakenTime) * 31;
        FailureReason failureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (failureReason != null ? failureReason.hashCode() : 0)) * 31;
        String str = this.executionType;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Double d2 = this.executionVersion;
        int iHashCode4 = (iHashCode3 + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        String str2 = this.launchType;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.captureType;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.fallbackReason;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.faceDetectorDisabled;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.sentinelValue;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }
}
