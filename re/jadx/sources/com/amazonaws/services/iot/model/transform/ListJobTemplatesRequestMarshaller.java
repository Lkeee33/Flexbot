package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListJobTemplatesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListJobTemplatesRequestMarshaller implements Marshaller<Request<ListJobTemplatesRequest>, ListJobTemplatesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListJobTemplatesRequest> marshall(ListJobTemplatesRequest listJobTemplatesRequest) {
        if (listJobTemplatesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListJobTemplatesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listJobTemplatesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listJobTemplatesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listJobTemplatesRequest.getMaxResults()));
        }
        if (listJobTemplatesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listJobTemplatesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/job-templates", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
