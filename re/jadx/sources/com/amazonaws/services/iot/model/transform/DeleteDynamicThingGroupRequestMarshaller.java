package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteDynamicThingGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteDynamicThingGroupRequestMarshaller implements Marshaller<Request<DeleteDynamicThingGroupRequest>, DeleteDynamicThingGroupRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteDynamicThingGroupRequest> marshall(DeleteDynamicThingGroupRequest deleteDynamicThingGroupRequest) {
        if (deleteDynamicThingGroupRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteDynamicThingGroupRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteDynamicThingGroupRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        String strReplace = "/dynamic-thing-groups/{thingGroupName}".replace("{thingGroupName}", deleteDynamicThingGroupRequest.getThingGroupName() == null ? "" : StringUtils.fromString(deleteDynamicThingGroupRequest.getThingGroupName()));
        if (deleteDynamicThingGroupRequest.getExpectedVersion() != null) {
            defaultRequest.addParameter("expectedVersion", StringUtils.fromLong(deleteDynamicThingGroupRequest.getExpectedVersion()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
