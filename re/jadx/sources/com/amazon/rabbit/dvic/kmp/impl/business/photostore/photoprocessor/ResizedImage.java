package com.amazon.rabbit.dvic.kmp.impl.business.photostore.photoprocessor;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoProcessor.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ResizedImage;", "", "image", "", "thumbnail", "<init>", "([B[B)V", "getImage", "()[B", "getThumbnail", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResizedImage {
    public static final int $stable = 8;
    private final byte[] image;
    private final byte[] thumbnail;

    public ResizedImage(byte[] image, byte[] thumbnail) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.image = image;
        this.thumbnail = thumbnail;
    }

    public final byte[] getImage() {
        return this.image;
    }

    public final byte[] getThumbnail() {
        return this.thumbnail;
    }
}
