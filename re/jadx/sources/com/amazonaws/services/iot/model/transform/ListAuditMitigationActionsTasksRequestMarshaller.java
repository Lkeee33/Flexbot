package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListAuditMitigationActionsTasksRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListAuditMitigationActionsTasksRequestMarshaller implements Marshaller<Request<ListAuditMitigationActionsTasksRequest>, ListAuditMitigationActionsTasksRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListAuditMitigationActionsTasksRequest> marshall(ListAuditMitigationActionsTasksRequest listAuditMitigationActionsTasksRequest) {
        if (listAuditMitigationActionsTasksRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListAuditMitigationActionsTasksRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listAuditMitigationActionsTasksRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listAuditMitigationActionsTasksRequest.getAuditTaskId() != null) {
            defaultRequest.addParameter("auditTaskId", StringUtils.fromString(listAuditMitigationActionsTasksRequest.getAuditTaskId()));
        }
        if (listAuditMitigationActionsTasksRequest.getFindingId() != null) {
            defaultRequest.addParameter("findingId", StringUtils.fromString(listAuditMitigationActionsTasksRequest.getFindingId()));
        }
        if (listAuditMitigationActionsTasksRequest.getTaskStatus() != null) {
            defaultRequest.addParameter("taskStatus", StringUtils.fromString(listAuditMitigationActionsTasksRequest.getTaskStatus()));
        }
        if (listAuditMitigationActionsTasksRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listAuditMitigationActionsTasksRequest.getMaxResults()));
        }
        if (listAuditMitigationActionsTasksRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listAuditMitigationActionsTasksRequest.getNextToken()));
        }
        if (listAuditMitigationActionsTasksRequest.getStartTime() != null) {
            defaultRequest.addParameter(Extras.INSTANT_OFFER_START_TIME, StringUtils.fromDate(listAuditMitigationActionsTasksRequest.getStartTime()));
        }
        if (listAuditMitigationActionsTasksRequest.getEndTime() != null) {
            defaultRequest.addParameter("endTime", StringUtils.fromDate(listAuditMitigationActionsTasksRequest.getEndTime()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/audit/mitigationactions/tasks", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
