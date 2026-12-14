package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListManagedJobTemplatesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListManagedJobTemplatesRequestMarshaller implements Marshaller<Request<ListManagedJobTemplatesRequest>, ListManagedJobTemplatesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListManagedJobTemplatesRequest> marshall(ListManagedJobTemplatesRequest listManagedJobTemplatesRequest) {
        if (listManagedJobTemplatesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListManagedJobTemplatesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listManagedJobTemplatesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listManagedJobTemplatesRequest.getTemplateName() != null) {
            defaultRequest.addParameter("templateName", StringUtils.fromString(listManagedJobTemplatesRequest.getTemplateName()));
        }
        if (listManagedJobTemplatesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listManagedJobTemplatesRequest.getMaxResults()));
        }
        if (listManagedJobTemplatesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listManagedJobTemplatesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/managed-job-templates", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
