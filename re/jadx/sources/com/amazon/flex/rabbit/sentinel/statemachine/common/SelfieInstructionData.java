package com.amazon.flex.rabbit.sentinel.statemachine.common;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SentinelInstructionData.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u000bR\u0014\u0010!\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005R\u0014\u0010#\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0016R\u0014\u0010%\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0016R\u0014\u0010'\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005R\u0014\u0010)\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0016R\u0014\u0010+\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0014\u0010-\u001a\u0004\u0018\u00010.X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010/R\u0014\u00100\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0005R\u0014\u00102\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0005R\u0014\u00104\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0005¨\u00066À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/SelfieInstructionData;", "", "title", "", "getTitle", "()Ljava/lang/String;", "directions", "getDirections", "photoTips", "", "getPhotoTips", "()Ljava/util/List;", "uploadUrl", "getUploadUrl", "width", "", "getWidth", "()I", "height", "getHeight", "widthV2", "getWidthV2", "()Ljava/lang/Integer;", "heightV2", "getHeightV2", "executionType", "getExecutionType", "executionVersion", "", "getExecutionVersion", "()Ljava/lang/Double;", "errorTypeMessage", "getErrorTypeMessage", "onFailure", "getOnFailure", "pollingFrequencyMillis", "getPollingFrequencyMillis", "timeoutDurationMillis", "getTimeoutDurationMillis", "selfieCaptureType", "getSelfieCaptureType", "autoSelfieRetriesBeforeFallback", "getAutoSelfieRetriesBeforeFallback", "faceDetectionTimeLimitBeforeFallbackSeconds", "getFaceDetectionTimeLimitBeforeFallbackSeconds", "isSentinelOverrideEnabled", "", "()Ljava/lang/Boolean;", "value", "getValue", "status", "getStatus", "id", "getId", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelfieInstructionData {
    Integer getAutoSelfieRetriesBeforeFallback();

    String getDirections();

    List<String> getErrorTypeMessage();

    String getExecutionType();

    Double getExecutionVersion();

    Integer getFaceDetectionTimeLimitBeforeFallbackSeconds();

    int getHeight();

    Integer getHeightV2();

    String getId();

    String getOnFailure();

    List<String> getPhotoTips();

    Integer getPollingFrequencyMillis();

    String getSelfieCaptureType();

    String getStatus();

    Integer getTimeoutDurationMillis();

    String getTitle();

    String getUploadUrl();

    String getValue();

    int getWidth();

    Integer getWidthV2();

    Boolean isSentinelOverrideEnabled();
}
