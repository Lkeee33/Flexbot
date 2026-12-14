package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazonaws.services.iot.model.IotEventsAction;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class IotEventsActionJsonMarshaller {
    private static IotEventsActionJsonMarshaller instance;

    public static IotEventsActionJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new IotEventsActionJsonMarshaller();
        }
        return instance;
    }

    public void marshall(IotEventsAction iotEventsAction, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (iotEventsAction.getInputName() != null) {
            String inputName = iotEventsAction.getInputName();
            awsJsonWriter.name("inputName");
            awsJsonWriter.value(inputName);
        }
        if (iotEventsAction.getMessageId() != null) {
            String messageId = iotEventsAction.getMessageId();
            awsJsonWriter.name(MessageBusConstant.MESSAGE_ID);
            awsJsonWriter.value(messageId);
        }
        if (iotEventsAction.getBatchMode() != null) {
            Boolean batchMode = iotEventsAction.getBatchMode();
            awsJsonWriter.name("batchMode");
            awsJsonWriter.value(batchMode.booleanValue());
        }
        if (iotEventsAction.getRoleArn() != null) {
            String roleArn = iotEventsAction.getRoleArn();
            awsJsonWriter.name("roleArn");
            awsJsonWriter.value(roleArn);
        }
        awsJsonWriter.endObject();
    }
}
