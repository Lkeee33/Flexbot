package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListTopicRulesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListTopicRulesRequestMarshaller implements Marshaller<Request<ListTopicRulesRequest>, ListTopicRulesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListTopicRulesRequest> marshall(ListTopicRulesRequest listTopicRulesRequest) {
        if (listTopicRulesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListTopicRulesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listTopicRulesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listTopicRulesRequest.getTopic() != null) {
            defaultRequest.addParameter("topic", StringUtils.fromString(listTopicRulesRequest.getTopic()));
        }
        if (listTopicRulesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listTopicRulesRequest.getMaxResults()));
        }
        if (listTopicRulesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listTopicRulesRequest.getNextToken()));
        }
        if (listTopicRulesRequest.getRuleDisabled() != null) {
            defaultRequest.addParameter("ruleDisabled", StringUtils.fromBoolean(listTopicRulesRequest.getRuleDisabled()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/rules", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
