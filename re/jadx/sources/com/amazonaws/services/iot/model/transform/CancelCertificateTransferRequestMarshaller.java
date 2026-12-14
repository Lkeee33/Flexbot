package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.CancelCertificateTransferRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class CancelCertificateTransferRequestMarshaller implements Marshaller<Request<CancelCertificateTransferRequest>, CancelCertificateTransferRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<CancelCertificateTransferRequest> marshall(CancelCertificateTransferRequest cancelCertificateTransferRequest) {
        if (cancelCertificateTransferRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(CancelCertificateTransferRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(cancelCertificateTransferRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.PATCH);
        if (!g$$ExternalSyntheticOutline1.m("/cancel-certificate-transfer/{certificateId}", "{certificateId}", cancelCertificateTransferRequest.getCertificateId() == null ? "" : StringUtils.fromString(cancelCertificateTransferRequest.getCertificateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
