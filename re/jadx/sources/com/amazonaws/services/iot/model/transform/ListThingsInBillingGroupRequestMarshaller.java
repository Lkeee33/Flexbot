package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListThingsInBillingGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListThingsInBillingGroupRequestMarshaller implements Marshaller<Request<ListThingsInBillingGroupRequest>, ListThingsInBillingGroupRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListThingsInBillingGroupRequest> marshall(ListThingsInBillingGroupRequest listThingsInBillingGroupRequest) {
        if (listThingsInBillingGroupRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListThingsInBillingGroupRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listThingsInBillingGroupRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/billing-groups/{billingGroupName}/things".replace("{billingGroupName}", listThingsInBillingGroupRequest.getBillingGroupName() == null ? "" : StringUtils.fromString(listThingsInBillingGroupRequest.getBillingGroupName()));
        if (listThingsInBillingGroupRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listThingsInBillingGroupRequest.getNextToken()));
        }
        if (listThingsInBillingGroupRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listThingsInBillingGroupRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
