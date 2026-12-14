package com.amazon.rabbit.android.data.manager.photoguidance;

import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryGuidancePhotoManagerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J'\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/photoguidance/DeliveryGuidancePhotoManagerImpl;", "Lcom/amazon/rabbit/android/data/manager/photoguidance/DeliveryGuidancePhotoManager;", "<init>", "()V", "loadHighPriorityPhotos", "", "loadPhotosForSubstop", "stopId", "", "clearPhotosForSubstop", "getStopPhotoUrls", "listener", "Lcom/amazon/rabbit/android/data/manager/photoguidance/DeliveryGuidancePhotoListener;", "loadImage", ExtendedNewsfeedRow.IMAGE_URL, "imageView", "Landroid/widget/ImageView;", ReactTextInputShadowNode.PROP_PLACEHOLDER, "", "(Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryGuidancePhotoManagerImpl implements DeliveryGuidancePhotoManager {
    public static final int $stable = 0;

    @Inject
    public DeliveryGuidancePhotoManagerImpl() {
    }

    @Override // com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManager
    public void clearPhotosForSubstop(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManager
    public void getStopPhotoUrls(String stopId, DeliveryGuidancePhotoListener listener) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManager
    public void loadHighPriorityPhotos() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManager
    public void loadImage(String imageURL, ImageView imageView, Integer placeholder) {
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManager
    public void loadPhotosForSubstop(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
