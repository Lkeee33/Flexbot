package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListRelatedResourcesForAuditFindingRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListRelatedResourcesForAuditFindingRequestMarshaller implements Marshaller<Request<ListRelatedResourcesForAuditFindingRequest>, ListRelatedResourcesForAuditFindingRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListRelatedResourcesForAuditFindingRequest> marshall(ListRelatedResourcesForAuditFindingRequest listRelatedResourcesForAuditFindingRequest) {
        if (listRelatedResourcesForAuditFindingRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListRelatedResourcesForAuditFindingRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listRelatedResourcesForAuditFindingRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listRelatedResourcesForAuditFindingRequest.getFindingId() != null) {
            defaultRequest.addParameter("findingId", StringUtils.fromString(listRelatedResourcesForAuditFindingRequest.getFindingId()));
        }
        if (listRelatedResourcesForAuditFindingRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listRelatedResourcesForAuditFindingRequest.getNextToken()));
        }
        if (listRelatedResourcesForAuditFindingRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listRelatedResourcesForAuditFindingRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/audit/relatedResources", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
