package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeThingTypeRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeThingTypeRequestMarshaller implements Marshaller<Request<DescribeThingTypeRequest>, DescribeThingTypeRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeThingTypeRequest> marshall(DescribeThingTypeRequest describeThingTypeRequest) {
        if (describeThingTypeRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeThingTypeRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeThingTypeRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/thing-types/{thingTypeName}", "{thingTypeName}", describeThingTypeRequest.getThingTypeName() == null ? "" : StringUtils.fromString(describeThingTypeRequest.getThingTypeName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
