package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListThingRegistrationTaskReportsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListThingRegistrationTaskReportsRequestMarshaller implements Marshaller<Request<ListThingRegistrationTaskReportsRequest>, ListThingRegistrationTaskReportsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListThingRegistrationTaskReportsRequest> marshall(ListThingRegistrationTaskReportsRequest listThingRegistrationTaskReportsRequest) {
        if (listThingRegistrationTaskReportsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListThingRegistrationTaskReportsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listThingRegistrationTaskReportsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/thing-registration-tasks/{taskId}/reports".replace("{taskId}", listThingRegistrationTaskReportsRequest.getTaskId() == null ? "" : StringUtils.fromString(listThingRegistrationTaskReportsRequest.getTaskId()));
        if (listThingRegistrationTaskReportsRequest.getReportType() != null) {
            defaultRequest.addParameter("reportType", StringUtils.fromString(listThingRegistrationTaskReportsRequest.getReportType()));
        }
        if (listThingRegistrationTaskReportsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listThingRegistrationTaskReportsRequest.getNextToken()));
        }
        if (listThingRegistrationTaskReportsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listThingRegistrationTaskReportsRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
