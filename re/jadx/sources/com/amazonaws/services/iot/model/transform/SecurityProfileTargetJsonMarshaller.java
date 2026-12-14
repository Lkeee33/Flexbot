package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import com.amazonaws.services.iot.model.SecurityProfileTarget;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class SecurityProfileTargetJsonMarshaller {
    private static SecurityProfileTargetJsonMarshaller instance;

    public static SecurityProfileTargetJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new SecurityProfileTargetJsonMarshaller();
        }
        return instance;
    }

    public void marshall(SecurityProfileTarget securityProfileTarget, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (securityProfileTarget.getArn() != null) {
            String arn = securityProfileTarget.getArn();
            awsJsonWriter.name(AspectsInterpreter.RUNTIME_RESOURCE);
            awsJsonWriter.value(arn);
        }
        awsJsonWriter.endObject();
    }
}
