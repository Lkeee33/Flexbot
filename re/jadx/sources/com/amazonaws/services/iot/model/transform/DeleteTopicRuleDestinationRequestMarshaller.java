package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteTopicRuleDestinationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteTopicRuleDestinationRequestMarshaller implements Marshaller<Request<DeleteTopicRuleDestinationRequest>, DeleteTopicRuleDestinationRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteTopicRuleDestinationRequest> marshall(DeleteTopicRuleDestinationRequest deleteTopicRuleDestinationRequest) {
        if (deleteTopicRuleDestinationRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteTopicRuleDestinationRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteTopicRuleDestinationRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/destinations/{arn+}", "{arn}", deleteTopicRuleDestinationRequest.getArn() == null ? "" : StringUtils.fromString(deleteTopicRuleDestinationRequest.getArn()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
