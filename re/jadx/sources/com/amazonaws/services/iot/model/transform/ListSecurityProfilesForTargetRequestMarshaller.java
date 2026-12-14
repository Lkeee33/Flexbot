package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListSecurityProfilesForTargetRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListSecurityProfilesForTargetRequestMarshaller implements Marshaller<Request<ListSecurityProfilesForTargetRequest>, ListSecurityProfilesForTargetRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListSecurityProfilesForTargetRequest> marshall(ListSecurityProfilesForTargetRequest listSecurityProfilesForTargetRequest) {
        if (listSecurityProfilesForTargetRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListSecurityProfilesForTargetRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listSecurityProfilesForTargetRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listSecurityProfilesForTargetRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listSecurityProfilesForTargetRequest.getNextToken()));
        }
        if (listSecurityProfilesForTargetRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listSecurityProfilesForTargetRequest.getMaxResults()));
        }
        if (listSecurityProfilesForTargetRequest.getRecursive() != null) {
            defaultRequest.addParameter("recursive", StringUtils.fromBoolean(listSecurityProfilesForTargetRequest.getRecursive()));
        }
        if (listSecurityProfilesForTargetRequest.getSecurityProfileTargetArn() != null) {
            defaultRequest.addParameter("securityProfileTargetArn", StringUtils.fromString(listSecurityProfilesForTargetRequest.getSecurityProfileTargetArn()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/security-profiles-for-target", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
