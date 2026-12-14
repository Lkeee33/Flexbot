package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DeleteCACertificateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteCACertificateRequestMarshaller implements Marshaller<Request<DeleteCACertificateRequest>, DeleteCACertificateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteCACertificateRequest> marshall(DeleteCACertificateRequest deleteCACertificateRequest) {
        if (deleteCACertificateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteCACertificateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteCACertificateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.DELETE);
        if (!g$$ExternalSyntheticOutline1.m("/cacertificate/{caCertificateId}", "{caCertificateId}", deleteCACertificateRequest.getCertificateId() == null ? "" : StringUtils.fromString(deleteCACertificateRequest.getCertificateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
