package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.GetBehaviorModelTrainingSummariesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class GetBehaviorModelTrainingSummariesRequestMarshaller implements Marshaller<Request<GetBehaviorModelTrainingSummariesRequest>, GetBehaviorModelTrainingSummariesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetBehaviorModelTrainingSummariesRequest> marshall(GetBehaviorModelTrainingSummariesRequest getBehaviorModelTrainingSummariesRequest) {
        if (getBehaviorModelTrainingSummariesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetBehaviorModelTrainingSummariesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getBehaviorModelTrainingSummariesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (getBehaviorModelTrainingSummariesRequest.getSecurityProfileName() != null) {
            defaultRequest.addParameter("securityProfileName", StringUtils.fromString(getBehaviorModelTrainingSummariesRequest.getSecurityProfileName()));
        }
        if (getBehaviorModelTrainingSummariesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(getBehaviorModelTrainingSummariesRequest.getMaxResults()));
        }
        if (getBehaviorModelTrainingSummariesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(getBehaviorModelTrainingSummariesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/behavior-model-training/summaries", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
