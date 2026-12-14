package com.amazon.rabbit.android.polaroid.attributes;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoAttributeImageProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/attributes/PhotoAttributeImageProvider;", "", "fetchImageDataForPhoto", "Lcom/amazon/rabbit/android/polaroid/attributes/ImageResponse;", Constants.URL_ENCODING, "", "metricEvent", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoAttributeImageProvider {
    ImageResponse fetchImageDataForPhoto(String url, RabbitMetric metricEvent);
}
