package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListPackagesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackagesRequestMarshaller implements Marshaller<Request<ListPackagesRequest>, ListPackagesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListPackagesRequest> marshall(ListPackagesRequest listPackagesRequest) {
        if (listPackagesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListPackagesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listPackagesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listPackagesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listPackagesRequest.getMaxResults()));
        }
        if (listPackagesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listPackagesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/packages", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
