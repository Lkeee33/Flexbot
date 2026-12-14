package com.amazon.rabbit.android.data.securePhoto;

import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.data.securePhoto.model.SecurePhoto;
import com.amazon.securephotocommon.model.ImageType;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecurePhotoUploadServiceGateway.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/securePhoto/SecurePhotoUploadServiceGateway;", "", "uploadPhoto", "", "securePhoto", "Lcom/amazon/rabbit/android/data/securePhoto/model/SecurePhoto;", "imageType", "Lcom/amazon/securephotocommon/model/ImageType;", "event", "Lcom/amazon/client/metrics/thirdparty/MetricEvent;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecurePhotoUploadServiceGateway {
    void uploadPhoto(SecurePhoto securePhoto, ImageType imageType, MetricEvent event);
}
