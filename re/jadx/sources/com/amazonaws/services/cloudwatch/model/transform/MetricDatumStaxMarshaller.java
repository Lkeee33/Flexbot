package com.amazonaws.services.cloudwatch.model.transform;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.Dimension;
import com.amazonaws.services.cloudwatch.model.MetricDatum;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class MetricDatumStaxMarshaller {
    private static MetricDatumStaxMarshaller instance;

    public static MetricDatumStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new MetricDatumStaxMarshaller();
        }
        return instance;
    }

    public void marshall(MetricDatum metricDatum, Request<?> request, String str) {
        if (metricDatum.getMetricName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "MetricName"), StringUtils.fromString(metricDatum.getMetricName()));
        }
        if (metricDatum.getDimensions() != null) {
            String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Dimensions");
            int i2 = 1;
            for (Dimension dimension : metricDatum.getDimensions()) {
                String strM2 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, strM, ".member.");
                if (dimension != null) {
                    DimensionStaxMarshaller.getInstance().marshall(dimension, request, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM2, InstructionFileId.DOT));
                }
                i2++;
            }
        }
        if (metricDatum.getTimestamp() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Timestamp"), StringUtils.fromDate(metricDatum.getTimestamp()));
        }
        if (metricDatum.getValue() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Value"), StringUtils.fromDouble(metricDatum.getValue()));
        }
        if (metricDatum.getStatisticValues() != null) {
            String strM3 = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "StatisticValues");
            StatisticSetStaxMarshaller.getInstance().marshall(metricDatum.getStatisticValues(), request, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM3, InstructionFileId.DOT));
        }
        if (metricDatum.getUnit() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Unit"), StringUtils.fromString(metricDatum.getUnit()));
        }
    }
}
