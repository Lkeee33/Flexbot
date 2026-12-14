package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.StatisticSet;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class StatisticSetStaxMarshaller {
    private static StatisticSetStaxMarshaller instance;

    public static StatisticSetStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new StatisticSetStaxMarshaller();
        }
        return instance;
    }

    public void marshall(StatisticSet statisticSet, Request<?> request, String str) {
        if (statisticSet.getSampleCount() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "SampleCount"), StringUtils.fromDouble(statisticSet.getSampleCount()));
        }
        if (statisticSet.getSum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Sum"), StringUtils.fromDouble(statisticSet.getSum()));
        }
        if (statisticSet.getMinimum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Minimum"), StringUtils.fromDouble(statisticSet.getMinimum()));
        }
        if (statisticSet.getMaximum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Maximum"), StringUtils.fromDouble(statisticSet.getMaximum()));
        }
    }
}
