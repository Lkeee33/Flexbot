package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListThingPrincipalsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListThingPrincipalsRequestMarshaller implements Marshaller<Request<ListThingPrincipalsRequest>, ListThingPrincipalsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListThingPrincipalsRequest> marshall(ListThingPrincipalsRequest listThingPrincipalsRequest) {
        if (listThingPrincipalsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListThingPrincipalsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listThingPrincipalsRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listThingPrincipalsRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listThingPrincipalsRequest.getNextToken()));
        }
        if (listThingPrincipalsRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listThingPrincipalsRequest.getMaxResults()));
        }
        if (!g$$ExternalSyntheticOutline1.m("/things/{thingName}/principals", "{thingName}", listThingPrincipalsRequest.getThingName() == null ? "" : StringUtils.fromString(listThingPrincipalsRequest.getThingName()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
