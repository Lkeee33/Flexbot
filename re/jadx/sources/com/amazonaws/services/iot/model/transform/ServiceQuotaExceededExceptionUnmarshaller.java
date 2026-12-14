package com.amazonaws.services.iot.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.services.iot.model.ServiceQuotaExceededException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

/* JADX INFO: loaded from: classes18.dex */
public class ServiceQuotaExceededExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public ServiceQuotaExceededExceptionUnmarshaller() {
        super(ServiceQuotaExceededException.class);
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("ServiceQuotaExceededException");
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller, com.amazonaws.transform.Unmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        ServiceQuotaExceededException serviceQuotaExceededException = (ServiceQuotaExceededException) super.unmarshall(jsonErrorResponse);
        serviceQuotaExceededException.setErrorCode("ServiceQuotaExceededException");
        return serviceQuotaExceededException;
    }
}
