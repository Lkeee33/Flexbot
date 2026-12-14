package com.amazonaws.services.iotdata.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iotdata.model.ListRetainedMessagesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListRetainedMessagesRequestMarshaller implements Marshaller<Request<ListRetainedMessagesRequest>, ListRetainedMessagesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListRetainedMessagesRequest> marshall(ListRetainedMessagesRequest listRetainedMessagesRequest) {
        if (listRetainedMessagesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListRetainedMessagesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listRetainedMessagesRequest, "AWSIotData");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listRetainedMessagesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listRetainedMessagesRequest.getNextToken()));
        }
        if (listRetainedMessagesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listRetainedMessagesRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/retainedMessage", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
