package com.amazon.rabbit.vision.model.upload;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadVideoRequestModel.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestPayload;", "", "videoBase64", "", "videoInfo", "Lcom/google/gson/JsonObject;", "idempotencyToken", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "getVideoBase64$RabbitAndroidVision_release", "()Ljava/lang/String;", "getVideoInfo$RabbitAndroidVision_release", "()Lcom/google/gson/JsonObject;", "getIdempotencyToken$RabbitAndroidVision_release", "component1", "component1$RabbitAndroidVision_release", "component2", "component2$RabbitAndroidVision_release", "component3", "component3$RabbitAndroidVision_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadVideoRequestPayload {
    private final String idempotencyToken;
    private final String videoBase64;
    private final JsonObject videoInfo;

    public UploadVideoRequestPayload(String videoBase64, JsonObject videoInfo, String idempotencyToken) {
        Intrinsics.checkNotNullParameter(videoBase64, "videoBase64");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(idempotencyToken, "idempotencyToken");
        this.videoBase64 = videoBase64;
        this.videoInfo = videoInfo;
        this.idempotencyToken = idempotencyToken;
    }

    public static /* synthetic */ UploadVideoRequestPayload copy$default(UploadVideoRequestPayload uploadVideoRequestPayload, String str, JsonObject jsonObject, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uploadVideoRequestPayload.videoBase64;
        }
        if ((i2 & 2) != 0) {
            jsonObject = uploadVideoRequestPayload.videoInfo;
        }
        if ((i2 & 4) != 0) {
            str2 = uploadVideoRequestPayload.idempotencyToken;
        }
        return uploadVideoRequestPayload.copy(str, jsonObject, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidVision_release, reason: from getter */
    public final String getVideoBase64() {
        return this.videoBase64;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidVision_release, reason: from getter */
    public final JsonObject getVideoInfo() {
        return this.videoInfo;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidVision_release, reason: from getter */
    public final String getIdempotencyToken() {
        return this.idempotencyToken;
    }

    public final UploadVideoRequestPayload copy(String videoBase64, JsonObject videoInfo, String idempotencyToken) {
        Intrinsics.checkNotNullParameter(videoBase64, "videoBase64");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(idempotencyToken, "idempotencyToken");
        return new UploadVideoRequestPayload(videoBase64, videoInfo, idempotencyToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadVideoRequestPayload)) {
            return false;
        }
        UploadVideoRequestPayload uploadVideoRequestPayload = (UploadVideoRequestPayload) other;
        return Intrinsics.areEqual(this.videoBase64, uploadVideoRequestPayload.videoBase64) && Intrinsics.areEqual(this.videoInfo, uploadVideoRequestPayload.videoInfo) && Intrinsics.areEqual(this.idempotencyToken, uploadVideoRequestPayload.idempotencyToken);
    }

    public final String getIdempotencyToken$RabbitAndroidVision_release() {
        return this.idempotencyToken;
    }

    public final String getVideoBase64$RabbitAndroidVision_release() {
        return this.videoBase64;
    }

    public final JsonObject getVideoInfo$RabbitAndroidVision_release() {
        return this.videoInfo;
    }

    public int hashCode() {
        return this.idempotencyToken.hashCode() + ((this.videoInfo.hashCode() + (this.videoBase64.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.videoBase64;
        JsonObject jsonObject = this.videoInfo;
        String str2 = this.idempotencyToken;
        StringBuilder sb = new StringBuilder("UploadVideoRequestPayload(videoBase64=");
        sb.append(str);
        sb.append(", videoInfo=");
        sb.append(jsonObject);
        sb.append(", idempotencyToken=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
