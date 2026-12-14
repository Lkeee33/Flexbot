package com.amazon.rabbit.vision.model.upload;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadVideoRequestModel.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/vision/model/upload/UploadVideoRequestHeader;", "", "model", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel$RabbitAndroidVision_release", "()Ljava/lang/String;", "getVersion$RabbitAndroidVision_release", "component1", "component1$RabbitAndroidVision_release", "component2", "component2$RabbitAndroidVision_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadVideoRequestHeader {
    private final String model;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public UploadVideoRequestHeader() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public UploadVideoRequestHeader(String model, String version) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(version, "version");
        this.model = model;
        this.version = version;
    }

    public /* synthetic */ UploadVideoRequestHeader(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "RabbitVisionVideoUploadService#UploadVideoRequest" : str, (i2 & 2) != 0 ? "1.0" : str2);
    }

    public static /* synthetic */ UploadVideoRequestHeader copy$default(UploadVideoRequestHeader uploadVideoRequestHeader, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uploadVideoRequestHeader.model;
        }
        if ((i2 & 2) != 0) {
            str2 = uploadVideoRequestHeader.version;
        }
        return uploadVideoRequestHeader.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidVision_release, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidVision_release, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final UploadVideoRequestHeader copy(String model, String version) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(version, "version");
        return new UploadVideoRequestHeader(model, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadVideoRequestHeader)) {
            return false;
        }
        UploadVideoRequestHeader uploadVideoRequestHeader = (UploadVideoRequestHeader) other;
        return Intrinsics.areEqual(this.model, uploadVideoRequestHeader.model) && Intrinsics.areEqual(this.version, uploadVideoRequestHeader.version);
    }

    public final String getModel$RabbitAndroidVision_release() {
        return this.model;
    }

    public final String getVersion$RabbitAndroidVision_release() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + (this.model.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("UploadVideoRequestHeader(model=", this.model, ", version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
