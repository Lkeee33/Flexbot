package com.amazonaws.services.cloudwatch.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.cloudwatch.model.MissingRequiredParameterException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes18.dex */
public class MissingRequiredParameterExceptionUnmarshaller extends StandardErrorUnmarshaller {
    public MissingRequiredParameterExceptionUnmarshaller() {
        super(MissingRequiredParameterException.class);
    }

    @Override // com.amazonaws.transform.StandardErrorUnmarshaller, com.amazonaws.transform.Unmarshaller
    public AmazonServiceException unmarshall(Node node) throws Exception {
        String errorCode = parseErrorCode(node);
        if (errorCode == null || !errorCode.equals("MissingParameter")) {
            return null;
        }
        return (MissingRequiredParameterException) super.unmarshall(node);
    }
}
