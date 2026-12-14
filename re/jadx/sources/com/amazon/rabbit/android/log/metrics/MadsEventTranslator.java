package com.amazon.rabbit.android.log.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazon.switchyard.sdk.core.metrics.SwitchYardMetricEvent;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class MadsEventTranslator {
    private static final Map<String, String> ATTRIBUTES_AND_METRICS_MAPPING;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("success", EventMetrics.SUCCESS.toString());
        builder.put(MadsConstants.DURATION_MS, EventMetrics.DURATION.toString());
        builder.put(MadsConstants.FORCED_UPDATE, EventMetrics.IS_FORCED_UPDATE.toString());
        builder.put(MadsConstants.DEVICE_COMPATIBLE, EventMetrics.IS_DEVICE_COMPATIBLE.toString());
        builder.put(MadsConstants.DOWNLOAD_SIZE_BYTES, EventMetrics.FILE_SIZE_BYTES.toString());
        builder.put(MadsConstants.PATCH_RESULT_CODE, EventAttributes.CODE.toString());
        builder.put("errorMessage", EventAttributes.DESCRIPTION.toString());
        builder.put(MadsConstants.STATE_RESET_REASON, EventAttributes.REASON_CODE.toString());
        builder.put(MadsConstants.DOWNLOAD_TYPE, EventAttributes.DOWNLOAD_TYPE.toString());
        builder.put(MadsConstants.PATCH_INELIGIBILITY_REASON, EventAttributes.PATCH_INELIGIBILITY_REASON.toString());
        builder.put("manifestName", EventAttributes.MANIFEST_NAME.toString());
        builder.put(MadsConstants.BINARY_FILE_NAME, EventAttributes.FILE_NAME.toString());
        builder.put(MadsConstants.NEW_BINARY_VERSION, EventAttributes.NEW_APK_VERSION.toString());
        builder.put(MadsConstants.OLD_BINARY_VERSION, EventAttributes.OLD_APK_VERSION.toString());
        ATTRIBUTES_AND_METRICS_MAPPING = builder.buildOrThrow();
    }

    @Inject
    public MadsEventTranslator() {
    }

    public RabbitMetric madsMetricToRabbitMetric(EventNames eventNames, SwitchYardMetricEvent switchYardMetricEvent) {
        RabbitMetric rabbitMetric = new RabbitMetric(eventNames);
        for (Map.Entry<String, Number> entry : switchYardMetricEvent.getMetrics().entrySet()) {
            Map<String, String> map = ATTRIBUTES_AND_METRICS_MAPPING;
            if (map.containsKey(entry.getKey())) {
                rabbitMetric.addMetric(map.get(entry.getKey()), Double.valueOf(entry.getValue().doubleValue()));
            }
        }
        for (Map.Entry<String, String> entry2 : switchYardMetricEvent.getAttributes().entrySet()) {
            Map<String, String> map2 = ATTRIBUTES_AND_METRICS_MAPPING;
            if (map2.containsKey(entry2.getKey())) {
                rabbitMetric.addAttribute(map2.get(entry2.getKey()), entry2.getValue());
            }
        }
        return rabbitMetric;
    }
}
