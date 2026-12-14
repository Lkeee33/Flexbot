package com.amazon.rabbit.android.gallery.album.bric;

import com.amazon.rabbit.android.gallery.main.bric.PhotoModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryAlbumInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/gallery/album/bric/ImageGalleryPhotoClicked;", "", "<init>", "()V", "ImageGalleryPhotoClicked", "Lcom/amazon/rabbit/android/gallery/album/bric/ImageGalleryPhotoClicked$ImageGalleryPhotoClicked;", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ImageGalleryPhotoClicked {

    /* JADX INFO: renamed from: com.amazon.rabbit.android.gallery.album.bric.ImageGalleryPhotoClicked$ImageGalleryPhotoClicked, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageGalleryAlbumInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/gallery/album/bric/ImageGalleryPhotoClicked$ImageGalleryPhotoClicked;", "Lcom/amazon/rabbit/android/gallery/album/bric/ImageGalleryPhotoClicked;", "photoModel", "Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "<init>", "(Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;)V", "getPhotoModel", "()Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class C0361ImageGalleryPhotoClicked extends ImageGalleryPhotoClicked {
        private final PhotoModel photoModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0361ImageGalleryPhotoClicked(PhotoModel photoModel) {
            super(null);
            Intrinsics.checkNotNullParameter(photoModel, "photoModel");
            this.photoModel = photoModel;
        }

        public static /* synthetic */ C0361ImageGalleryPhotoClicked copy$default(C0361ImageGalleryPhotoClicked c0361ImageGalleryPhotoClicked, PhotoModel photoModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                photoModel = c0361ImageGalleryPhotoClicked.photoModel;
            }
            return c0361ImageGalleryPhotoClicked.copy(photoModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoModel getPhotoModel() {
            return this.photoModel;
        }

        public final C0361ImageGalleryPhotoClicked copy(PhotoModel photoModel) {
            Intrinsics.checkNotNullParameter(photoModel, "photoModel");
            return new C0361ImageGalleryPhotoClicked(photoModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof C0361ImageGalleryPhotoClicked) && Intrinsics.areEqual(this.photoModel, ((C0361ImageGalleryPhotoClicked) other).photoModel);
        }

        public final PhotoModel getPhotoModel() {
            return this.photoModel;
        }

        public int hashCode() {
            return this.photoModel.hashCode();
        }

        public String toString() {
            return "ImageGalleryPhotoClicked(photoModel=" + this.photoModel + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ImageGalleryPhotoClicked() {
    }

    public /* synthetic */ ImageGalleryPhotoClicked(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
