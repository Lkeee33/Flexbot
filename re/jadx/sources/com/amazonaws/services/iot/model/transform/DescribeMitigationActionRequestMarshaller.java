package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeMitigationActionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeMitigationActionRequestMarshaller implements Marshaller<Request<DescribeMitigationActionRequest>, DescribeMitigationActionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeMitigationActionRequest> marshall(DescribeMitigationActionRequest describeMitigationActionRequest) {
        if (describeMitigationActionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeMitigationActionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeMitigationActionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/mitigationactions/actions/{actionName}", "{actionName}", describeMitigationActionRequest.getActionName() == null ? "" : StringUtils.fromString(describeMitigationActionRequest.getActionName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
