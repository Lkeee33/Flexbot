package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListDimensionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListDimensionsRequestMarshaller implements Marshaller<Request<ListDimensionsRequest>, ListDimensionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListDimensionsRequest> marshall(ListDimensionsRequest listDimensionsRequest) {
        if (listDimensionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListDimensionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listDimensionsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listDimensionsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listDimensionsRequest.getNextToken()));
        }
        if (listDimensionsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listDimensionsRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/dimensions", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
