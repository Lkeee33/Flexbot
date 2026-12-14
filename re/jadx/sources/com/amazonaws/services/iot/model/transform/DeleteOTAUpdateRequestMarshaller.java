package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteOTAUpdateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteOTAUpdateRequestMarshaller implements Marshaller<Request<DeleteOTAUpdateRequest>, DeleteOTAUpdateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteOTAUpdateRequest> marshall(DeleteOTAUpdateRequest deleteOTAUpdateRequest) {
        if (deleteOTAUpdateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteOTAUpdateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteOTAUpdateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        String strReplace = "/otaUpdates/{otaUpdateId}".replace("{otaUpdateId}", deleteOTAUpdateRequest.getOtaUpdateId() == null ? "" : StringUtils.fromString(deleteOTAUpdateRequest.getOtaUpdateId()));
        if (deleteOTAUpdateRequest.getDeleteStream() != null) {
            defaultRequest.addParameter("deleteStream", StringUtils.fromBoolean(deleteOTAUpdateRequest.getDeleteStream()));
        }
        if (deleteOTAUpdateRequest.getForceDeleteAWSJob() != null) {
            defaultRequest.addParameter("forceDeleteAWSJob", StringUtils.fromBoolean(deleteOTAUpdateRequest.getForceDeleteAWSJob()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, strReplace, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
