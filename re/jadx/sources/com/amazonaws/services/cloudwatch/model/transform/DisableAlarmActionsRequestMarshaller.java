package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.cloudwatch.model.DisableAlarmActionsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DisableAlarmActionsRequestMarshaller implements Marshaller<Request<DisableAlarmActionsRequest>, DisableAlarmActionsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DisableAlarmActionsRequest> marshall(DisableAlarmActionsRequest disableAlarmActionsRequest) {
        if (disableAlarmActionsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DisableAlarmActionsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(disableAlarmActionsRequest, "AmazonCloudWatch");
        defaultRequest.addParameter(JsonDocumentFields.ACTION, "DisableAlarmActions");
        defaultRequest.addParameter("Version", "2010-08-01");
        if (disableAlarmActionsRequest.getAlarmNames() != null) {
            int i2 = 1;
            for (String str : disableAlarmActionsRequest.getAlarmNames()) {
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
