package com.amazonaws.services.cloudwatch.model.transform;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.Dimension;
import com.amazonaws.services.cloudwatch.model.Metric;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class MetricStaxMarshaller {
    private static MetricStaxMarshaller instance;

    public static MetricStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new MetricStaxMarshaller();
        }
        return instance;
    }

    public void marshall(Metric metric, Request<?> request, String str) {
        if (metric.getNamespace() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Namespace"), StringUtils.fromString(metric.getNamespace()));
        }
        if (metric.getMetricName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "MetricName"), StringUtils.fromString(metric.getMetricName()));
        }
        if (metric.getDimensions() != null) {
            String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Dimensions");
            int i2 = 1;
            for (Dimension dimension : metric.getDimensions()) {
                String strM2 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, strM, ".member.");
                if (dimension != null) {
                    DimensionStaxMarshaller.getInstance().marshall(dimension, request, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM2, InstructionFileId.DOT));
                }
                i2++;
            }
        }
    }
}
