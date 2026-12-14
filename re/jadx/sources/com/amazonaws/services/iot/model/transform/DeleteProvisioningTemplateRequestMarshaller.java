package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteProvisioningTemplateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteProvisioningTemplateRequestMarshaller implements Marshaller<Request<DeleteProvisioningTemplateRequest>, DeleteProvisioningTemplateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteProvisioningTemplateRequest> marshall(DeleteProvisioningTemplateRequest deleteProvisioningTemplateRequest) {
        if (deleteProvisioningTemplateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteProvisioningTemplateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteProvisioningTemplateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/provisioning-templates/{templateName}", "{templateName}", deleteProvisioningTemplateRequest.getTemplateName() == null ? "" : StringUtils.fromString(deleteProvisioningTemplateRequest.getTemplateName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
