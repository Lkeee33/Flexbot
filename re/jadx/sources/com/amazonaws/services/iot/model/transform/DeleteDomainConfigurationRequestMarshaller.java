package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteDomainConfigurationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteDomainConfigurationRequestMarshaller implements Marshaller<Request<DeleteDomainConfigurationRequest>, DeleteDomainConfigurationRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteDomainConfigurationRequest> marshall(DeleteDomainConfigurationRequest deleteDomainConfigurationRequest) {
        if (deleteDomainConfigurationRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteDomainConfigurationRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteDomainConfigurationRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/domainConfigurations/{domainConfigurationName}", "{domainConfigurationName}", deleteDomainConfigurationRequest.getDomainConfigurationName() == null ? "" : StringUtils.fromString(deleteDomainConfigurationRequest.getDomainConfigurationName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
