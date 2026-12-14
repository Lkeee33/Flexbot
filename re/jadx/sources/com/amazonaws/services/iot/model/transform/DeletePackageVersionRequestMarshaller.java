package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeletePackageVersionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeletePackageVersionRequestMarshaller implements Marshaller<Request<DeletePackageVersionRequest>, DeletePackageVersionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeletePackageVersionRequest> marshall(DeletePackageVersionRequest deletePackageVersionRequest) {
        if (deletePackageVersionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeletePackageVersionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deletePackageVersionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        String strReplace = "/packages/{packageName}/versions/{versionName}".replace("{packageName}", deletePackageVersionRequest.getPackageName() == null ? "" : StringUtils.fromString(deletePackageVersionRequest.getPackageName())).replace("{versionName}", deletePackageVersionRequest.getVersionName() != null ? StringUtils.fromString(deletePackageVersionRequest.getVersionName()) : "");
        if (deletePackageVersionRequest.getClientToken() != null) {
            defaultRequest.addParameter("clientToken", StringUtils.fromString(deletePackageVersionRequest.getClientToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
