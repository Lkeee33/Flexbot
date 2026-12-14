package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListOTAUpdatesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListOTAUpdatesRequestMarshaller implements Marshaller<Request<ListOTAUpdatesRequest>, ListOTAUpdatesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListOTAUpdatesRequest> marshall(ListOTAUpdatesRequest listOTAUpdatesRequest) {
        if (listOTAUpdatesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListOTAUpdatesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listOTAUpdatesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listOTAUpdatesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listOTAUpdatesRequest.getMaxResults()));
        }
        if (listOTAUpdatesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listOTAUpdatesRequest.getNextToken()));
        }
        if (listOTAUpdatesRequest.getOtaUpdateStatus() != null) {
            defaultRequest.addParameter("otaUpdateStatus", StringUtils.fromString(listOTAUpdatesRequest.getOtaUpdateStatus()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/otaUpdates", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
