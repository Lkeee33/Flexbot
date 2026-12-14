package com.amazon.minerva.client.thirdparty.kpi;

import android.util.Log;
import com.amazon.ion.IonException;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationHelper;
import com.amazon.minerva.client.thirdparty.metric.IonMetricEvent;
import com.amazon.minerva.client.thirdparty.serializer.MetricBatchSerializer;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes26.dex */
public class ServiceKPIReporter extends AbstractKPIReporter {
    private static final String TAG = "StorageManager";
    private final MetricBatchSerializer mMetricBatchSerializer;
    private final MetricsConfigurationHelper mMetricsConfigurationHelper;

    public ServiceKPIReporter(MetricsConfigurationHelper metricsConfigurationHelper) {
        this.mMetricsConfigurationHelper = metricsConfigurationHelper;
        this.mMetricBatchSerializer = metricsConfigurationHelper.getUploadConfiguration().createMetricBatchSerializer();
    }

    public void report(KPIMetric kPIMetric, byte[] bArr) {
        try {
            Iterator<IonMetricEvent> it = this.mMetricBatchSerializer.deserialize(bArr).iterator();
            while (it.hasNext()) {
                report(kPIMetric.getMetricName(), it.next().getMetricGroupId().stringValue(), 1L);
            }
        } catch (IonException | IOException e2) {
            Log.e(TAG, "Error happens when converting Ion Binary to list of IonMetricEvent.", e2);
        }
    }

    @Override // com.amazon.minerva.client.thirdparty.kpi.AbstractKPIReporter
    public void shutdown() {
    }
}
