package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.Datapoint;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class DatapointStaxMarshaller {
    private static DatapointStaxMarshaller instance;

    public static DatapointStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new DatapointStaxMarshaller();
        }
        return instance;
    }

    public void marshall(Datapoint datapoint, Request<?> request, String str) {
        if (datapoint.getTimestamp() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Timestamp"), StringUtils.fromDate(datapoint.getTimestamp()));
        }
        if (datapoint.getSampleCount() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "SampleCount"), StringUtils.fromDouble(datapoint.getSampleCount()));
        }
        if (datapoint.getAverage() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Average"), StringUtils.fromDouble(datapoint.getAverage()));
        }
        if (datapoint.getSum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Sum"), StringUtils.fromDouble(datapoint.getSum()));
        }
        if (datapoint.getMinimum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Minimum"), StringUtils.fromDouble(datapoint.getMinimum()));
        }
        if (datapoint.getMaximum() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Maximum"), StringUtils.fromDouble(datapoint.getMaximum()));
        }
        if (datapoint.getUnit() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Unit"), StringUtils.fromString(datapoint.getUnit()));
        }
    }
}
