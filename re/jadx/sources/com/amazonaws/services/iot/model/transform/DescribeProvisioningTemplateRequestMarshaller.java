package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeProvisioningTemplateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeProvisioningTemplateRequestMarshaller implements Marshaller<Request<DescribeProvisioningTemplateRequest>, DescribeProvisioningTemplateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeProvisioningTemplateRequest> marshall(DescribeProvisioningTemplateRequest describeProvisioningTemplateRequest) {
        if (describeProvisioningTemplateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeProvisioningTemplateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeProvisioningTemplateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/provisioning-templates/{templateName}", "{templateName}", describeProvisioningTemplateRequest.getTemplateName() == null ? "" : StringUtils.fromString(describeProvisioningTemplateRequest.getTemplateName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
