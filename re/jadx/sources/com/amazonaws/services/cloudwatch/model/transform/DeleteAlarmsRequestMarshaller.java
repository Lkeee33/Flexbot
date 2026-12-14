package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.cloudwatch.model.DeleteAlarmsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteAlarmsRequestMarshaller implements Marshaller<Request<DeleteAlarmsRequest>, DeleteAlarmsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DeleteAlarmsRequest> marshall(DeleteAlarmsRequest deleteAlarmsRequest) {
        if (deleteAlarmsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteAlarmsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(deleteAlarmsRequest, "AmazonCloudWatch");
        defaultRequest.addParameter(JsonDocumentFields.ACTION, "DeleteAlarms");
        defaultRequest.addParameter("Version", "2010-08-01");
        if (deleteAlarmsRequest.getAlarmNames() != null) {
            int i2 = 1;
            for (String str : deleteAlarmsRequest.getAlarmNames()) {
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
