package com.amazon.rabbit.android.data.manager.photoguidance;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeliveryGuidancePhotoManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J)\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/photoguidance/DeliveryGuidancePhotoManager;", "", "loadHighPriorityPhotos", "", "loadPhotosForSubstop", "stopId", "", "clearPhotosForSubstop", "getStopPhotoUrls", "listener", "Lcom/amazon/rabbit/android/data/manager/photoguidance/DeliveryGuidancePhotoListener;", "loadImage", ExtendedNewsfeedRow.IMAGE_URL, "imageView", "Landroid/widget/ImageView;", ReactTextInputShadowNode.PROP_PLACEHOLDER, "", "(Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeliveryGuidancePhotoManager {

    /* JADX INFO: compiled from: DeliveryGuidancePhotoManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void loadImage$default(DeliveryGuidancePhotoManager deliveryGuidancePhotoManager, String str, ImageView imageView, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        deliveryGuidancePhotoManager.loadImage(str, imageView, num);
    }

    void clearPhotosForSubstop(String stopId);

    void getStopPhotoUrls(String stopId, DeliveryGuidancePhotoListener listener);

    void loadHighPriorityPhotos();

    void loadImage(String imageURL, ImageView imageView, @DrawableRes Integer placeholder);

    void loadPhotosForSubstop(String stopId);
}
