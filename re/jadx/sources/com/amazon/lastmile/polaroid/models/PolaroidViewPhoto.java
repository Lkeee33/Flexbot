package com.amazon.lastmile.polaroid.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolaroidViewPhoto.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidViewPhoto;", "", "photo", "Lcom/amazon/lastmile/polaroid/models/PolaroidPhoto;", "image", "Lcom/amazon/lastmile/polaroid/models/Image;", "<init>", "(Lcom/amazon/lastmile/polaroid/models/PolaroidPhoto;Lcom/amazon/lastmile/polaroid/models/Image;)V", "getPhoto", "()Lcom/amazon/lastmile/polaroid/models/PolaroidPhoto;", "getImage", "()Lcom/amazon/lastmile/polaroid/models/Image;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PolaroidViewPhoto {
    public static final int $stable = 8;
    private final Image image;
    private final PolaroidPhoto photo;

    public PolaroidViewPhoto(PolaroidPhoto photo, Image image) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(image, "image");
        this.photo = photo;
        this.image = image;
    }

    public static /* synthetic */ PolaroidViewPhoto copy$default(PolaroidViewPhoto polaroidViewPhoto, PolaroidPhoto polaroidPhoto, Image image, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            polaroidPhoto = polaroidViewPhoto.photo;
        }
        if ((i2 & 2) != 0) {
            image = polaroidViewPhoto.image;
        }
        return polaroidViewPhoto.copy(polaroidPhoto, image);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PolaroidPhoto getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    public final PolaroidViewPhoto copy(PolaroidPhoto photo, Image image) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(image, "image");
        return new PolaroidViewPhoto(photo, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolaroidViewPhoto)) {
            return false;
        }
        PolaroidViewPhoto polaroidViewPhoto = (PolaroidViewPhoto) other;
        return Intrinsics.areEqual(this.photo, polaroidViewPhoto.photo) && Intrinsics.areEqual(this.image, polaroidViewPhoto.image);
    }

    public final Image getImage() {
        return this.image;
    }

    public final PolaroidPhoto getPhoto() {
        return this.photo;
    }

    public int hashCode() {
        return this.image.hashCode() + (this.photo.hashCode() * 31);
    }

    public String toString() {
        return "PolaroidViewPhoto(photo=" + this.photo + ", image=" + this.image + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
