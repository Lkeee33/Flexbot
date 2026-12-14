package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.MqttHeaders;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: loaded from: classes18.dex */
class MqttHeadersJsonUnmarshaller implements Unmarshaller<MqttHeaders, JsonUnmarshallerContext> {
    private static MqttHeadersJsonUnmarshaller instance;

    public static MqttHeadersJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new MqttHeadersJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public MqttHeaders unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        MqttHeaders mqttHeaders = new MqttHeaders();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("payloadFormatIndicator")) {
                mqttHeaders.setPayloadFormatIndicator(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(CMSAttributeTableGenerator.CONTENT_TYPE)) {
                mqttHeaders.setContentType(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("responseTopic")) {
                mqttHeaders.setResponseTopic(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("correlationData")) {
                mqttHeaders.setCorrelationData(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("messageExpiry")) {
                mqttHeaders.setMessageExpiry(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("userProperties")) {
                mqttHeaders.setUserProperties(new ListUnmarshaller(UserPropertyJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return mqttHeaders;
    }
}
