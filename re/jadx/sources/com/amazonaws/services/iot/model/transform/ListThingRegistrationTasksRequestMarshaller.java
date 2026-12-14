package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListThingRegistrationTasksRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListThingRegistrationTasksRequestMarshaller implements Marshaller<Request<ListThingRegistrationTasksRequest>, ListThingRegistrationTasksRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListThingRegistrationTasksRequest> marshall(ListThingRegistrationTasksRequest listThingRegistrationTasksRequest) {
        if (listThingRegistrationTasksRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListThingRegistrationTasksRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listThingRegistrationTasksRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listThingRegistrationTasksRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listThingRegistrationTasksRequest.getNextToken()));
        }
        if (listThingRegistrationTasksRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listThingRegistrationTasksRequest.getMaxResults()));
        }
        if (listThingRegistrationTasksRequest.getStatus() != null) {
            defaultRequest.addParameter("status", StringUtils.fromString(listThingRegistrationTasksRequest.getStatus()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/thing-registration-tasks", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
