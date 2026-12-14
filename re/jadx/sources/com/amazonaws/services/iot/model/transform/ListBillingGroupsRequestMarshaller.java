package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListBillingGroupsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListBillingGroupsRequestMarshaller implements Marshaller<Request<ListBillingGroupsRequest>, ListBillingGroupsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListBillingGroupsRequest> marshall(ListBillingGroupsRequest listBillingGroupsRequest) {
        if (listBillingGroupsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListBillingGroupsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listBillingGroupsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listBillingGroupsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listBillingGroupsRequest.getNextToken()));
        }
        if (listBillingGroupsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listBillingGroupsRequest.getMaxResults()));
        }
        if (listBillingGroupsRequest.getNamePrefixFilter() != null) {
            defaultRequest.addParameter("namePrefixFilter", StringUtils.fromString(listBillingGroupsRequest.getNamePrefixFilter()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/billing-groups", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
