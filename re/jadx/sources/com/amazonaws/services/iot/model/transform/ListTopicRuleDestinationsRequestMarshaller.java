package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListTopicRuleDestinationsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListTopicRuleDestinationsRequestMarshaller implements Marshaller<Request<ListTopicRuleDestinationsRequest>, ListTopicRuleDestinationsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListTopicRuleDestinationsRequest> marshall(ListTopicRuleDestinationsRequest listTopicRuleDestinationsRequest) {
        if (listTopicRuleDestinationsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListTopicRuleDestinationsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listTopicRuleDestinationsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listTopicRuleDestinationsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listTopicRuleDestinationsRequest.getMaxResults()));
        }
        if (listTopicRuleDestinationsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listTopicRuleDestinationsRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/destinations", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
