package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.GetPackageRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageRequestMarshaller implements Marshaller<Request<GetPackageRequest>, GetPackageRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetPackageRequest> marshall(GetPackageRequest getPackageRequest) {
        if (getPackageRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetPackageRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getPackageRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/packages/{packageName}", "{packageName}", getPackageRequest.getPackageName() == null ? "" : StringUtils.fromString(getPackageRequest.getPackageName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
