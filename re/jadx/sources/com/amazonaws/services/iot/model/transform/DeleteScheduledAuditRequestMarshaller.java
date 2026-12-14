package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteScheduledAuditRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteScheduledAuditRequestMarshaller implements Marshaller<Request<DeleteScheduledAuditRequest>, DeleteScheduledAuditRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteScheduledAuditRequest> marshall(DeleteScheduledAuditRequest deleteScheduledAuditRequest) {
        if (deleteScheduledAuditRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteScheduledAuditRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteScheduledAuditRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/audit/scheduledaudits/{scheduledAuditName}", "{scheduledAuditName}", deleteScheduledAuditRequest.getScheduledAuditName() == null ? "" : StringUtils.fromString(deleteScheduledAuditRequest.getScheduledAuditName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
