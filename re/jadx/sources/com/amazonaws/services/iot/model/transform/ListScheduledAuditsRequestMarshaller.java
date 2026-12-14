package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListScheduledAuditsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListScheduledAuditsRequestMarshaller implements Marshaller<Request<ListScheduledAuditsRequest>, ListScheduledAuditsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListScheduledAuditsRequest> marshall(ListScheduledAuditsRequest listScheduledAuditsRequest) {
        if (listScheduledAuditsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListScheduledAuditsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listScheduledAuditsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listScheduledAuditsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listScheduledAuditsRequest.getNextToken()));
        }
        if (listScheduledAuditsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listScheduledAuditsRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/audit/scheduledaudits", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
