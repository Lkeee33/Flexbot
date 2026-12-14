package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/PhotoAttributeWithFilePath;", "", "filePath", "", "photoId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFilePath$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getPhotoId$RabbitAndroidQuestionVerification_release", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoAttributeWithFilePath {
    private final String filePath;
    private final String photoId;

    public PhotoAttributeWithFilePath(String filePath, String photoId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        this.filePath = filePath;
        this.photoId = photoId;
    }

    public static /* synthetic */ PhotoAttributeWithFilePath copy$default(PhotoAttributeWithFilePath photoAttributeWithFilePath, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoAttributeWithFilePath.filePath;
        }
        if ((i2 & 2) != 0) {
            str2 = photoAttributeWithFilePath.photoId;
        }
        return photoAttributeWithFilePath.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    public final PhotoAttributeWithFilePath copy(String filePath, String photoId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        return new PhotoAttributeWithFilePath(filePath, photoId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAttributeWithFilePath)) {
            return false;
        }
        PhotoAttributeWithFilePath photoAttributeWithFilePath = (PhotoAttributeWithFilePath) other;
        return Intrinsics.areEqual(this.filePath, photoAttributeWithFilePath.filePath) && Intrinsics.areEqual(this.photoId, photoAttributeWithFilePath.photoId);
    }

    public final String getFilePath$RabbitAndroidQuestionVerification_release() {
        return this.filePath;
    }

    public final String getPhotoId$RabbitAndroidQuestionVerification_release() {
        return this.photoId;
    }

    public int hashCode() {
        return this.photoId.hashCode() + (this.filePath.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PhotoAttributeWithFilePath(filePath=", this.filePath, ", photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
