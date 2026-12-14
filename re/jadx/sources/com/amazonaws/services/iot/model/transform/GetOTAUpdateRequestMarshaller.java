package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.GetOTAUpdateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class GetOTAUpdateRequestMarshaller implements Marshaller<Request<GetOTAUpdateRequest>, GetOTAUpdateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<GetOTAUpdateRequest> marshall(GetOTAUpdateRequest getOTAUpdateRequest) {
        if (getOTAUpdateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(GetOTAUpdateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(getOTAUpdateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/otaUpdates/{otaUpdateId}", "{otaUpdateId}", getOTAUpdateRequest.getOtaUpdateId() == null ? "" : StringUtils.fromString(getOTAUpdateRequest.getOtaUpdateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
