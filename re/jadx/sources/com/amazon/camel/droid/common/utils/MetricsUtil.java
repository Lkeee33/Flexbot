package com.amazon.camel.droid.common.utils;

import com.amazon.accesspointdx.common.interfaces.MetricsProvider;
import com.amazon.accesspointdx.common.interfaces.model.MetricModel;
import com.amazon.accesspointdx.common.odin.constants.OdinMetricsConstants;
import com.amazon.accesspointdx.common.odin.model.OdinMetricEventModel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class MetricsUtil {
    private static final Object LOCK = new Object();
    private static MetricsUtil instance;
    private MetricsProvider metricsProvider;

    private MetricsUtil(MetricsProvider metricsProvider) {
        this.metricsProvider = metricsProvider;
    }

    private Map<String, String> getDefaultMetricsAttributes() {
        return new HashMap();
    }

    public static MetricsUtil getInstance() {
        return instance;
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
        map.put("item_count", Double.valueOf(d2));
        if (z2) {
            map.put("success", Double.valueOf(1.0d));
            return map;
        }
        map.put("success", Double.valueOf(0.0d));
        return map;
    }

    public static void init(MetricsProvider metricsProvider) {
        if (metricsProvider == null) {
            throw new NullPointerException("metricsProvider is marked non-null but is null");
        }
        if (instance == null) {
            synchronized (LOCK) {
                try {
                    if (instance == null) {
                        instance = new MetricsUtil(metricsProvider);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void pushMetricsI(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, Map<String, Double> map2) {
        Map<String, String> defaultMetricsAttributes = getDefaultMetricsAttributes();
        if (map != null) {
            defaultMetricsAttributes.putAll(map);
        }
        String eventName = odinMetricEventModel.getEventName();
        defaultMetricsAttributes.put("action_type", OdinMetricsConstants.ODIN_BLE_ACTION_TYPE_PREFIX + odinMetricEventModel.getActionType());
        this.metricsProvider.pushMetric(new MetricModel(eventName, defaultMetricsAttributes, map2));
    }

    public void pushMetric(OdinMetricEventModel odinMetricEventModel, long j2, boolean z2, long j3) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(j2, z2, j3));
    }

    public void pushMetric(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, boolean z2, long j2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(z2, j2));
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

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Boolean bool) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        if (bool == null) {
            throw new NullPointerException("success is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(bool));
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

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, Map<String, String> map, Boolean bool) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("metricsAttributes is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, map, getMetrics(bool));
    }

    public void pushMetrics(OdinMetricEventModel odinMetricEventModel, boolean z2, long j2) {
        if (odinMetricEventModel == null) {
            throw new NullPointerException("operation is marked non-null but is null");
        }
        pushMetricsI(odinMetricEventModel, null, getMetrics(z2, j2));
    }
}
