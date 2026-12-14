package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteRoleAliasRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteRoleAliasRequestMarshaller implements Marshaller<Request<DeleteRoleAliasRequest>, DeleteRoleAliasRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteRoleAliasRequest> marshall(DeleteRoleAliasRequest deleteRoleAliasRequest) {
        if (deleteRoleAliasRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteRoleAliasRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteRoleAliasRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/role-aliases/{roleAlias}", "{roleAlias}", deleteRoleAliasRequest.getRoleAlias() == null ? "" : StringUtils.fromString(deleteRoleAliasRequest.getRoleAlias()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
