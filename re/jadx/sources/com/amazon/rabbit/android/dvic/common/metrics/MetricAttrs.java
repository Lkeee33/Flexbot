package com.amazon.rabbit.android.dvic.common.metrics;

import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricAttrs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/metrics/MetricAttrs;", "", DVICStateMachineParams.IDEMPOTENCE_ID, "", "getIdempotenceId", "()Ljava/lang/String;", "vin", "getVin", "inspectionType", "getInspectionType", "Lcom/amazon/rabbit/android/dvic/common/metrics/CommonMetricAttrs;", "Lcom/amazon/rabbit/android/dvic/common/metrics/SinglePhotoMetricAttrs;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricAttrs {
    String getIdempotenceId();

    String getInspectionType();

    String getVin();
}
