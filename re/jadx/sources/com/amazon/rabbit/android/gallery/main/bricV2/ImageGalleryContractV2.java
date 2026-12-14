package com.amazon.rabbit.android.gallery.main.bricV2;

import com.amazon.rabbit.android.data.model.PhotoAttributeType;
import com.amazon.rabbit.android.gallery.main.bric.GalleryModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryContractV2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bricV2/ImageGalleryContractV2;", "", "photoAttributeType", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "galleryModels", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "Lkotlin/collections/ArrayList;", "<init>", "(Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;Ljava/util/ArrayList;)V", "getPhotoAttributeType", "()Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "getGalleryModels", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageGalleryContractV2 {
    private final ArrayList<GalleryModel> galleryModels;
    private final PhotoAttributeType photoAttributeType;

    public ImageGalleryContractV2(PhotoAttributeType photoAttributeType, ArrayList<GalleryModel> galleryModels) {
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryModels, "galleryModels");
        this.photoAttributeType = photoAttributeType;
        this.galleryModels = galleryModels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageGalleryContractV2 copy$default(ImageGalleryContractV2 imageGalleryContractV2, PhotoAttributeType photoAttributeType, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            photoAttributeType = imageGalleryContractV2.photoAttributeType;
        }
        if ((i2 & 2) != 0) {
            arrayList = imageGalleryContractV2.galleryModels;
        }
        return imageGalleryContractV2.copy(photoAttributeType, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    public final ArrayList<GalleryModel> component2() {
        return this.galleryModels;
    }

    public final ImageGalleryContractV2 copy(PhotoAttributeType photoAttributeType, ArrayList<GalleryModel> galleryModels) {
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryModels, "galleryModels");
        return new ImageGalleryContractV2(photoAttributeType, galleryModels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGalleryContractV2)) {
            return false;
        }
        ImageGalleryContractV2 imageGalleryContractV2 = (ImageGalleryContractV2) other;
        return this.photoAttributeType == imageGalleryContractV2.photoAttributeType && Intrinsics.areEqual(this.galleryModels, imageGalleryContractV2.galleryModels);
    }

    public final ArrayList<GalleryModel> getGalleryModels() {
        return this.galleryModels;
    }

    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    public int hashCode() {
        return this.galleryModels.hashCode() + (this.photoAttributeType.hashCode() * 31);
    }

    public String toString() {
        return "ImageGalleryContractV2(photoAttributeType=" + this.photoAttributeType + ", galleryModels=" + this.galleryModels + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
