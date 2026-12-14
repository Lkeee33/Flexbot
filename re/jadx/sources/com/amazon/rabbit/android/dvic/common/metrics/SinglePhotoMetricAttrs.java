package com.amazon.rabbit.android.dvic.common.metrics;

import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricAttrs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/metrics/SinglePhotoMetricAttrs;", "Lcom/amazon/rabbit/android/dvic/common/metrics/MetricAttrs;", "photoUuid", "Ljava/util/UUID;", "getPhotoUuid", "()Ljava/util/UUID;", "photoType", "Lcom/amazon/rabbit/android/dvic/common/metrics/MetricPhotoType;", "getPhotoType", "()Lcom/amazon/rabbit/android/dvic/common/metrics/MetricPhotoType;", "Lcom/amazon/rabbit/android/dvic/common/metrics/ProcessPhotoMetricAttrs;", "Lcom/amazon/rabbit/android/dvic/common/metrics/TakePhotoMetricAttrs;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SinglePhotoMetricAttrs extends MetricAttrs {
    MetricPhotoType getPhotoType();

    UUID getPhotoUuid();
}
