package com.amazon.rabbit.instruction.client.kotlin;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfie.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002@AB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010<\u001a\u0002042\b\u0010=\u001a\u0004\u0018\u00010>H\u0096\u0082\u0004J\n\u0010?\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0015\u0010 \u001a\u0004\u0018\u00010!¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000fR\u0015\u0010'\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b(\u0010\u001aR\u0015\u0010)\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b*\u0010\u001aR\u0013\u0010+\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0015\u0010-\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b.\u0010\u001aR\u0015\u0010/\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b0\u0010\u001aR\u0013\u00101\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u0015\u00103\u001a\u0004\u0018\u000104¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u0013\u00108\u001a\u0004\u0018\u000109¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006B"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", "directions", "getDirections", "photoTips", "", "getPhotoTips", "()Ljava/util/List;", "uploadUrl", "getUploadUrl", "width", "", "getWidth", "()I", "height", "getHeight", "widthV2", "getWidthV2", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "heightV2", "getHeightV2", "executionType", "getExecutionType", "executionVersion", "", "getExecutionVersion", "()Ljava/lang/Double;", "Ljava/lang/Double;", "errorTypeMessage", "getErrorTypeMessage", "pollingFrequencyMillis", "getPollingFrequencyMillis", "timeoutDurationMillis", "getTimeoutDurationMillis", "selfieCaptureType", "getSelfieCaptureType", "autoSelfieRetriesBeforeFallback", "getAutoSelfieRetriesBeforeFallback", "faceDetectionTimeLimitBeforeFallbackSeconds", "getFaceDetectionTimeLimitBeforeFallbackSeconds", "value", "getValue", "sentinelOverrideEnabled", "", "getSentinelOverrideEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "biometricChallengeType", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;", "getBiometricChallengeType", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;", "equals", "other", "", "hashCode", "BiometricChallengeType", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeSelfie extends InstructionTypeData {
    private final Integer autoSelfieRetriesBeforeFallback;
    private final BiometricChallengeType biometricChallengeType;
    private final String directions;
    private final List<String> errorTypeMessage;
    private final String executionType;
    private final Double executionVersion;
    private final Integer faceDetectionTimeLimitBeforeFallbackSeconds;
    private final int height;
    private final Integer heightV2;
    private final List<String> photoTips;
    private final Integer pollingFrequencyMillis;
    private final String selfieCaptureType;
    private final Boolean sentinelOverrideEnabled;
    private final Integer timeoutDurationMillis;
    private final String title;
    private final String uploadUrl;
    private final String value;
    private final int width;
    private final Integer widthV2;

    /* JADX INFO: compiled from: TakeSelfie.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;", "", "<init>", "(Ljava/lang/String;I)V", "SELFIE", "LIVENESS", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BiometricChallengeType {
        SELFIE,
        LIVENESS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BiometricChallengeType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TakeSelfie.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010R\u001a\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010\u0005J\u0010\u0010S\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\u0005J\u0016\u0010T\u001a\u00020\u00002\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eJ\u0010\u0010U\u001a\u00020\u00002\b\u0010U\u001a\u0004\u0018\u00010\u0005J\u0015\u0010V\u001a\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0015\u0010X\u001a\u00020\u00002\b\u0010X\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0015\u0010Y\u001a\u00020\u00002\b\u0010Y\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0015\u0010Z\u001a\u00020\u00002\b\u0010Z\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0010\u0010[\u001a\u00020\u00002\b\u0010[\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\\\u001a\u00020\u00002\b\u0010\\\u001a\u0004\u0018\u00010*¢\u0006\u0002\u0010]J\u0016\u0010^\u001a\u00020\u00002\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eJ\u0015\u0010_\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0015\u0010`\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0010\u0010a\u001a\u00020\u00002\b\u0010a\u001a\u0004\u0018\u00010\u0005J\u0015\u0010b\u001a\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0015\u0010c\u001a\u00020\u00002\b\u0010c\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010WJ\u0010\u0010d\u001a\u00020\u00002\b\u0010d\u001a\u0004\u0018\u00010\u0005J\u0015\u0010e\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010F¢\u0006\u0002\u0010fJ\u0010\u0010g\u001a\u00020\u00002\b\u0010g\u001a\u0004\u0018\u00010MJ\u0006\u0010h\u001a\u00020iR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001e\u0010 \u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\u001e\u0010#\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001c\u0010&\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR\u001e\u0010)\u001a\u0004\u0018\u00010*X\u0080\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u0010\u0012R\u001e\u00103\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001e\u00106\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u0010\u001bR\u001c\u00109\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR\u001e\u0010<\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b=\u0010\u0019\"\u0004\b>\u0010\u001bR\u001e\u0010?\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010\u001bR\u001c\u0010B\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR\u001e\u0010E\u001a\u0004\u0018\u00010FX\u0080\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006j"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldirections", "getInternaldirections$RabbitInstructionServiceClient_Kotlin_release", "setInternaldirections$RabbitInstructionServiceClient_Kotlin_release", "internalphotoTips", "", "getInternalphotoTips$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalphotoTips$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internaluploadUrl", "getInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release", "setInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release", "internalwidth", "", "getInternalwidth$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalwidth$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalheight", "getInternalheight$RabbitInstructionServiceClient_Kotlin_release", "setInternalheight$RabbitInstructionServiceClient_Kotlin_release", "internalwidthV2", "getInternalwidthV2$RabbitInstructionServiceClient_Kotlin_release", "setInternalwidthV2$RabbitInstructionServiceClient_Kotlin_release", "internalheightV2", "getInternalheightV2$RabbitInstructionServiceClient_Kotlin_release", "setInternalheightV2$RabbitInstructionServiceClient_Kotlin_release", "internalexecutionType", "getInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release", "setInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release", "internalexecutionVersion", "", "getInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internalerrorTypeMessage", "getInternalerrorTypeMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalerrorTypeMessage$RabbitInstructionServiceClient_Kotlin_release", "internalpollingFrequencyMillis", "getInternalpollingFrequencyMillis$RabbitInstructionServiceClient_Kotlin_release", "setInternalpollingFrequencyMillis$RabbitInstructionServiceClient_Kotlin_release", "internaltimeoutDurationMillis", "getInternaltimeoutDurationMillis$RabbitInstructionServiceClient_Kotlin_release", "setInternaltimeoutDurationMillis$RabbitInstructionServiceClient_Kotlin_release", "internalselfieCaptureType", "getInternalselfieCaptureType$RabbitInstructionServiceClient_Kotlin_release", "setInternalselfieCaptureType$RabbitInstructionServiceClient_Kotlin_release", "internalautoSelfieRetriesBeforeFallback", "getInternalautoSelfieRetriesBeforeFallback$RabbitInstructionServiceClient_Kotlin_release", "setInternalautoSelfieRetriesBeforeFallback$RabbitInstructionServiceClient_Kotlin_release", "internalfaceDetectionTimeLimitBeforeFallbackSeconds", "getInternalfaceDetectionTimeLimitBeforeFallbackSeconds$RabbitInstructionServiceClient_Kotlin_release", "setInternalfaceDetectionTimeLimitBeforeFallbackSeconds$RabbitInstructionServiceClient_Kotlin_release", "internalvalue", "getInternalvalue$RabbitInstructionServiceClient_Kotlin_release", "setInternalvalue$RabbitInstructionServiceClient_Kotlin_release", "internalsentinelOverrideEnabled", "", "getInternalsentinelOverrideEnabled$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalsentinelOverrideEnabled$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalbiometricChallengeType", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;", "getInternalbiometricChallengeType$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;", "setInternalbiometricChallengeType$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$BiometricChallengeType;)V", "title", "directions", "photoTips", "uploadUrl", "width", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;", "height", "widthV2", "heightV2", "executionType", "executionVersion", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;", "errorTypeMessage", "pollingFrequencyMillis", "timeoutDurationMillis", "selfieCaptureType", "autoSelfieRetriesBeforeFallback", "faceDetectionTimeLimitBeforeFallbackSeconds", "value", "sentinelOverrideEnabled", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie$Builder;", "biometricChallengeType", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TakeSelfie;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Integer internalautoSelfieRetriesBeforeFallback;
        private BiometricChallengeType internalbiometricChallengeType;
        private String internaldirections;
        private List<String> internalerrorTypeMessage;
        private String internalexecutionType;
        private Double internalexecutionVersion;
        private Integer internalfaceDetectionTimeLimitBeforeFallbackSeconds;
        private Integer internalheight;
        private Integer internalheightV2;
        private List<String> internalphotoTips;
        private Integer internalpollingFrequencyMillis;
        private String internalselfieCaptureType;
        private Boolean internalsentinelOverrideEnabled;
        private Integer internaltimeoutDurationMillis;
        private String internaltitle;
        private String internaluploadUrl;
        private String internalvalue;
        private Integer internalwidth;
        private Integer internalwidthV2;

        public final Builder autoSelfieRetriesBeforeFallback(Integer autoSelfieRetriesBeforeFallback) {
            this.internalautoSelfieRetriesBeforeFallback = autoSelfieRetriesBeforeFallback;
            return this;
        }

        public final Builder biometricChallengeType(BiometricChallengeType biometricChallengeType) {
            this.internalbiometricChallengeType = biometricChallengeType;
            return this;
        }

        public final TakeSelfie build() {
            return new TakeSelfie(this, null);
        }

        public final Builder directions(String directions) {
            this.internaldirections = directions;
            return this;
        }

        public final Builder errorTypeMessage(List<String> errorTypeMessage) {
            this.internalerrorTypeMessage = errorTypeMessage;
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

        public final Builder faceDetectionTimeLimitBeforeFallbackSeconds(Integer faceDetectionTimeLimitBeforeFallbackSeconds) {
            this.internalfaceDetectionTimeLimitBeforeFallbackSeconds = faceDetectionTimeLimitBeforeFallbackSeconds;
            return this;
        }

        /* JADX INFO: renamed from: getInternalautoSelfieRetriesBeforeFallback$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalautoSelfieRetriesBeforeFallback() {
            return this.internalautoSelfieRetriesBeforeFallback;
        }

        /* JADX INFO: renamed from: getInternalbiometricChallengeType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final BiometricChallengeType getInternalbiometricChallengeType() {
            return this.internalbiometricChallengeType;
        }

        /* JADX INFO: renamed from: getInternaldirections$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldirections() {
            return this.internaldirections;
        }

        public final List<String> getInternalerrorTypeMessage$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalerrorTypeMessage;
        }

        /* JADX INFO: renamed from: getInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexecutionType() {
            return this.internalexecutionType;
        }

        /* JADX INFO: renamed from: getInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternalexecutionVersion() {
            return this.internalexecutionVersion;
        }

        /* JADX INFO: renamed from: getInternalfaceDetectionTimeLimitBeforeFallbackSeconds$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalfaceDetectionTimeLimitBeforeFallbackSeconds() {
            return this.internalfaceDetectionTimeLimitBeforeFallbackSeconds;
        }

        /* JADX INFO: renamed from: getInternalheight$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalheight() {
            return this.internalheight;
        }

        /* JADX INFO: renamed from: getInternalheightV2$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalheightV2() {
            return this.internalheightV2;
        }

        public final List<String> getInternalphotoTips$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalphotoTips;
        }

        /* JADX INFO: renamed from: getInternalpollingFrequencyMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpollingFrequencyMillis() {
            return this.internalpollingFrequencyMillis;
        }

        /* JADX INFO: renamed from: getInternalselfieCaptureType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalselfieCaptureType() {
            return this.internalselfieCaptureType;
        }

        /* JADX INFO: renamed from: getInternalsentinelOverrideEnabled$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalsentinelOverrideEnabled() {
            return this.internalsentinelOverrideEnabled;
        }

        /* JADX INFO: renamed from: getInternaltimeoutDurationMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaltimeoutDurationMillis() {
            return this.internaltimeoutDurationMillis;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        /* JADX INFO: renamed from: getInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaluploadUrl() {
            return this.internaluploadUrl;
        }

        /* JADX INFO: renamed from: getInternalvalue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalvalue() {
            return this.internalvalue;
        }

        /* JADX INFO: renamed from: getInternalwidth$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalwidth() {
            return this.internalwidth;
        }

        /* JADX INFO: renamed from: getInternalwidthV2$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalwidthV2() {
            return this.internalwidthV2;
        }

        public final Builder height(Integer height) {
            this.internalheight = height;
            return this;
        }

        public final Builder heightV2(Integer heightV2) {
            this.internalheightV2 = heightV2;
            return this;
        }

        public final Builder photoTips(List<String> photoTips) {
            this.internalphotoTips = photoTips;
            return this;
        }

        public final Builder pollingFrequencyMillis(Integer pollingFrequencyMillis) {
            this.internalpollingFrequencyMillis = pollingFrequencyMillis;
            return this;
        }

        public final Builder selfieCaptureType(String selfieCaptureType) {
            this.internalselfieCaptureType = selfieCaptureType;
            return this;
        }

        public final Builder sentinelOverrideEnabled(Boolean sentinelOverrideEnabled) {
            this.internalsentinelOverrideEnabled = sentinelOverrideEnabled;
            return this;
        }

        public final void setInternalautoSelfieRetriesBeforeFallback$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalautoSelfieRetriesBeforeFallback = num;
        }

        public final void setInternalbiometricChallengeType$RabbitInstructionServiceClient_Kotlin_release(BiometricChallengeType biometricChallengeType) {
            this.internalbiometricChallengeType = biometricChallengeType;
        }

        public final void setInternaldirections$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldirections = str;
        }

        public final void setInternalerrorTypeMessage$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalerrorTypeMessage = list;
        }

        public final void setInternalexecutionType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexecutionType = str;
        }

        public final void setInternalexecutionVersion$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internalexecutionVersion = d2;
        }

        public final void setInternalfaceDetectionTimeLimitBeforeFallbackSeconds$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalfaceDetectionTimeLimitBeforeFallbackSeconds = num;
        }

        public final void setInternalheight$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalheight = num;
        }

        public final void setInternalheightV2$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalheightV2 = num;
        }

        public final void setInternalphotoTips$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalphotoTips = list;
        }

        public final void setInternalpollingFrequencyMillis$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpollingFrequencyMillis = num;
        }

        public final void setInternalselfieCaptureType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalselfieCaptureType = str;
        }

        public final void setInternalsentinelOverrideEnabled$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalsentinelOverrideEnabled = bool;
        }

        public final void setInternaltimeoutDurationMillis$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaltimeoutDurationMillis = num;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final void setInternaluploadUrl$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaluploadUrl = str;
        }

        public final void setInternalvalue$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalvalue = str;
        }

        public final void setInternalwidth$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalwidth = num;
        }

        public final void setInternalwidthV2$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalwidthV2 = num;
        }

        public final Builder timeoutDurationMillis(Integer timeoutDurationMillis) {
            this.internaltimeoutDurationMillis = timeoutDurationMillis;
            return this;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }

        public final Builder uploadUrl(String uploadUrl) {
            this.internaluploadUrl = uploadUrl;
            return this;
        }

        public final Builder value(String value) {
            this.internalvalue = value;
            return this;
        }

        public final Builder width(Integer width) {
            this.internalwidth = width;
            return this;
        }

        public final Builder widthV2(Integer widthV2) {
            this.internalwidthV2 = widthV2;
            return this;
        }
    }

    private TakeSelfie(Builder builder) {
        String internaltitle = builder.getInternaltitle();
        Intrinsics.checkNotNull(internaltitle);
        this.title = internaltitle;
        String internaldirections = builder.getInternaldirections();
        Intrinsics.checkNotNull(internaldirections);
        this.directions = internaldirections;
        List<String> internalphotoTips$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalphotoTips$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalphotoTips$RabbitInstructionServiceClient_Kotlin_release);
        this.photoTips = internalphotoTips$RabbitInstructionServiceClient_Kotlin_release;
        String internaluploadUrl = builder.getInternaluploadUrl();
        Intrinsics.checkNotNull(internaluploadUrl);
        this.uploadUrl = internaluploadUrl;
        Integer internalwidth = builder.getInternalwidth();
        Intrinsics.checkNotNull(internalwidth);
        this.width = internalwidth.intValue();
        Integer internalheight = builder.getInternalheight();
        Intrinsics.checkNotNull(internalheight);
        this.height = internalheight.intValue();
        this.widthV2 = builder.getInternalwidthV2();
        this.heightV2 = builder.getInternalheightV2();
        this.executionType = builder.getInternalexecutionType();
        this.executionVersion = builder.getInternalexecutionVersion();
        this.errorTypeMessage = builder.getInternalerrorTypeMessage$RabbitInstructionServiceClient_Kotlin_release();
        this.pollingFrequencyMillis = builder.getInternalpollingFrequencyMillis();
        this.timeoutDurationMillis = builder.getInternaltimeoutDurationMillis();
        this.selfieCaptureType = builder.getInternalselfieCaptureType();
        this.autoSelfieRetriesBeforeFallback = builder.getInternalautoSelfieRetriesBeforeFallback();
        this.faceDetectionTimeLimitBeforeFallbackSeconds = builder.getInternalfaceDetectionTimeLimitBeforeFallbackSeconds();
        this.value = builder.getInternalvalue();
        this.sentinelOverrideEnabled = builder.getInternalsentinelOverrideEnabled();
        this.biometricChallengeType = builder.getInternalbiometricChallengeType();
    }

    public /* synthetic */ TakeSelfie(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TakeSelfie.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TakeSelfie");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TakeSelfie) other).hashCode()));
    }

    public final Integer getAutoSelfieRetriesBeforeFallback() {
        return this.autoSelfieRetriesBeforeFallback;
    }

    public final BiometricChallengeType getBiometricChallengeType() {
        return this.biometricChallengeType;
    }

    public final String getDirections() {
        return this.directions;
    }

    public final List<String> getErrorTypeMessage() {
        return this.errorTypeMessage;
    }

    public final String getExecutionType() {
        return this.executionType;
    }

    public final Double getExecutionVersion() {
        return this.executionVersion;
    }

    public final Integer getFaceDetectionTimeLimitBeforeFallbackSeconds() {
        return this.faceDetectionTimeLimitBeforeFallbackSeconds;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Integer getHeightV2() {
        return this.heightV2;
    }

    public final List<String> getPhotoTips() {
        return this.photoTips;
    }

    public final Integer getPollingFrequencyMillis() {
        return this.pollingFrequencyMillis;
    }

    public final String getSelfieCaptureType() {
        return this.selfieCaptureType;
    }

    public final Boolean getSentinelOverrideEnabled() {
        return this.sentinelOverrideEnabled;
    }

    public final Integer getTimeoutDurationMillis() {
        return this.timeoutDurationMillis;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public final String getValue() {
        return this.value;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Integer getWidthV2() {
        return this.widthV2;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.height, F$$ExternalSyntheticOutline0.m(this.width, c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.directions), 31, this.photoTips), 31, this.uploadUrl), 31), 31);
        Integer num = this.widthV2;
        int iHashCode = (iM + (num != null ? Integer.hashCode(num.intValue()) : 0)) * 31;
        Integer num2 = this.heightV2;
        int iHashCode2 = (iHashCode + (num2 != null ? Integer.hashCode(num2.intValue()) : 0)) * 31;
        String str = this.executionType;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Double d2 = this.executionVersion;
        int iHashCode4 = (iHashCode3 + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        List<String> list = this.errorTypeMessage;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        Integer num3 = this.pollingFrequencyMillis;
        int iHashCode6 = (iHashCode5 + (num3 != null ? Integer.hashCode(num3.intValue()) : 0)) * 31;
        Integer num4 = this.timeoutDurationMillis;
        int iHashCode7 = (iHashCode6 + (num4 != null ? Integer.hashCode(num4.intValue()) : 0)) * 31;
        String str2 = this.selfieCaptureType;
        int iHashCode8 = (iHashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num5 = this.autoSelfieRetriesBeforeFallback;
        int iHashCode9 = (iHashCode8 + (num5 != null ? Integer.hashCode(num5.intValue()) : 0)) * 31;
        Integer num6 = this.faceDetectionTimeLimitBeforeFallbackSeconds;
        int iHashCode10 = (iHashCode9 + (num6 != null ? Integer.hashCode(num6.intValue()) : 0)) * 31;
        String str3 = this.value;
        int iHashCode11 = (iHashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.sentinelOverrideEnabled;
        int iHashCode12 = (iHashCode11 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        BiometricChallengeType biometricChallengeType = this.biometricChallengeType;
        return iHashCode12 + (biometricChallengeType != null ? biometricChallengeType.hashCode() : 0);
    }
}
