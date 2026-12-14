package com.amazon.rabbit.android.dvic.business.photostore;

import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoNetworking.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoNetworking;", "", "uploadPhoto", "", "data", "", Constants.URL_ENCODING, "", "requestPresignedUrls", "Lcom/amazon/rabbit/android/dvic/business/photostore/GetPhotoUploadURLsResponse;", "vin", DVICStateMachineParams.IDEMPOTENCE_ID, "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoNetworking {
    GetPhotoUploadURLsResponse requestPresignedUrls(String vin, String idempotenceId);

    void uploadPhoto(byte[] data, String url);
}
