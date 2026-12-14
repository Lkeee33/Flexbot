package com.amazonaws.services.iot.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.GetPackageConfigurationRequest;
import com.amazonaws.transform.Marshaller;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageConfigurationRequestMarshaller implements Marshaller<Request<GetPackageConfigurationRequest>, GetPackageConfigurationRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetPackageConfigurationRequest> marshall(GetPackageConfigurationRequest getPackageConfigurationRequest) {
        if (getPackageConfigurationRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetPackageConfigurationRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getPackageConfigurationRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        defaultRequest.setResourcePath("/package-configuration");
        if (!defaultRequest.getHeaders().containsKey("Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
