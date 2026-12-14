package com.amazon.geostudio.sdk.media;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/geostudio/sdk/media/StoredPhotoMetadata;", "", "photoId", "", "mimeType", "tags", "", "capturedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPhotoId", "()Ljava/lang/String;", "getMimeType", "getTags", "()Ljava/util/List;", "getCapturedAt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoredPhotoMetadata {
    private final String capturedAt;
    private final String mimeType;
    private final String photoId;
    private final List<String> tags;

    public StoredPhotoMetadata(String photoId, String mimeType, List<String> tags, String str) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.photoId = photoId;
        this.mimeType = mimeType;
        this.tags = tags;
        this.capturedAt = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoredPhotoMetadata copy$default(StoredPhotoMetadata storedPhotoMetadata, String str, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = storedPhotoMetadata.photoId;
        }
        if ((i2 & 2) != 0) {
            str2 = storedPhotoMetadata.mimeType;
        }
        if ((i2 & 4) != 0) {
            list = storedPhotoMetadata.tags;
        }
        if ((i2 & 8) != 0) {
            str3 = storedPhotoMetadata.capturedAt;
        }
        return storedPhotoMetadata.copy(str, str2, list, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final List<String> component3() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCapturedAt() {
        return this.capturedAt;
    }

    public final StoredPhotoMetadata copy(String photoId, String mimeType, List<String> tags, String capturedAt) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new StoredPhotoMetadata(photoId, mimeType, tags, capturedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredPhotoMetadata)) {
            return false;
        }
        StoredPhotoMetadata storedPhotoMetadata = (StoredPhotoMetadata) other;
        return Intrinsics.areEqual(this.photoId, storedPhotoMetadata.photoId) && Intrinsics.areEqual(this.mimeType, storedPhotoMetadata.mimeType) && Intrinsics.areEqual(this.tags, storedPhotoMetadata.tags) && Intrinsics.areEqual(this.capturedAt, storedPhotoMetadata.capturedAt);
    }

    public final String getCapturedAt() {
        return this.capturedAt;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.photoId.hashCode() * 31, 31, this.mimeType), 31, this.tags);
        String str = this.capturedAt;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.photoId;
        String str2 = this.mimeType;
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", capturedAt=", this.capturedAt, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("StoredPhotoMetadata(photoId=", str, ", mimeType=", str2, ", tags="), this.tags);
    }
}
