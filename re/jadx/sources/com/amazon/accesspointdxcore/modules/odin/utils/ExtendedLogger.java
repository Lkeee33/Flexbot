package com.amazon.accesspointdxcore.modules.odin.utils;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.accesspointdx.common.odin.model.OdinMetricEventModel;
import com.amazon.accesspointdxcore.modules.odin.OdinConstants;
import com.amazon.accesspointdxcore.modules.odin.SDKMetricsConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class ExtendedLogger {
    private final MetricsUtil metricsUtil;
    private final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(OdinConstants.DATE_FORMAT);

    @Inject
    public ExtendedLogger(MetricsUtil metricsUtil) {
        this.metricsUtil = metricsUtil;
    }

    private String getPrefix(String str) {
        return this.simpleDateFormat.format(new Date()) + "[" + str + "]";
    }

    public void logByMetric(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("logLevel is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("msg is marked non-null but is null");
        }
        String prefix = getPrefix(str);
        int length = 300 - prefix.length();
        while (str2.length() > 0) {
            StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(prefix);
            sbM.append(str2.substring(0, Math.min(length, str2.length())));
            String string = sbM.toString();
            OdinMetricEventModel odinMetricEventModelM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(SDKMetricsConstants.EXTENDED_LOGGER_EVENT_NAME, SDKMetricsConstants.EXTENDED_LOGGER_ACTION_TYPE);
            HashMap map = new HashMap();
            map.put(MetricsConstants.DESCRIPTION, string);
            this.metricsUtil.pushMetrics(odinMetricEventModelM, (Map<String, String>) map, true);
            str2 = str2.substring(Math.min(length, str2.length()));
        }
    }
}
