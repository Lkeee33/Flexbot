package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListJobExecutionsForJobRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListJobExecutionsForJobRequestMarshaller implements Marshaller<Request<ListJobExecutionsForJobRequest>, ListJobExecutionsForJobRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListJobExecutionsForJobRequest> marshall(ListJobExecutionsForJobRequest listJobExecutionsForJobRequest) {
        if (listJobExecutionsForJobRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListJobExecutionsForJobRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listJobExecutionsForJobRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        String strReplace = "/jobs/{jobId}/things".replace("{jobId}", listJobExecutionsForJobRequest.getJobId() == null ? "" : StringUtils.fromString(listJobExecutionsForJobRequest.getJobId()));
        if (listJobExecutionsForJobRequest.getStatus() != null) {
            defaultRequest.addParameter("status", StringUtils.fromString(listJobExecutionsForJobRequest.getStatus()));
        }
        if (listJobExecutionsForJobRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listJobExecutionsForJobRequest.getMaxResults()));
        }
        if (listJobExecutionsForJobRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listJobExecutionsForJobRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
