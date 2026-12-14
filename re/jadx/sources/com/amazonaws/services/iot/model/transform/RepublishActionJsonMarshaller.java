package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.MqttHeaders;
import com.amazonaws.services.iot.model.RepublishAction;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class RepublishActionJsonMarshaller {
    private static RepublishActionJsonMarshaller instance;

    public static RepublishActionJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new RepublishActionJsonMarshaller();
        }
        return instance;
    }

    public void marshall(RepublishAction republishAction, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (republishAction.getRoleArn() != null) {
            String roleArn = republishAction.getRoleArn();
            awsJsonWriter.name("roleArn");
            awsJsonWriter.value(roleArn);
        }
        if (republishAction.getTopic() != null) {
            String topic = republishAction.getTopic();
            awsJsonWriter.name("topic");
            awsJsonWriter.value(topic);
        }
        if (republishAction.getQos() != null) {
            Integer qos = republishAction.getQos();
            awsJsonWriter.name("qos");
            awsJsonWriter.value(qos);
        }
        if (republishAction.getHeaders() != null) {
            MqttHeaders headers = republishAction.getHeaders();
            awsJsonWriter.name("headers");
            MqttHeadersJsonMarshaller.getInstance().marshall(headers, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }
}
