package com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphoto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.util.cache.AssetCacheType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchImageBase64DataTask.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/uploadphoto/fetchphoto/FetchImageBase64DataContract;", "", "photoId", "", "cacheType", "Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/util/cache/AssetCacheType;)V", "getPhotoId", "()Ljava/lang/String;", "getCacheType", "()Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchImageBase64DataContract {
    private final AssetCacheType cacheType;
    private final String photoId;

    public FetchImageBase64DataContract(String photoId, AssetCacheType assetCacheType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        this.photoId = photoId;
        this.cacheType = assetCacheType;
    }

    public static /* synthetic */ FetchImageBase64DataContract copy$default(FetchImageBase64DataContract fetchImageBase64DataContract, String str, AssetCacheType assetCacheType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchImageBase64DataContract.photoId;
        }
        if ((i2 & 2) != 0) {
            assetCacheType = fetchImageBase64DataContract.cacheType;
        }
        return fetchImageBase64DataContract.copy(str, assetCacheType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AssetCacheType getCacheType() {
        return this.cacheType;
    }

    public final FetchImageBase64DataContract copy(String photoId, AssetCacheType cacheType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        return new FetchImageBase64DataContract(photoId, cacheType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchImageBase64DataContract)) {
            return false;
        }
        FetchImageBase64DataContract fetchImageBase64DataContract = (FetchImageBase64DataContract) other;
        return Intrinsics.areEqual(this.photoId, fetchImageBase64DataContract.photoId) && this.cacheType == fetchImageBase64DataContract.cacheType;
    }

    public final AssetCacheType getCacheType() {
        return this.cacheType;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public int hashCode() {
        int iHashCode = this.photoId.hashCode() * 31;
        AssetCacheType assetCacheType = this.cacheType;
        return iHashCode + (assetCacheType == null ? 0 : assetCacheType.hashCode());
    }

    public String toString() {
        return "FetchImageBase64DataContract(photoId=" + this.photoId + ", cacheType=" + this.cacheType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
