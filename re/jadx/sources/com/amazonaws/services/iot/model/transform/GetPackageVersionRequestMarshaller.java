package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.GetPackageVersionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageVersionRequestMarshaller implements Marshaller<Request<GetPackageVersionRequest>, GetPackageVersionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetPackageVersionRequest> marshall(GetPackageVersionRequest getPackageVersionRequest) {
        if (getPackageVersionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetPackageVersionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getPackageVersionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/packages/{packageName}/versions/{versionName}".replace("{packageName}", getPackageVersionRequest.getPackageName() == null ? "" : StringUtils.fromString(getPackageVersionRequest.getPackageName())), "{versionName}", getPackageVersionRequest.getVersionName() != null ? StringUtils.fromString(getPackageVersionRequest.getVersionName()) : "", defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
