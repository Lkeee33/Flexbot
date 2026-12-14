package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeDetectMitigationActionsTaskRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeDetectMitigationActionsTaskRequestMarshaller implements Marshaller<Request<DescribeDetectMitigationActionsTaskRequest>, DescribeDetectMitigationActionsTaskRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeDetectMitigationActionsTaskRequest> marshall(DescribeDetectMitigationActionsTaskRequest describeDetectMitigationActionsTaskRequest) {
        if (describeDetectMitigationActionsTaskRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeDetectMitigationActionsTaskRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeDetectMitigationActionsTaskRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/detect/mitigationactions/tasks/{taskId}", "{taskId}", describeDetectMitigationActionsTaskRequest.getTaskId() == null ? "" : StringUtils.fromString(describeDetectMitigationActionsTaskRequest.getTaskId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
