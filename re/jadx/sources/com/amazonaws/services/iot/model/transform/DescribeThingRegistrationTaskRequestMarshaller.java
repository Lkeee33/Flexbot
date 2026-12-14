package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeThingRegistrationTaskRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeThingRegistrationTaskRequestMarshaller implements Marshaller<Request<DescribeThingRegistrationTaskRequest>, DescribeThingRegistrationTaskRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeThingRegistrationTaskRequest> marshall(DescribeThingRegistrationTaskRequest describeThingRegistrationTaskRequest) {
        if (describeThingRegistrationTaskRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeThingRegistrationTaskRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeThingRegistrationTaskRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/thing-registration-tasks/{taskId}", "{taskId}", describeThingRegistrationTaskRequest.getTaskId() == null ? "" : StringUtils.fromString(describeThingRegistrationTaskRequest.getTaskId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
