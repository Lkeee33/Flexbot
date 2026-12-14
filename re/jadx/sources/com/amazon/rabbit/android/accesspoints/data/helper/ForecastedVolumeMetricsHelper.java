package com.amazon.rabbit.android.accesspoints.data.helper;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForecastedVolumeMetricsHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/helper/ForecastedVolumeMetricsHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "record", "", "count", "", "dataPath", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "Companion", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForecastedVolumeMetricsHelper {
    public static final String CODE_FAILURE = "BULK_PICKUP_FORECASTED_VOLUME_FAILURE";
    public static final String CODE_SUCCESS = "BULK_PICKUP_FORECASTED_VOLUME_SUCCESS";
    public static final String DATA_PATH_TR_DOC = "TR_DOC";
    public static final String DATA_PATH_WC = "WC";
    public static final String SERVICE_NAME = "BULK_PICKUP_FORECASTED_VOLUME";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public ForecastedVolumeMetricsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void record(Integer count, String dataPath) {
        Intrinsics.checkNotNullParameter(dataPath, "dataPath");
        if (count != null) {
            MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
            RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
            rabbitMetric.addAttribute(EventAttributes.CODE, CODE_SUCCESS);
            rabbitMetric.addAttribute(EventAttributes.SERVICE_NAME, SERVICE_NAME);
            rabbitMetric.addMetric(EventMetrics.SUCCESS, (Number) 1);
            mobileAnalyticsHelper.record(rabbitMetric);
            return;
        }
        MobileAnalyticsHelper mobileAnalyticsHelper2 = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric2 = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
        rabbitMetric2.addAttribute(EventAttributes.CODE, CODE_FAILURE);
        rabbitMetric2.addAttribute(EventAttributes.ERROR_TYPE, dataPath + "_FAILURE");
        rabbitMetric2.addAttribute(EventAttributes.SERVICE_NAME, SERVICE_NAME);
        rabbitMetric2.addMetric(EventMetrics.SUCCESS, (Number) 1);
        mobileAnalyticsHelper2.record(rabbitMetric2);
    }
}
