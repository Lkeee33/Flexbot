package com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphotometadata;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.util.cache.AssetCacheType;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchImageMetadataContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/uploadphoto/fetchphotometadata/FetchImageMetadataContract;", "", "photoId", "", "photoMetadataId", "cacheType", "Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/util/cache/AssetCacheType;)V", "getPhotoId", "()Ljava/lang/String;", "getPhotoMetadataId", "getCacheType", "()Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchImageMetadataContract {
    private final AssetCacheType cacheType;
    private final String photoId;
    private final String photoMetadataId;

    public FetchImageMetadataContract(String photoId, String photoMetadataId, AssetCacheType assetCacheType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        this.photoId = photoId;
        this.photoMetadataId = photoMetadataId;
        this.cacheType = assetCacheType;
    }

    public static /* synthetic */ FetchImageMetadataContract copy$default(FetchImageMetadataContract fetchImageMetadataContract, String str, String str2, AssetCacheType assetCacheType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchImageMetadataContract.photoId;
        }
        if ((i2 & 2) != 0) {
            str2 = fetchImageMetadataContract.photoMetadataId;
        }
        if ((i2 & 4) != 0) {
            assetCacheType = fetchImageMetadataContract.cacheType;
        }
        return fetchImageMetadataContract.copy(str, str2, assetCacheType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AssetCacheType getCacheType() {
        return this.cacheType;
    }

    public final FetchImageMetadataContract copy(String photoId, String photoMetadataId, AssetCacheType cacheType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        return new FetchImageMetadataContract(photoId, photoMetadataId, cacheType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchImageMetadataContract)) {
            return false;
        }
        FetchImageMetadataContract fetchImageMetadataContract = (FetchImageMetadataContract) other;
        return Intrinsics.areEqual(this.photoId, fetchImageMetadataContract.photoId) && Intrinsics.areEqual(this.photoMetadataId, fetchImageMetadataContract.photoMetadataId) && this.cacheType == fetchImageMetadataContract.cacheType;
    }

    public final AssetCacheType getCacheType() {
        return this.cacheType;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.photoId.hashCode() * 31, 31, this.photoMetadataId);
        AssetCacheType assetCacheType = this.cacheType;
        return iM + (assetCacheType == null ? 0 : assetCacheType.hashCode());
    }

    public String toString() {
        String str = this.photoId;
        String str2 = this.photoMetadataId;
        AssetCacheType assetCacheType = this.cacheType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FetchImageMetadataContract(photoId=", str, ", photoMetadataId=", str2, ", cacheType=");
        sbM.append(assetCacheType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
