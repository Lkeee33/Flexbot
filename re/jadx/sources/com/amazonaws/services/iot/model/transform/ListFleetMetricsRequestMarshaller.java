package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListFleetMetricsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListFleetMetricsRequestMarshaller implements Marshaller<Request<ListFleetMetricsRequest>, ListFleetMetricsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListFleetMetricsRequest> marshall(ListFleetMetricsRequest listFleetMetricsRequest) {
        if (listFleetMetricsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListFleetMetricsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listFleetMetricsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listFleetMetricsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listFleetMetricsRequest.getNextToken()));
        }
        if (listFleetMetricsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listFleetMetricsRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/fleet-metrics", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
