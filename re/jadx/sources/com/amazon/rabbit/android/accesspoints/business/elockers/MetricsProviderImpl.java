package com.amazon.rabbit.android.accesspoints.business.elockers;

import com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider;
import com.amazon.accesspointdxcore.model.common.MetricModel;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsProviderImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/MetricsProviderImpl;", "Lcom/amazon/accesspointdxcore/interfaces/providers/MetricsProvider;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "stopId", "", "getStopId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "setStopId$RabbitAndroidAccessPoints_release", "(Ljava/lang/String;)V", "addressId", "getAddressId$RabbitAndroidAccessPoints_release", "setAddressId$RabbitAndroidAccessPoints_release", "pushMetric", "", "metric", "Lcom/amazon/accesspointdxcore/model/common/MetricModel;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MetricsProviderImpl implements MetricsProvider {
    private String addressId;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private String stopId;

    @Inject
    public MetricsProviderImpl(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    /* JADX INFO: renamed from: getAddressId$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    /* JADX INFO: renamed from: getStopId$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    @Override // com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider
    public void pushMetric(MetricModel metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(metric.getName()).addAttribute(EventAttributes.STOP_ID, this.stopId).addAttribute(EventAttributes.ADDRESS_ID, this.addressId);
        Iterator<T> it = metric.getAttributes().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            rabbitMetricAddAttribute.addAttribute((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator<T> it2 = metric.getMetrics().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            rabbitMetricAddAttribute.addMetric((String) entry2.getKey(), (Number) entry2.getValue());
        }
        this.mobileAnalyticsHelper.record(rabbitMetricAddAttribute);
    }

    public final void setAddressId$RabbitAndroidAccessPoints_release(String str) {
        this.addressId = str;
    }

    public final void setStopId$RabbitAndroidAccessPoints_release(String str) {
        this.stopId = str;
    }
}
