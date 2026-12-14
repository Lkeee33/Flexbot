package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListTargetsForSecurityProfileRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListTargetsForSecurityProfileRequestMarshaller implements Marshaller<Request<ListTargetsForSecurityProfileRequest>, ListTargetsForSecurityProfileRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListTargetsForSecurityProfileRequest> marshall(ListTargetsForSecurityProfileRequest listTargetsForSecurityProfileRequest) {
        if (listTargetsForSecurityProfileRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListTargetsForSecurityProfileRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listTargetsForSecurityProfileRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/security-profiles/{securityProfileName}/targets".replace("{securityProfileName}", listTargetsForSecurityProfileRequest.getSecurityProfileName() == null ? "" : StringUtils.fromString(listTargetsForSecurityProfileRequest.getSecurityProfileName()));
        if (listTargetsForSecurityProfileRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listTargetsForSecurityProfileRequest.getNextToken()));
        }
        if (listTargetsForSecurityProfileRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listTargetsForSecurityProfileRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
