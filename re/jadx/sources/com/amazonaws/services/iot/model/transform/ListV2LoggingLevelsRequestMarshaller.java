package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListV2LoggingLevelsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListV2LoggingLevelsRequestMarshaller implements Marshaller<Request<ListV2LoggingLevelsRequest>, ListV2LoggingLevelsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListV2LoggingLevelsRequest> marshall(ListV2LoggingLevelsRequest listV2LoggingLevelsRequest) {
        if (listV2LoggingLevelsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListV2LoggingLevelsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listV2LoggingLevelsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listV2LoggingLevelsRequest.getTargetType() != null) {
            defaultRequest.addParameter("targetType", StringUtils.fromString(listV2LoggingLevelsRequest.getTargetType()));
        }
        if (listV2LoggingLevelsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listV2LoggingLevelsRequest.getNextToken()));
        }
        if (listV2LoggingLevelsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listV2LoggingLevelsRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/v2LoggingLevel", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
