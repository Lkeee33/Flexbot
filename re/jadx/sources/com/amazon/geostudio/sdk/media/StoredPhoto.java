package com.amazon.geostudio.sdk.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/geostudio/sdk/media/StoredPhoto;", "", "bytes", "", "metadata", "Lcom/amazon/geostudio/sdk/media/StoredPhotoMetadata;", "<init>", "([BLcom/amazon/geostudio/sdk/media/StoredPhotoMetadata;)V", "getBytes", "()[B", "getMetadata", "()Lcom/amazon/geostudio/sdk/media/StoredPhotoMetadata;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StoredPhoto {
    private final byte[] bytes;
    private final StoredPhotoMetadata metadata;

    public StoredPhoto(byte[] bytes, StoredPhotoMetadata metadata) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.bytes = bytes;
        this.metadata = metadata;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final StoredPhotoMetadata getMetadata() {
        return this.metadata;
    }
}
