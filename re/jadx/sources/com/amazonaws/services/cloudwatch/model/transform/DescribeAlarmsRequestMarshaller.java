package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.cloudwatch.model.DescribeAlarmsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAlarmsRequestMarshaller implements Marshaller<Request<DescribeAlarmsRequest>, DescribeAlarmsRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<DescribeAlarmsRequest> marshall(DescribeAlarmsRequest describeAlarmsRequest) {
        if (describeAlarmsRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeAlarmsRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(describeAlarmsRequest, "AmazonCloudWatch");
        defaultRequest.addParameter(JsonDocumentFields.ACTION, "DescribeAlarms");
        defaultRequest.addParameter("Version", "2010-08-01");
        if (describeAlarmsRequest.getAlarmNames() != null) {
            int i2 = 1;
            for (String str : describeAlarmsRequest.getAlarmNames()) {
                String strM = j$a$$ExternalSyntheticOutline1.m(i2, "AlarmNames.member.");
                if (str != null) {
                    defaultRequest.addParameter(strM, StringUtils.fromString(str));
                }
                i2++;
            }
        }
        if (describeAlarmsRequest.getAlarmNamePrefix() != null) {
            defaultRequest.addParameter("AlarmNamePrefix", StringUtils.fromString(describeAlarmsRequest.getAlarmNamePrefix()));
        }
        if (describeAlarmsRequest.getStateValue() != null) {
            defaultRequest.addParameter("StateValue", StringUtils.fromString(describeAlarmsRequest.getStateValue()));
        }
        if (describeAlarmsRequest.getActionPrefix() != null) {
            defaultRequest.addParameter("ActionPrefix", StringUtils.fromString(describeAlarmsRequest.getActionPrefix()));
        }
        if (describeAlarmsRequest.getMaxRecords() != null) {
            defaultRequest.addParameter("MaxRecords", StringUtils.fromInteger(describeAlarmsRequest.getMaxRecords()));
        }
        if (describeAlarmsRequest.getNextToken() != null) {
            defaultRequest.addParameter("NextToken", StringUtils.fromString(describeAlarmsRequest.getNextToken()));
        }
        return defaultRequest;
    }
}
