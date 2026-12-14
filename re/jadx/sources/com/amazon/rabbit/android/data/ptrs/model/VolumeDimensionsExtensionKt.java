package com.amazon.rabbit.android.data.ptrs.model;

import com.amazon.rabbit.android.data.commonModels.VolumeDimensions;
import com.amazon.rabbit.android.util.LengthMeasurementUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolumeDimensionsExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getVolumeDimensionsInMeters", "Lcom/amazon/rabbit/android/data/commonModels/VolumeDimensions;", "Lcom/amazon/rabbit/android/data/ptrs/model/TRObjectDimensions;", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VolumeDimensionsExtensionKt {
    public static final VolumeDimensions getVolumeDimensionsInMeters(TRObjectDimensions tRObjectDimensions) {
        Intrinsics.checkNotNullParameter(tRObjectDimensions, "<this>");
        return new VolumeDimensions(LengthMeasurementUtils.getLengthInMeters(tRObjectDimensions.length), LengthMeasurementUtils.getLengthInMeters(tRObjectDimensions.width), LengthMeasurementUtils.getLengthInMeters(tRObjectDimensions.height));
    }
}
