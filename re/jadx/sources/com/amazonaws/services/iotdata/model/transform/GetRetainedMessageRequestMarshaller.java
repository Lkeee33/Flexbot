package com.amazonaws.services.iotdata.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iotdata.model.GetRetainedMessageRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class GetRetainedMessageRequestMarshaller implements Marshaller<Request<GetRetainedMessageRequest>, GetRetainedMessageRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetRetainedMessageRequest> marshall(GetRetainedMessageRequest getRetainedMessageRequest) {
        if (getRetainedMessageRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetRetainedMessageRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getRetainedMessageRequest, "AWSIotData");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/retainedMessage/{topic}", "{topic}", getRetainedMessageRequest.getTopic() == null ? "" : StringUtils.fromString(getRetainedMessageRequest.getTopic()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
