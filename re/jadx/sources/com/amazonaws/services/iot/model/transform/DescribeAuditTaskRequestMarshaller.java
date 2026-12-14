package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeAuditTaskRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAuditTaskRequestMarshaller implements Marshaller<Request<DescribeAuditTaskRequest>, DescribeAuditTaskRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeAuditTaskRequest> marshall(DescribeAuditTaskRequest describeAuditTaskRequest) {
        if (describeAuditTaskRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeAuditTaskRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeAuditTaskRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/audit/tasks/{taskId}", "{taskId}", describeAuditTaskRequest.getTaskId() == null ? "" : StringUtils.fromString(describeAuditTaskRequest.getTaskId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
