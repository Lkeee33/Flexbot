package com.amazon.rabbit.android.shared.takephoto;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: TakePhotoListener.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H\u0017¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoListener;", "", "onImageIsReady", "", "bitmap", "Landroid/graphics/Bitmap;", "wasFlashEnabled", "", "exifTags", "", "", "onFailedWorkflow", "reason", "Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoFailureReason;", "onCancelledWorkflow", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TakePhotoListener {

    /* JADX INFO: compiled from: TakePhotoListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Deprecated
        public static void onCancelledWorkflow(TakePhotoListener takePhotoListener) {
            TakePhotoListener.super.onCancelledWorkflow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onImageIsReady$default(TakePhotoListener takePhotoListener, Bitmap bitmap, boolean z2, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onImageIsReady");
        }
        if ((i2 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        takePhotoListener.onImageIsReady(bitmap, z2, map);
    }

    @Deprecated
    default void onCancelledWorkflow() {
    }

    void onFailedWorkflow(TakePhotoFailureReason reason);

    void onImageIsReady(Bitmap bitmap, boolean wasFlashEnabled, Map<String, String> exifTags);
}
