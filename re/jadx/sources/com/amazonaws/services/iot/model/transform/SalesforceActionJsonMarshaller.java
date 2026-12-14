package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.SalesforceAction;
import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class SalesforceActionJsonMarshaller {
    private static SalesforceActionJsonMarshaller instance;

    public static SalesforceActionJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new SalesforceActionJsonMarshaller();
        }
        return instance;
    }

    public void marshall(SalesforceAction salesforceAction, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (salesforceAction.getToken() != null) {
            String token = salesforceAction.getToken();
            awsJsonWriter.name("token");
            awsJsonWriter.value(token);
        }
        if (salesforceAction.getUrl() != null) {
            String url = salesforceAction.getUrl();
            awsJsonWriter.name(Constants.URL_ENCODING);
            awsJsonWriter.value(url);
        }
        awsJsonWriter.endObject();
    }
}
