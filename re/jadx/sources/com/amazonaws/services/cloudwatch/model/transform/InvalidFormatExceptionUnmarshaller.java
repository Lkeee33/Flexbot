package com.amazonaws.services.cloudwatch.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.cloudwatch.model.InvalidFormatException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes18.dex */
public class InvalidFormatExceptionUnmarshaller extends StandardErrorUnmarshaller {
    public InvalidFormatExceptionUnmarshaller() {
        super(InvalidFormatException.class);
    }

    @Override // com.amazonaws.transform.StandardErrorUnmarshaller, com.amazonaws.transform.Unmarshaller
    public AmazonServiceException unmarshall(Node node) throws Exception {
        String errorCode = parseErrorCode(node);
        if (errorCode == null || !errorCode.equals("InvalidFormat")) {
            return null;
        }
        return (InvalidFormatException) super.unmarshall(node);
    }
}
