package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListProvisioningTemplatesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListProvisioningTemplatesRequestMarshaller implements Marshaller<Request<ListProvisioningTemplatesRequest>, ListProvisioningTemplatesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListProvisioningTemplatesRequest> marshall(ListProvisioningTemplatesRequest listProvisioningTemplatesRequest) {
        if (listProvisioningTemplatesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListProvisioningTemplatesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listProvisioningTemplatesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listProvisioningTemplatesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listProvisioningTemplatesRequest.getMaxResults()));
        }
        if (listProvisioningTemplatesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listProvisioningTemplatesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/provisioning-templates", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
