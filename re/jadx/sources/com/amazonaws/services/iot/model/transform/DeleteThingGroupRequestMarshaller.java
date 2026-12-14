package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteThingGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteThingGroupRequestMarshaller implements Marshaller<Request<DeleteThingGroupRequest>, DeleteThingGroupRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteThingGroupRequest> marshall(DeleteThingGroupRequest deleteThingGroupRequest) {
        if (deleteThingGroupRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteThingGroupRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteThingGroupRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        String strReplace = "/thing-groups/{thingGroupName}".replace("{thingGroupName}", deleteThingGroupRequest.getThingGroupName() == null ? "" : StringUtils.fromString(deleteThingGroupRequest.getThingGroupName()));
        if (deleteThingGroupRequest.getExpectedVersion() != null) {
            defaultRequest.addParameter("expectedVersion", StringUtils.fromLong(deleteThingGroupRequest.getExpectedVersion()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
