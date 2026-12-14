package com.amazon.rabbit.android.business.photos.upload;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavePodForUploadContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/business/photos/upload/SavePodForUploadContract;", "", "photoId", "", "photoMetadataId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPhotoId$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getPhotoMetadataId$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SavePodForUploadContract {
    public static final int $stable = 0;
    private final String photoId;
    private final String photoMetadataId;

    public SavePodForUploadContract(String photoId, String photoMetadataId) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        this.photoId = photoId;
        this.photoMetadataId = photoMetadataId;
    }

    public static /* synthetic */ SavePodForUploadContract copy$default(SavePodForUploadContract savePodForUploadContract, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = savePodForUploadContract.photoId;
        }
        if ((i2 & 2) != 0) {
            str2 = savePodForUploadContract.photoMetadataId;
        }
        return savePodForUploadContract.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    public final SavePodForUploadContract copy(String photoId, String photoMetadataId) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        return new SavePodForUploadContract(photoId, photoMetadataId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavePodForUploadContract)) {
            return false;
        }
        SavePodForUploadContract savePodForUploadContract = (SavePodForUploadContract) other;
        return Intrinsics.areEqual(this.photoId, savePodForUploadContract.photoId) && Intrinsics.areEqual(this.photoMetadataId, savePodForUploadContract.photoMetadataId);
    }

    public final String getPhotoId$app_StandaloneDefaultPermProdRelease() {
        return this.photoId;
    }

    public final String getPhotoMetadataId$app_StandaloneDefaultPermProdRelease() {
        return this.photoMetadataId;
    }

    public int hashCode() {
        return this.photoMetadataId.hashCode() + (this.photoId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("SavePodForUploadContract(photoId=", this.photoId, ", photoMetadataId=", this.photoMetadataId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
