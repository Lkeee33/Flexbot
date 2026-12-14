package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListAuthorizersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class ListAuthorizersRequestMarshaller implements Marshaller<Request<ListAuthorizersRequest>, ListAuthorizersRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListAuthorizersRequest> marshall(ListAuthorizersRequest listAuthorizersRequest) {
        if (listAuthorizersRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListAuthorizersRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listAuthorizersRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listAuthorizersRequest.getPageSize() != null) {
            defaultRequest.addParameter("pageSize", StringUtils.fromInteger(listAuthorizersRequest.getPageSize()));
        }
        if (listAuthorizersRequest.getMarker() != null) {
            defaultRequest.addParameter("marker", StringUtils.fromString(listAuthorizersRequest.getMarker()));
        }
        if (listAuthorizersRequest.getAscendingOrder() != null) {
            defaultRequest.addParameter("isAscendingOrder", StringUtils.fromBoolean(listAuthorizersRequest.getAscendingOrder()));
        }
        if (listAuthorizersRequest.getStatus() != null) {
            defaultRequest.addParameter("status", StringUtils.fromString(listAuthorizersRequest.getStatus()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/authorizers/", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
