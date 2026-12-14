package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeAuditFindingRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAuditFindingRequestMarshaller implements Marshaller<Request<DescribeAuditFindingRequest>, DescribeAuditFindingRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeAuditFindingRequest> marshall(DescribeAuditFindingRequest describeAuditFindingRequest) {
        if (describeAuditFindingRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeAuditFindingRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeAuditFindingRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/audit/findings/{findingId}", "{findingId}", describeAuditFindingRequest.getFindingId() == null ? "" : StringUtils.fromString(describeAuditFindingRequest.getFindingId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
