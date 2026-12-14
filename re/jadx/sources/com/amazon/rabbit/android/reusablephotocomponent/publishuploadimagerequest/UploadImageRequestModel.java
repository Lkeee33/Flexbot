package com.amazon.rabbit.android.reusablephotocomponent.publishuploadimagerequest;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadImageRequestModel.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestModel;", "", "header", "Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestHeader;", "payload", "Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestPayload;", "<init>", "(Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestHeader;Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestPayload;)V", "getHeader$RabbitReusablePhotoComponent_Kotlin_release", "()Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestHeader;", "getPayload$RabbitReusablePhotoComponent_Kotlin_release", "()Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestPayload;", "component1", "component1$RabbitReusablePhotoComponent_Kotlin_release", "component2", "component2$RabbitReusablePhotoComponent_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadImageRequestModel {
    private final UploadImageRequestHeader header;
    private final UploadImageRequestPayload payload;

    public UploadImageRequestModel(UploadImageRequestHeader header, UploadImageRequestPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    public /* synthetic */ UploadImageRequestModel(UploadImageRequestHeader uploadImageRequestHeader, UploadImageRequestPayload uploadImageRequestPayload, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new UploadImageRequestHeader(null, null, 3, null) : uploadImageRequestHeader, uploadImageRequestPayload);
    }

    public static /* synthetic */ UploadImageRequestModel copy$default(UploadImageRequestModel uploadImageRequestModel, UploadImageRequestHeader uploadImageRequestHeader, UploadImageRequestPayload uploadImageRequestPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uploadImageRequestHeader = uploadImageRequestModel.header;
        }
        if ((i2 & 2) != 0) {
            uploadImageRequestPayload = uploadImageRequestModel.payload;
        }
        return uploadImageRequestModel.copy(uploadImageRequestHeader, uploadImageRequestPayload);
    }

    /* JADX INFO: renamed from: component1$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final UploadImageRequestHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final UploadImageRequestPayload getPayload() {
        return this.payload;
    }

    public final UploadImageRequestModel copy(UploadImageRequestHeader header, UploadImageRequestPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new UploadImageRequestModel(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadImageRequestModel)) {
            return false;
        }
        UploadImageRequestModel uploadImageRequestModel = (UploadImageRequestModel) other;
        return Intrinsics.areEqual(this.header, uploadImageRequestModel.header) && Intrinsics.areEqual(this.payload, uploadImageRequestModel.payload);
    }

    public final UploadImageRequestHeader getHeader$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.header;
    }

    public final UploadImageRequestPayload getPayload$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "UploadImageRequestModel(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
