package com.amazonaws.services.cloudwatch.model.transform;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.Dimension;
import com.amazonaws.services.cloudwatch.model.MetricAlarm;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class MetricAlarmStaxMarshaller {
    private static MetricAlarmStaxMarshaller instance;

    public static MetricAlarmStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new MetricAlarmStaxMarshaller();
        }
        return instance;
    }

    public void marshall(MetricAlarm metricAlarm, Request<?> request, String str) {
        if (metricAlarm.getAlarmName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmName"), StringUtils.fromString(metricAlarm.getAlarmName()));
        }
        if (metricAlarm.getAlarmArn() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmArn"), StringUtils.fromString(metricAlarm.getAlarmArn()));
        }
        if (metricAlarm.getAlarmDescription() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmDescription"), StringUtils.fromString(metricAlarm.getAlarmDescription()));
        }
        if (metricAlarm.getAlarmConfigurationUpdatedTimestamp() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmConfigurationUpdatedTimestamp"), StringUtils.fromDate(metricAlarm.getAlarmConfigurationUpdatedTimestamp()));
        }
        if (metricAlarm.getActionsEnabled() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "ActionsEnabled"), StringUtils.fromBoolean(metricAlarm.getActionsEnabled()));
        }
        int i2 = 1;
        if (metricAlarm.getOKActions() != null) {
            String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "OKActions");
            int i3 = 1;
            for (String str2 : metricAlarm.getOKActions()) {
                String strM2 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i3, strM, ".member.");
                if (str2 != null) {
                    request.addParameter(strM2, StringUtils.fromString(str2));
                }
                i3++;
            }
        }
        if (metricAlarm.getAlarmActions() != null) {
            String strM3 = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmActions");
            int i4 = 1;
            for (String str3 : metricAlarm.getAlarmActions()) {
                String strM4 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i4, strM3, ".member.");
                if (str3 != null) {
                    request.addParameter(strM4, StringUtils.fromString(str3));
                }
                i4++;
            }
        }
        if (metricAlarm.getInsufficientDataActions() != null) {
            String strM5 = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "InsufficientDataActions");
            int i5 = 1;
            for (String str4 : metricAlarm.getInsufficientDataActions()) {
                String strM6 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i5, strM5, ".member.");
                if (str4 != null) {
                    request.addParameter(strM6, StringUtils.fromString(str4));
                }
                i5++;
            }
        }
        if (metricAlarm.getStateValue() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "StateValue"), StringUtils.fromString(metricAlarm.getStateValue()));
        }
        if (metricAlarm.getStateReason() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "StateReason"), StringUtils.fromString(metricAlarm.getStateReason()));
        }
        if (metricAlarm.getStateReasonData() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "StateReasonData"), StringUtils.fromString(metricAlarm.getStateReasonData()));
        }
        if (metricAlarm.getStateUpdatedTimestamp() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "StateUpdatedTimestamp"), StringUtils.fromDate(metricAlarm.getStateUpdatedTimestamp()));
        }
        if (metricAlarm.getMetricName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "MetricName"), StringUtils.fromString(metricAlarm.getMetricName()));
        }
        if (metricAlarm.getNamespace() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Namespace"), StringUtils.fromString(metricAlarm.getNamespace()));
        }
        if (metricAlarm.getStatistic() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Statistic"), StringUtils.fromString(metricAlarm.getStatistic()));
        }
        if (metricAlarm.getDimensions() != null) {
            String strM7 = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Dimensions");
            for (Dimension dimension : metricAlarm.getDimensions()) {
                String strM8 = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, strM7, ".member.");
                if (dimension != null) {
                    DimensionStaxMarshaller.getInstance().marshall(dimension, request, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM8, InstructionFileId.DOT));
                }
                i2++;
            }
        }
        if (metricAlarm.getPeriod() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Period"), StringUtils.fromInteger(metricAlarm.getPeriod()));
        }
        if (metricAlarm.getUnit() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Unit"), StringUtils.fromString(metricAlarm.getUnit()));
        }
        if (metricAlarm.getEvaluationPeriods() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "EvaluationPeriods"), StringUtils.fromInteger(metricAlarm.getEvaluationPeriods()));
        }
        if (metricAlarm.getThreshold() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Threshold"), StringUtils.fromDouble(metricAlarm.getThreshold()));
        }
        if (metricAlarm.getComparisonOperator() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "ComparisonOperator"), StringUtils.fromString(metricAlarm.getComparisonOperator()));
        }
    }
}
