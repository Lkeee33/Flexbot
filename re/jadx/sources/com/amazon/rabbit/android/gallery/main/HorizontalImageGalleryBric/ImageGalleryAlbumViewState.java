package com.amazon.rabbit.android.gallery.main.HorizontalImageGalleryBric;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HorizontalImageGalleryAlbumInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ImageGalleryAlbumViewState;", "", "<init>", "()V", "ImageGalleryPhoto", "Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ImageGalleryAlbumViewState$ImageGalleryPhoto;", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ImageGalleryAlbumViewState {

    /* JADX INFO: compiled from: HorizontalImageGalleryAlbumInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ImageGalleryAlbumViewState$ImageGalleryPhoto;", "Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ImageGalleryAlbumViewState;", "photoModelList", "", "Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel;", "<init>", "(Ljava/util/List;)V", "getPhotoModelList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ImageGalleryPhoto extends ImageGalleryAlbumViewState {
        private final List<ThumbnailPhotoModel> photoModelList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageGalleryPhoto(List<ThumbnailPhotoModel> photoModelList) {
            super(null);
            Intrinsics.checkNotNullParameter(photoModelList, "photoModelList");
            this.photoModelList = photoModelList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ImageGalleryPhoto copy$default(ImageGalleryPhoto imageGalleryPhoto, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = imageGalleryPhoto.photoModelList;
            }
            return imageGalleryPhoto.copy(list);
        }

        public final List<ThumbnailPhotoModel> component1() {
            return this.photoModelList;
        }

        public final ImageGalleryPhoto copy(List<ThumbnailPhotoModel> photoModelList) {
            Intrinsics.checkNotNullParameter(photoModelList, "photoModelList");
            return new ImageGalleryPhoto(photoModelList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageGalleryPhoto) && Intrinsics.areEqual(this.photoModelList, ((ImageGalleryPhoto) other).photoModelList);
        }

        public final List<ThumbnailPhotoModel> getPhotoModelList() {
            return this.photoModelList;
        }

        public int hashCode() {
            return this.photoModelList.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ImageGalleryPhoto(photoModelList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoModelList);
        }
    }

    private ImageGalleryAlbumViewState() {
    }

    public /* synthetic */ ImageGalleryAlbumViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
