package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.accesspointdx.common.interfaces.MetricsProvider;
import com.amazon.accesspointdx.common.interfaces.model.MetricModel;
import com.amazon.accesspointdx.common.odin.model.OdinMetricEventModel;
import com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinMetricsProvider;
import com.amazon.accesspointdxcore.modules.odin.OdinConfig;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class MetricsUtil {
    private String accessPointId = null;
    private final MetricsProvider metricsProvider;

    @Inject
    public MetricsUtil(@Named(OdinMetricsProvider.NAME) MetricsProvider metricsProvider) {
        this.metricsProvider = metricsProvider;
    }

    private Map<String, String> getDefaultMetricsAttributes() {
        HashMap map = new HashMap();
        String str = this.accessPointId;
        if (str != null) {
            map.put(MetricsConstants.ATTR_APID, str);
        }
        map.put("version", OdinConfig.SDK_VERSION);
        map.put(MetricsConstants.ATTR_SDK, OdinConfig.ODIN);
        return map;
    }

    private Map<String, Double> getMetrics(double d2) {
        HashMap map = new HashMap();
        map.put("item_count", Double.valueOf(d2));
        return map;
    }

    private Map<String, Double> getMetrics(double d2, boolean z2) {
        HashMap map = new HashMap();
        if (z2) {
            map.put("success", Double.valueOf(1.0d));
        } else {
            map.put("success", Double.valueOf(0.0d));
        }
        map.put("duration", Double.valueOf(System.currentTimeMillis() - d2));
        return map;
    }

    private Map<String, Double> getMetrics(double d2, boolean z2, double d3) {
        HashMap map = new HashMap();
        if (z2) {
            map.put("success", Double.valueOf(1.0d));
        } else {
            map.put("success", Double.valueOf(0.0d));
        }
        map.put("duration", Double.valueOf(System.currentTimeMillis() - d2));
        map.put("item_count", Double.valueOf(d3));
        return map;
    }

    private Map<String, Double> getMetrics(Boolean bool) {
        HashMap map = new HashMap();
        if (bool.booleanValue()) {
            map.put("success", Double.valueOf(1.0d));
            return map;
        }
        map.put("success", Double.valueOf(0.0d));
        return map;
    }

    private Map<String, Double> getMetrics(boolean z2, double d2) {
        HashMap map = new HashMap();
        if (z2) {
            map.put("success", Double.valueOf(1.0d));
        } else {
            map.put("success", Double.valueOf(0.0d));
        }
        map.put("item_count", Double.valueOf(d2));
        return map;
    }

    private void pushMetricsI(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, Map<String, Double> map2) {
        Map<String, String> defaultMetricsAttributes = getDefaultMetricsAttributes();
        if (map != null) {
            defaultMetricsAttributes.putAll(map);
        }
        String eventName = odinMetricEventModel.getEventName();
        defaultMetricsAttributes.put("action_type", "ODIN_" + odinMetricEventModel.getActionType());
        this.metricsProvider.pushMetric(new MetricModel(eventName, defaultMetricsAttributes, map2));
    }

    public String getAccessPointId() {
        return this.accessPointId;
    }

    public void pushMetric(OdinMetricEventModel odinMetricEventModel, long j2, boolean z2, long j3) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(j2, z2, j3));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, long j2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(j2));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, long j2, boolean z2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(j2, z2));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, long j2, boolean z2, long j3) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("metricEventModel is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(j2, z2, j3));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, long j2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricsAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(j2));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, long j2, boolean z2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("metricEventModel is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(j2, z2));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, long j2, boolean z2, long j3) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("metricEventModel is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(j2, z2, j3));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, boolean z2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricsAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(Boolean.valueOf(z2)));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, boolean z2, long j2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("metricEventModel is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(z2, j2));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, boolean z2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(Boolean.valueOf(z2)));
    }

    public void setAccessPointId(String str) {
        this.accessPointId = str;
    }
}
