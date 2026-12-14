package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteThingTypeRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteThingTypeRequestMarshaller implements Marshaller<Request<DeleteThingTypeRequest>, DeleteThingTypeRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteThingTypeRequest> marshall(DeleteThingTypeRequest deleteThingTypeRequest) {
        if (deleteThingTypeRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteThingTypeRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteThingTypeRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/thing-types/{thingTypeName}", "{thingTypeName}", deleteThingTypeRequest.getThingTypeName() == null ? "" : StringUtils.fromString(deleteThingTypeRequest.getThingTypeName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
