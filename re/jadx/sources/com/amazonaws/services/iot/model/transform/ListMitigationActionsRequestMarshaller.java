package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListMitigationActionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListMitigationActionsRequestMarshaller implements Marshaller<Request<ListMitigationActionsRequest>, ListMitigationActionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListMitigationActionsRequest> marshall(ListMitigationActionsRequest listMitigationActionsRequest) {
        if (listMitigationActionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListMitigationActionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listMitigationActionsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listMitigationActionsRequest.getActionType() != null) {
            defaultRequest.addParameter("actionType", StringUtils.fromString(listMitigationActionsRequest.getActionType()));
        }
        if (listMitigationActionsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listMitigationActionsRequest.getMaxResults()));
        }
        if (listMitigationActionsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listMitigationActionsRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/mitigationactions/actions", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
