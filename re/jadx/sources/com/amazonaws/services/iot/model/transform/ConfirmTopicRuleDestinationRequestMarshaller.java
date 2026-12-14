package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ConfirmTopicRuleDestinationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class ConfirmTopicRuleDestinationRequestMarshaller implements Marshaller<Request<ConfirmTopicRuleDestinationRequest>, ConfirmTopicRuleDestinationRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ConfirmTopicRuleDestinationRequest> marshall(ConfirmTopicRuleDestinationRequest confirmTopicRuleDestinationRequest) {
        if (confirmTopicRuleDestinationRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmTopicRuleDestinationRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(confirmTopicRuleDestinationRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/confirmdestination/{confirmationToken+}", "{confirmationToken}", confirmTopicRuleDestinationRequest.getConfirmationToken() == null ? "" : StringUtils.fromString(confirmTopicRuleDestinationRequest.getConfirmationToken()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
