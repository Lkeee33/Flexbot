package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeletePolicyVersionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeletePolicyVersionRequestMarshaller implements Marshaller<Request<DeletePolicyVersionRequest>, DeletePolicyVersionRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeletePolicyVersionRequest> marshall(DeletePolicyVersionRequest deletePolicyVersionRequest) {
        if (deletePolicyVersionRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeletePolicyVersionRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deletePolicyVersionRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/policies/{policyName}/version/{policyVersionId}".replace("{policyName}", deletePolicyVersionRequest.getPolicyName() == null ? "" : StringUtils.fromString(deletePolicyVersionRequest.getPolicyName())), "{policyVersionId}", deletePolicyVersionRequest.getPolicyVersionId() != null ? StringUtils.fromString(deletePolicyVersionRequest.getPolicyVersionId()) : "", defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
