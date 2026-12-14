package com.amazonaws.services.kinesisfirehose.model.transform;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.services.kinesisfirehose.model.InvalidKMSResourceException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

/* JADX INFO: loaded from: classes18.dex */
public class InvalidKMSResourceExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public InvalidKMSResourceExceptionUnmarshaller() {
        super(InvalidKMSResourceException.class);
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("InvalidKMSResourceException");
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller, com.amazonaws.transform.Unmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        InvalidKMSResourceException invalidKMSResourceException = (InvalidKMSResourceException) super.unmarshall(jsonErrorResponse);
        invalidKMSResourceException.setErrorCode("InvalidKMSResourceException");
        invalidKMSResourceException.setCode(String.valueOf(jsonErrorResponse.get(EzetapConstants.CODE)));
        return invalidKMSResourceException;
    }
}
