package com.amazon.rabbit.android.business.transporter;

import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterPhotoUploadCallback.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/transporter/TransporterPhotoUploadCallback;", "", "onPhotoUploadStarted", "", "onPhotoUploadFailed", "result", "Lcom/amazon/rabbit/android/business/transporter/TransporterPhotoManager$PhotoUploadResult;", "onPhotoUploadSucceeded", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransporterPhotoUploadCallback {
    void onPhotoUploadFailed(TransporterPhotoManager.PhotoUploadResult result);

    void onPhotoUploadStarted();

    void onPhotoUploadSucceeded();
}
