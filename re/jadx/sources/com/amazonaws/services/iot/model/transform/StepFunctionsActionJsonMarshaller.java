package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazonaws.services.iot.model.StepFunctionsAction;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class StepFunctionsActionJsonMarshaller {
    private static StepFunctionsActionJsonMarshaller instance;

    public static StepFunctionsActionJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new StepFunctionsActionJsonMarshaller();
        }
        return instance;
    }

    public void marshall(StepFunctionsAction stepFunctionsAction, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (stepFunctionsAction.getExecutionNamePrefix() != null) {
            String executionNamePrefix = stepFunctionsAction.getExecutionNamePrefix();
            awsJsonWriter.name("executionNamePrefix");
            awsJsonWriter.value(executionNamePrefix);
        }
        if (stepFunctionsAction.getStateMachineName() != null) {
            String stateMachineName = stepFunctionsAction.getStateMachineName();
            awsJsonWriter.name(DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME);
            awsJsonWriter.value(stateMachineName);
        }
        if (stepFunctionsAction.getRoleArn() != null) {
            String roleArn = stepFunctionsAction.getRoleArn();
            awsJsonWriter.name("roleArn");
            awsJsonWriter.value(roleArn);
        }
        awsJsonWriter.endObject();
    }
}
