package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListPackageVersionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackageVersionsRequestMarshaller implements Marshaller<Request<ListPackageVersionsRequest>, ListPackageVersionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListPackageVersionsRequest> marshall(ListPackageVersionsRequest listPackageVersionsRequest) {
        if (listPackageVersionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListPackageVersionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listPackageVersionsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/packages/{packageName}/versions".replace("{packageName}", listPackageVersionsRequest.getPackageName() == null ? "" : StringUtils.fromString(listPackageVersionsRequest.getPackageName()));
        if (listPackageVersionsRequest.getStatus() != null) {
            defaultRequest.addParameter("status", StringUtils.fromString(listPackageVersionsRequest.getStatus()));
        }
        if (listPackageVersionsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listPackageVersionsRequest.getMaxResults()));
        }
        if (listPackageVersionsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listPackageVersionsRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
