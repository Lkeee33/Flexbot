package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeManagedJobTemplateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeManagedJobTemplateRequestMarshaller implements Marshaller<Request<DescribeManagedJobTemplateRequest>, DescribeManagedJobTemplateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeManagedJobTemplateRequest> marshall(DescribeManagedJobTemplateRequest describeManagedJobTemplateRequest) {
        if (describeManagedJobTemplateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeManagedJobTemplateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeManagedJobTemplateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/managed-job-templates/{templateName}".replace("{templateName}", describeManagedJobTemplateRequest.getTemplateName() == null ? "" : StringUtils.fromString(describeManagedJobTemplateRequest.getTemplateName()));
        if (describeManagedJobTemplateRequest.getTemplateVersion() != null) {
            defaultRequest.addParameter("templateVersion", StringUtils.fromString(describeManagedJobTemplateRequest.getTemplateVersion()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
