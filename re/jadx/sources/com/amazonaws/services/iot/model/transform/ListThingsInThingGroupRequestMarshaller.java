package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListThingsInThingGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListThingsInThingGroupRequestMarshaller implements Marshaller<Request<ListThingsInThingGroupRequest>, ListThingsInThingGroupRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListThingsInThingGroupRequest> marshall(ListThingsInThingGroupRequest listThingsInThingGroupRequest) {
        if (listThingsInThingGroupRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListThingsInThingGroupRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listThingsInThingGroupRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/thing-groups/{thingGroupName}/things".replace("{thingGroupName}", listThingsInThingGroupRequest.getThingGroupName() == null ? "" : StringUtils.fromString(listThingsInThingGroupRequest.getThingGroupName()));
        if (listThingsInThingGroupRequest.getRecursive() != null) {
            defaultRequest.addParameter("recursive", StringUtils.fromBoolean(listThingsInThingGroupRequest.getRecursive()));
        }
        if (listThingsInThingGroupRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listThingsInThingGroupRequest.getNextToken()));
        }
        if (listThingsInThingGroupRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listThingsInThingGroupRequest.getMaxResults()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
