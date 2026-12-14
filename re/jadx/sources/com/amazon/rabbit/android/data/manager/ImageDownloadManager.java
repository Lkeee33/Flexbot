package com.amazon.rabbit.android.data.manager;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.amazon.lastmile.itinerary.models.ImageDetail;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageDownloadManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u001cJ\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000b\u001a\u00020\fH&J?\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010\u0015J)\u0010\r\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0018J$\u0010\t\u001a\u00020\u00032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005H\u0016¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/ImageDownloadManager;", "", "syncImages", "", "imageURLs", "", "", "convertToDeviceComplatibleURL", "", "areImagesAvailable", "", "imageStatusAvailableListener", "Lcom/amazon/rabbit/android/data/manager/ImageStatusAvailableListener;", "loadImage", ExtendedNewsfeedRow.IMAGE_URL, "imageView", "Landroid/widget/ImageView;", ReactTextInputShadowNode.PROP_PLACEHOLDER, "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/data/manager/ImageDownloadManager$ImageLoadCallback;", "(Ljava/lang/String;Landroid/widget/ImageView;ZLjava/lang/Integer;Lcom/amazon/rabbit/android/data/manager/ImageDownloadManager$ImageLoadCallback;)V", "imageDetail", "Lcom/amazon/lastmile/itinerary/models/ImageDetail;", "(Lcom/amazon/lastmile/itinerary/models/ImageDetail;Landroid/widget/ImageView;Ljava/lang/Integer;)V", "imageDetailMap", "", "imageDataset", "ImageLoadCallback", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ImageDownloadManager {

    /* JADX INFO: compiled from: ImageDownloadManager.kt */
    @kotlin.Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void areImagesAvailable(ImageDownloadManager imageDownloadManager, Map<String, ImageDetail> imageDetailMap, ImageStatusAvailableListener imageStatusAvailableListener) {
            Intrinsics.checkNotNullParameter(imageDetailMap, "imageDetailMap");
            Intrinsics.checkNotNullParameter(imageStatusAvailableListener, "imageStatusAvailableListener");
            ImageDownloadManager.super.areImagesAvailable(imageDetailMap, imageStatusAvailableListener);
        }

        @Deprecated
        public static void loadImage(ImageDownloadManager imageDownloadManager, ImageDetail imageDetail, ImageView imageView, @DrawableRes Integer num) {
            Intrinsics.checkNotNullParameter(imageDetail, "imageDetail");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageDownloadManager.super.loadImage(imageDetail, imageView, num);
        }

        @Deprecated
        public static void syncImages(ImageDownloadManager imageDownloadManager, Set<ImageDetail> imageDataset) {
            Intrinsics.checkNotNullParameter(imageDataset, "imageDataset");
            ImageDownloadManager.super.syncImages(imageDataset);
        }
    }

    /* JADX INFO: compiled from: ImageDownloadManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/ImageDownloadManager$ImageLoadCallback;", "", "onSuccess", "", "onFailure", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ImageLoadCallback {
        void onFailure();

        void onSuccess();
    }

    static /* synthetic */ void loadImage$default(ImageDownloadManager imageDownloadManager, ImageDetail imageDetail, ImageView imageView, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        imageDownloadManager.loadImage(imageDetail, imageView, num);
    }

    static /* synthetic */ void loadImage$default(ImageDownloadManager imageDownloadManager, String str, ImageView imageView, boolean z2, Integer num, ImageLoadCallback imageLoadCallback, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        imageDownloadManager.loadImage(str, imageView, z2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : imageLoadCallback);
    }

    void areImagesAvailable(List<String> imageURLs, ImageStatusAvailableListener imageStatusAvailableListener);

    default void areImagesAvailable(Map<String, ImageDetail> imageDetailMap, ImageStatusAvailableListener imageStatusAvailableListener) {
        Intrinsics.checkNotNullParameter(imageDetailMap, "imageDetailMap");
        Intrinsics.checkNotNullParameter(imageStatusAvailableListener, "imageStatusAvailableListener");
    }

    default void loadImage(ImageDetail imageDetail, ImageView imageView, @DrawableRes Integer placeholder) {
        Intrinsics.checkNotNullParameter(imageDetail, "imageDetail");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
    }

    void loadImage(String imageURL, ImageView imageView, boolean convertToDeviceComplatibleURL, @DrawableRes Integer placeholder, ImageLoadCallback callback);

    default void syncImages(Set<ImageDetail> imageDataset) {
        Intrinsics.checkNotNullParameter(imageDataset, "imageDataset");
    }

    void syncImages(Set<String> imageURLs, boolean convertToDeviceComplatibleURL);
}
