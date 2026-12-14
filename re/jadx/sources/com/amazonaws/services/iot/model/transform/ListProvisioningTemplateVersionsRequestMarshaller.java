package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListProvisioningTemplateVersionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListProvisioningTemplateVersionsRequestMarshaller implements Marshaller<Request<ListProvisioningTemplateVersionsRequest>, ListProvisioningTemplateVersionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListProvisioningTemplateVersionsRequest> marshall(ListProvisioningTemplateVersionsRequest listProvisioningTemplateVersionsRequest) {
        if (listProvisioningTemplateVersionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListProvisioningTemplateVersionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listProvisioningTemplateVersionsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/provisioning-templates/{templateName}/versions".replace("{templateName}", listProvisioningTemplateVersionsRequest.getTemplateName() == null ? "" : StringUtils.fromString(listProvisioningTemplateVersionsRequest.getTemplateName()));
        if (listProvisioningTemplateVersionsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listProvisioningTemplateVersionsRequest.getMaxResults()));
        }
        if (listProvisioningTemplateVersionsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listProvisioningTemplateVersionsRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
