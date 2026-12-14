package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeFleetMetricRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeFleetMetricRequestMarshaller implements Marshaller<Request<DescribeFleetMetricRequest>, DescribeFleetMetricRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeFleetMetricRequest> marshall(DescribeFleetMetricRequest describeFleetMetricRequest) {
        if (describeFleetMetricRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeFleetMetricRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeFleetMetricRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/fleet-metric/{metricName}", "{metricName}", describeFleetMetricRequest.getMetricName() == null ? "" : StringUtils.fromString(describeFleetMetricRequest.getMetricName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
