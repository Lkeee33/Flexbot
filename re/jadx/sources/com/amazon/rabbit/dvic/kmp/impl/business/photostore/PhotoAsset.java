package com.amazon.rabbit.dvic.kmp.impl.business.photostore;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoAssetRepository.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAsset;", "", "id", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAssetId;", "metadata", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-ByBvVtg", "()Ljava/lang/String;", "Ljava/lang/String;", "getMetadata", "component1", "component1-ByBvVtg", "component2", "copy", "copy-6GGyTvA", "(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAsset;", "equals", "", "other", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoAsset {
    public static final int $stable = 0;
    private final String id;
    private final String metadata;

    private PhotoAsset(String id, String metadata) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.id = id;
        this.metadata = metadata;
    }

    public /* synthetic */ PhotoAsset(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: renamed from: copy-6GGyTvA$default, reason: not valid java name */
    public static /* synthetic */ PhotoAsset m18902copy6GGyTvA$default(PhotoAsset photoAsset, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoAsset.id;
        }
        if ((i2 & 2) != 0) {
            str2 = photoAsset.metadata;
        }
        return photoAsset.m18904copy6GGyTvA(str, str2);
    }

    /* JADX INFO: renamed from: component1-ByBvVtg, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: copy-6GGyTvA, reason: not valid java name */
    public final PhotoAsset m18904copy6GGyTvA(String id, String metadata) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new PhotoAsset(id, metadata, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAsset)) {
            return false;
        }
        PhotoAsset photoAsset = (PhotoAsset) other;
        return PhotoAssetId.m18909equalsimpl0(this.id, photoAsset.id) && Intrinsics.areEqual(this.metadata, photoAsset.metadata);
    }

    /* JADX INFO: renamed from: getId-ByBvVtg, reason: not valid java name */
    public final String m18905getIdByBvVtg() {
        return this.id;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return this.metadata.hashCode() + (PhotoAssetId.m18910hashCodeimpl(this.id) * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PhotoAsset(id=", PhotoAssetId.m18911toStringimpl(this.id), ", metadata=", this.metadata, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
