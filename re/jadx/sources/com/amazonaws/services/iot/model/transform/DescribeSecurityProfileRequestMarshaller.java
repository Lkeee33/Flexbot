package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeSecurityProfileRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeSecurityProfileRequestMarshaller implements Marshaller<Request<DescribeSecurityProfileRequest>, DescribeSecurityProfileRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeSecurityProfileRequest> marshall(DescribeSecurityProfileRequest describeSecurityProfileRequest) {
        if (describeSecurityProfileRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeSecurityProfileRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeSecurityProfileRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/security-profiles/{securityProfileName}", "{securityProfileName}", describeSecurityProfileRequest.getSecurityProfileName() == null ? "" : StringUtils.fromString(describeSecurityProfileRequest.getSecurityProfileName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
