package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListJobExecutionsForThingRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListJobExecutionsForThingRequestMarshaller implements Marshaller<Request<ListJobExecutionsForThingRequest>, ListJobExecutionsForThingRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListJobExecutionsForThingRequest> marshall(ListJobExecutionsForThingRequest listJobExecutionsForThingRequest) {
        if (listJobExecutionsForThingRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListJobExecutionsForThingRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listJobExecutionsForThingRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/things/{thingName}/jobs".replace("{thingName}", listJobExecutionsForThingRequest.getThingName() == null ? "" : StringUtils.fromString(listJobExecutionsForThingRequest.getThingName()));
        if (listJobExecutionsForThingRequest.getStatus() != null) {
            defaultRequest.addParameter("status", StringUtils.fromString(listJobExecutionsForThingRequest.getStatus()));
        }
        if (listJobExecutionsForThingRequest.getNamespaceId() != null) {
            defaultRequest.addParameter("namespaceId", StringUtils.fromString(listJobExecutionsForThingRequest.getNamespaceId()));
        }
        if (listJobExecutionsForThingRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listJobExecutionsForThingRequest.getMaxResults()));
        }
        if (listJobExecutionsForThingRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listJobExecutionsForThingRequest.getNextToken()));
        }
        if (listJobExecutionsForThingRequest.getJobId() != null) {
            defaultRequest.addParameter("jobId", StringUtils.fromString(listJobExecutionsForThingRequest.getJobId()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
