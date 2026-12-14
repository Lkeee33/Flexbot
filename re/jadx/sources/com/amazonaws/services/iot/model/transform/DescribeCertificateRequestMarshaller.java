package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeCertificateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeCertificateRequestMarshaller implements Marshaller<Request<DescribeCertificateRequest>, DescribeCertificateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeCertificateRequest> marshall(DescribeCertificateRequest describeCertificateRequest) {
        if (describeCertificateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeCertificateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeCertificateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/certificates/{certificateId}", "{certificateId}", describeCertificateRequest.getCertificateId() == null ? "" : StringUtils.fromString(describeCertificateRequest.getCertificateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
