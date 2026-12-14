package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.cloudwatch.model.EnableAlarmActionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class EnableAlarmActionsRequestMarshaller implements Marshaller<Request<EnableAlarmActionsRequest>, EnableAlarmActionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<EnableAlarmActionsRequest> marshall(EnableAlarmActionsRequest enableAlarmActionsRequest) {
        if (enableAlarmActionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(EnableAlarmActionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(enableAlarmActionsRequest, "AmazonCloudWatch");
        defaultRequest.addParameter(JsonDocumentFields.ACTION, "EnableAlarmActions");
        defaultRequest.addParameter("Version", "2010-08-01");
        if (enableAlarmActionsRequest.getAlarmNames() != null) {
            int i2 = 1;
            for (String str : enableAlarmActionsRequest.getAlarmNames()) {
                String strM = j$a$$ExternalSyntheticOutline1.m(i2, "AlarmNames.member.");
                if (str != null) {
                    defaultRequest.addParameter(strM, StringUtils.fromString(str));
                }
                i2++;
            }
        }
        return defaultRequest;
    }
}
