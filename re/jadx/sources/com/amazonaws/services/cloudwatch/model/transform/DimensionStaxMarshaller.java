package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.Dimension;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class DimensionStaxMarshaller {
    private static DimensionStaxMarshaller instance;

    public static DimensionStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new DimensionStaxMarshaller();
        }
        return instance;
    }

    public void marshall(Dimension dimension, Request<?> request, String str) {
        if (dimension.getName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, StandardDeliveryMetrics.NAME), StringUtils.fromString(dimension.getName()));
        }
        if (dimension.getValue() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Value"), StringUtils.fromString(dimension.getValue()));
        }
    }
}
