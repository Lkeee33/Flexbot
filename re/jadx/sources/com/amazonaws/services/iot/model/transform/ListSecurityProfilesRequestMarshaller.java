package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListSecurityProfilesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListSecurityProfilesRequestMarshaller implements Marshaller<Request<ListSecurityProfilesRequest>, ListSecurityProfilesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListSecurityProfilesRequest> marshall(ListSecurityProfilesRequest listSecurityProfilesRequest) {
        if (listSecurityProfilesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListSecurityProfilesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listSecurityProfilesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listSecurityProfilesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listSecurityProfilesRequest.getNextToken()));
        }
        if (listSecurityProfilesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listSecurityProfilesRequest.getMaxResults()));
        }
        if (listSecurityProfilesRequest.getDimensionName() != null) {
            defaultRequest.addParameter("dimensionName", StringUtils.fromString(listSecurityProfilesRequest.getDimensionName()));
        }
        if (listSecurityProfilesRequest.getMetricName() != null) {
            defaultRequest.addParameter("metricName", StringUtils.fromString(listSecurityProfilesRequest.getMetricName()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/security-profiles", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
