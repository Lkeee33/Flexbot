package com.amazon.rabbit.vision.model.upload;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadVideoRequestModel.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestModel;", "", "header", "Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestHeader;", "payload", "Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestPayload;", "<init>", "(Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestHeader;Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestPayload;)V", "getHeader$RabbitAndroidVision_release", "()Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestHeader;", "getPayload$RabbitAndroidVision_release", "()Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestPayload;", "component1", "component1$RabbitAndroidVision_release", "component2", "component2$RabbitAndroidVision_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadVideoRequestModel {
    private final UploadVideoRequestHeader header;
    private final UploadVideoRequestPayload payload;

    public UploadVideoRequestModel(UploadVideoRequestHeader header, UploadVideoRequestPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    public /* synthetic */ UploadVideoRequestModel(UploadVideoRequestHeader uploadVideoRequestHeader, UploadVideoRequestPayload uploadVideoRequestPayload, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new UploadVideoRequestHeader(null, null, 3, null) : uploadVideoRequestHeader, uploadVideoRequestPayload);
    }

    public static /* synthetic */ UploadVideoRequestModel copy$default(UploadVideoRequestModel uploadVideoRequestModel, UploadVideoRequestHeader uploadVideoRequestHeader, UploadVideoRequestPayload uploadVideoRequestPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uploadVideoRequestHeader = uploadVideoRequestModel.header;
        }
        if ((i2 & 2) != 0) {
            uploadVideoRequestPayload = uploadVideoRequestModel.payload;
        }
        return uploadVideoRequestModel.copy(uploadVideoRequestHeader, uploadVideoRequestPayload);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidVision_release, reason: from getter */
    public final UploadVideoRequestHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidVision_release, reason: from getter */
    public final UploadVideoRequestPayload getPayload() {
        return this.payload;
    }

    public final UploadVideoRequestModel copy(UploadVideoRequestHeader header, UploadVideoRequestPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new UploadVideoRequestModel(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadVideoRequestModel)) {
            return false;
        }
        UploadVideoRequestModel uploadVideoRequestModel = (UploadVideoRequestModel) other;
        return Intrinsics.areEqual(this.header, uploadVideoRequestModel.header) && Intrinsics.areEqual(this.payload, uploadVideoRequestModel.payload);
    }

    public final UploadVideoRequestHeader getHeader$RabbitAndroidVision_release() {
        return this.header;
    }

    public final UploadVideoRequestPayload getPayload$RabbitAndroidVision_release() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "UploadVideoRequestModel(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
