package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListDetectMitigationActionsTasksRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListDetectMitigationActionsTasksRequestMarshaller implements Marshaller<Request<ListDetectMitigationActionsTasksRequest>, ListDetectMitigationActionsTasksRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListDetectMitigationActionsTasksRequest> marshall(ListDetectMitigationActionsTasksRequest listDetectMitigationActionsTasksRequest) {
        if (listDetectMitigationActionsTasksRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListDetectMitigationActionsTasksRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listDetectMitigationActionsTasksRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listDetectMitigationActionsTasksRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listDetectMitigationActionsTasksRequest.getMaxResults()));
        }
        if (listDetectMitigationActionsTasksRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listDetectMitigationActionsTasksRequest.getNextToken()));
        }
        if (listDetectMitigationActionsTasksRequest.getStartTime() != null) {
            defaultRequest.addParameter(Extras.INSTANT_OFFER_START_TIME, StringUtils.fromDate(listDetectMitigationActionsTasksRequest.getStartTime()));
        }
        if (listDetectMitigationActionsTasksRequest.getEndTime() != null) {
            defaultRequest.addParameter("endTime", StringUtils.fromDate(listDetectMitigationActionsTasksRequest.getEndTime()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/detect/mitigationactions/tasks", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
