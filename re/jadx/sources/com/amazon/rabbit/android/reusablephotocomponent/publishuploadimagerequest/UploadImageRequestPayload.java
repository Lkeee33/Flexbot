package com.amazon.rabbit.android.reusablephotocomponent.publishuploadimagerequest;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadImageRequestModel.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÀ\u0003¢\u0006\u0002\b\u0015J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/publishuploadimagerequest/UploadImageRequestPayload;", "", "imageBase64", "Lcom/google/gson/JsonPrimitive;", "imageInfos", "", "Lcom/google/gson/JsonElement;", "idempotencyTokens", "", "<init>", "(Lcom/google/gson/JsonPrimitive;Ljava/util/List;Ljava/util/List;)V", "getImageBase64$RabbitReusablePhotoComponent_Kotlin_release", "()Lcom/google/gson/JsonPrimitive;", "getImageInfos$RabbitReusablePhotoComponent_Kotlin_release", "()Ljava/util/List;", "getIdempotencyTokens$RabbitReusablePhotoComponent_Kotlin_release", "component1", "component1$RabbitReusablePhotoComponent_Kotlin_release", "component2", "component2$RabbitReusablePhotoComponent_Kotlin_release", "component3", "component3$RabbitReusablePhotoComponent_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadImageRequestPayload {
    private final List<String> idempotencyTokens;
    private final JsonPrimitive imageBase64;
    private final List<JsonElement> imageInfos;

    /* JADX WARN: Multi-variable type inference failed */
    public UploadImageRequestPayload(JsonPrimitive imageBase64, List<? extends JsonElement> imageInfos, List<String> idempotencyTokens) {
        Intrinsics.checkNotNullParameter(imageBase64, "imageBase64");
        Intrinsics.checkNotNullParameter(imageInfos, "imageInfos");
        Intrinsics.checkNotNullParameter(idempotencyTokens, "idempotencyTokens");
        this.imageBase64 = imageBase64;
        this.imageInfos = imageInfos;
        this.idempotencyTokens = idempotencyTokens;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadImageRequestPayload copy$default(UploadImageRequestPayload uploadImageRequestPayload, JsonPrimitive jsonPrimitive, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonPrimitive = uploadImageRequestPayload.imageBase64;
        }
        if ((i2 & 2) != 0) {
            list = uploadImageRequestPayload.imageInfos;
        }
        if ((i2 & 4) != 0) {
            list2 = uploadImageRequestPayload.idempotencyTokens;
        }
        return uploadImageRequestPayload.copy(jsonPrimitive, list, list2);
    }

    /* JADX INFO: renamed from: component1$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final JsonPrimitive getImageBase64() {
        return this.imageBase64;
    }

    public final List<JsonElement> component2$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.imageInfos;
    }

    public final List<String> component3$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.idempotencyTokens;
    }

    public final UploadImageRequestPayload copy(JsonPrimitive imageBase64, List<? extends JsonElement> imageInfos, List<String> idempotencyTokens) {
        Intrinsics.checkNotNullParameter(imageBase64, "imageBase64");
        Intrinsics.checkNotNullParameter(imageInfos, "imageInfos");
        Intrinsics.checkNotNullParameter(idempotencyTokens, "idempotencyTokens");
        return new UploadImageRequestPayload(imageBase64, imageInfos, idempotencyTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadImageRequestPayload)) {
            return false;
        }
        UploadImageRequestPayload uploadImageRequestPayload = (UploadImageRequestPayload) other;
        return Intrinsics.areEqual(this.imageBase64, uploadImageRequestPayload.imageBase64) && Intrinsics.areEqual(this.imageInfos, uploadImageRequestPayload.imageInfos) && Intrinsics.areEqual(this.idempotencyTokens, uploadImageRequestPayload.idempotencyTokens);
    }

    public final List<String> getIdempotencyTokens$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.idempotencyTokens;
    }

    public final JsonPrimitive getImageBase64$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.imageBase64;
    }

    public final List<JsonElement> getImageInfos$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.imageInfos;
    }

    public int hashCode() {
        return this.idempotencyTokens.hashCode() + B$$ExternalSyntheticOutline0.m(this.imageBase64.hashCode() * 31, 31, this.imageInfos);
    }

    public String toString() {
        JsonPrimitive jsonPrimitive = this.imageBase64;
        List<JsonElement> list = this.imageInfos;
        List<String> list2 = this.idempotencyTokens;
        StringBuilder sb = new StringBuilder("UploadImageRequestPayload(imageBase64=");
        sb.append(jsonPrimitive);
        sb.append(", imageInfos=");
        sb.append(list);
        sb.append(", idempotencyTokens=");
        return D$$ExternalSyntheticOutline0.m(sb, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
