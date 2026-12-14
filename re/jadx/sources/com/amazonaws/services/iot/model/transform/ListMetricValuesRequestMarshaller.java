package com.amazonaws.services.iot.model.transform;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.ListMetricValuesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListMetricValuesRequestMarshaller implements Marshaller<Request<ListMetricValuesRequest>, ListMetricValuesRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<ListMetricValuesRequest> marshall(ListMetricValuesRequest listMetricValuesRequest) {
        if (listMetricValuesRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(ListMetricValuesRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(listMetricValuesRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.GET);
        if (listMetricValuesRequest.getThingName() != null) {
            defaultRequest.addParameter("thingName", StringUtils.fromString(listMetricValuesRequest.getThingName()));
        }
        if (listMetricValuesRequest.getMetricName() != null) {
            defaultRequest.addParameter("metricName", StringUtils.fromString(listMetricValuesRequest.getMetricName()));
        }
        if (listMetricValuesRequest.getDimensionName() != null) {
            defaultRequest.addParameter("dimensionName", StringUtils.fromString(listMetricValuesRequest.getDimensionName()));
        }
        if (listMetricValuesRequest.getDimensionValueOperator() != null) {
            defaultRequest.addParameter("dimensionValueOperator", StringUtils.fromString(listMetricValuesRequest.getDimensionValueOperator()));
        }
        if (listMetricValuesRequest.getStartTime() != null) {
            defaultRequest.addParameter(Extras.INSTANT_OFFER_START_TIME, StringUtils.fromDate(listMetricValuesRequest.getStartTime()));
        }
        if (listMetricValuesRequest.getEndTime() != null) {
            defaultRequest.addParameter("endTime", StringUtils.fromDate(listMetricValuesRequest.getEndTime()));
        }
        if (listMetricValuesRequest.getMaxResults() != null) {
            defaultRequest.addParameter("maxResults", StringUtils.fromInteger(listMetricValuesRequest.getMaxResults()));
        }
        if (listMetricValuesRequest.getNextToken() != null) {
            defaultRequest.addParameter(LazyTypeDeserializersKt.NEXT_TOKEN_KEY, StringUtils.fromString(listMetricValuesRequest.getNextToken()));
        }
        if (!C0742g$$ExternalSyntheticOutline0.m(defaultRequest, "/metric-values", "Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
