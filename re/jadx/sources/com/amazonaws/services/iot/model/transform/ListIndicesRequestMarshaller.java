package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListIndicesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListIndicesRequestMarshaller implements Marshaller<Request<ListIndicesRequest>, ListIndicesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListIndicesRequest> marshall(ListIndicesRequest listIndicesRequest) {
        if (listIndicesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListIndicesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listIndicesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listIndicesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listIndicesRequest.getNextToken()));
        }
        if (listIndicesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listIndicesRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/indices", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
