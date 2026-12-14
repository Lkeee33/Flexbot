package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteJobExecutionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteJobExecutionRequestMarshaller implements Marshaller<Request<DeleteJobExecutionRequest>, DeleteJobExecutionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteJobExecutionRequest> marshall(DeleteJobExecutionRequest deleteJobExecutionRequest) {
        if (deleteJobExecutionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteJobExecutionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteJobExecutionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        String strReplace = "/things/{thingName}/jobs/{jobId}/executionNumber/{executionNumber}".replace("{jobId}", deleteJobExecutionRequest.getJobId() == null ? "" : StringUtils.fromString(deleteJobExecutionRequest.getJobId())).replace("{thingName}", deleteJobExecutionRequest.getThingName() == null ? "" : StringUtils.fromString(deleteJobExecutionRequest.getThingName())).replace("{executionNumber}", deleteJobExecutionRequest.getExecutionNumber() != null ? StringUtils.fromLong(deleteJobExecutionRequest.getExecutionNumber()) : "");
        if (deleteJobExecutionRequest.getForce() != null) {
            defaultRequest.addParameter("force", StringUtils.fromBoolean(deleteJobExecutionRequest.getForce()));
        }
        if (deleteJobExecutionRequest.getNamespaceId() != null) {
            defaultRequest.addParameter("namespaceId", StringUtils.fromString(deleteJobExecutionRequest.getNamespaceId()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
