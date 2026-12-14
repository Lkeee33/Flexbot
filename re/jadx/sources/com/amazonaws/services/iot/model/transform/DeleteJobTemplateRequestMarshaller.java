package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteJobTemplateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteJobTemplateRequestMarshaller implements Marshaller<Request<DeleteJobTemplateRequest>, DeleteJobTemplateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteJobTemplateRequest> marshall(DeleteJobTemplateRequest deleteJobTemplateRequest) {
        if (deleteJobTemplateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteJobTemplateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteJobTemplateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/job-templates/{jobTemplateId}", "{jobTemplateId}", deleteJobTemplateRequest.getJobTemplateId() == null ? "" : StringUtils.fromString(deleteJobTemplateRequest.getJobTemplateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
