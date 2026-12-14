package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteCustomMetricRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteCustomMetricRequestMarshaller implements Marshaller<Request<DeleteCustomMetricRequest>, DeleteCustomMetricRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteCustomMetricRequest> marshall(DeleteCustomMetricRequest deleteCustomMetricRequest) {
        if (deleteCustomMetricRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteCustomMetricRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteCustomMetricRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/custom-metric/{metricName}", "{metricName}", deleteCustomMetricRequest.getMetricName() == null ? "" : StringUtils.fromString(deleteCustomMetricRequest.getMetricName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
