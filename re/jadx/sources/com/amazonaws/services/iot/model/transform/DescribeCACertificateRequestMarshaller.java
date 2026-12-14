package com.amazonaws.services.iot.model.transform;

import a.g$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.DescribeCACertificateRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeCACertificateRequestMarshaller implements Marshaller<Request<DescribeCACertificateRequest>, DescribeCACertificateRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeCACertificateRequest> marshall(DescribeCACertificateRequest describeCACertificateRequest) {
        if (describeCACertificateRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeCACertificateRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeCACertificateRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (!g$$ExternalSyntheticOutline1.m("/cacertificate/{caCertificateId}", "{caCertificateId}", describeCACertificateRequest.getCertificateId() == null ? "" : StringUtils.fromString(describeCACertificateRequest.getCertificateId()), defaultRequest, "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
