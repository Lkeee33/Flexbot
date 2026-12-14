package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazonaws.services.iot.model.ErrorInfo;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class ErrorInfoJsonMarshaller {
    private static ErrorInfoJsonMarshaller instance;

    public static ErrorInfoJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new ErrorInfoJsonMarshaller();
        }
        return instance;
    }

    public void marshall(ErrorInfo errorInfo, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (errorInfo.getCode() != null) {
            String code = errorInfo.getCode();
            awsJsonWriter.name(EzetapConstants.CODE);
            awsJsonWriter.value(code);
        }
        if (errorInfo.getMessage() != null) {
            String message = errorInfo.getMessage();
            awsJsonWriter.name("message");
            awsJsonWriter.value(message);
        }
        awsJsonWriter.endObject();
    }
}
