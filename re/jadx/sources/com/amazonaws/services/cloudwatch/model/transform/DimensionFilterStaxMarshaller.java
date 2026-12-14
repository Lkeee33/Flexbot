package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.DimensionFilter;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class DimensionFilterStaxMarshaller {
    private static DimensionFilterStaxMarshaller instance;

    public static DimensionFilterStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new DimensionFilterStaxMarshaller();
        }
        return instance;
    }

    public void marshall(DimensionFilter dimensionFilter, Request<?> request, String str) {
        if (dimensionFilter.getName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, StandardDeliveryMetrics.NAME), StringUtils.fromString(dimensionFilter.getName()));
        }
        if (dimensionFilter.getValue() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Value"), StringUtils.fromString(dimensionFilter.getValue()));
        }
    }
}
