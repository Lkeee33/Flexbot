package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeAuditMitigationActionsTaskRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAuditMitigationActionsTaskRequestMarshaller implements Marshaller<Request<DescribeAuditMitigationActionsTaskRequest>, DescribeAuditMitigationActionsTaskRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeAuditMitigationActionsTaskRequest> marshall(DescribeAuditMitigationActionsTaskRequest describeAuditMitigationActionsTaskRequest) {
        if (describeAuditMitigationActionsTaskRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeAuditMitigationActionsTaskRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeAuditMitigationActionsTaskRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/audit/mitigationactions/tasks/{taskId}", "{taskId}", describeAuditMitigationActionsTaskRequest.getTaskId() == null ? "" : StringUtils.fromString(describeAuditMitigationActionsTaskRequest.getTaskId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
