package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeRoleAliasRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeRoleAliasRequestMarshaller implements Marshaller<Request<DescribeRoleAliasRequest>, DescribeRoleAliasRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeRoleAliasRequest> marshall(DescribeRoleAliasRequest describeRoleAliasRequest) {
        if (describeRoleAliasRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeRoleAliasRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeRoleAliasRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/role-aliases/{roleAlias}", "{roleAlias}", describeRoleAliasRequest.getRoleAlias() == null ? "" : StringUtils.fromString(describeRoleAliasRequest.getRoleAlias()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
