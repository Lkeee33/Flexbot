package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteMitigationActionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteMitigationActionRequestMarshaller implements Marshaller<Request<DeleteMitigationActionRequest>, DeleteMitigationActionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteMitigationActionRequest> marshall(DeleteMitigationActionRequest deleteMitigationActionRequest) {
        if (deleteMitigationActionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteMitigationActionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteMitigationActionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/mitigationactions/actions/{actionName}", "{actionName}", deleteMitigationActionRequest.getActionName() == null ? "" : StringUtils.fromString(deleteMitigationActionRequest.getActionName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
