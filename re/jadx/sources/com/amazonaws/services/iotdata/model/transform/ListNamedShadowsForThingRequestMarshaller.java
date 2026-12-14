package com.amazonaws.services.iotdata.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iotdata.model.ListNamedShadowsForThingRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListNamedShadowsForThingRequestMarshaller implements Marshaller<Request<ListNamedShadowsForThingRequest>, ListNamedShadowsForThingRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListNamedShadowsForThingRequest> marshall(ListNamedShadowsForThingRequest listNamedShadowsForThingRequest) {
        if (listNamedShadowsForThingRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListNamedShadowsForThingRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listNamedShadowsForThingRequest, "AWSIotData");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/api/things/shadow/ListNamedShadowsForThing/{thingName}".replace("{thingName}", listNamedShadowsForThingRequest.getThingName() == null ? "" : StringUtils.fromString(listNamedShadowsForThingRequest.getThingName()));
        if (listNamedShadowsForThingRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listNamedShadowsForThingRequest.getNextToken()));
        }
        if (listNamedShadowsForThingRequest.getPageSize() != null) {
            defaultRequest.addParameter("pageSize", StringUtils.fromInteger(listNamedShadowsForThingRequest.getPageSize()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
