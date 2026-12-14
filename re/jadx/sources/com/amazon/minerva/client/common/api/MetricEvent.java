package com.amazon.minerva.client.common.api;

import com.amazon.minerva.client.common.internal.MetricEventAdapter;
import com.amazon.minerva.client.common.internal.android.AndroidMetricEventAdapter;
import com.amazon.minerva.client.common.internal.fireos.FireOSMetricEventAdapter;
import com.amazon.minerva.client.common.internal.util.DevicePlatformIdentifierUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes26.dex */
public class MetricEvent {
    private DevicePlatformIdentifierUtil mDevicePlatformIdentifierUtil;
    private MetricEventAdapter mMetricEventDelegate;

    public MetricEvent() {
        this.mDevicePlatformIdentifierUtil = DevicePlatformIdentifierUtil.getInstance();
    }

    public MetricEvent(MetricEventAdapter metricEventAdapter) {
        this.mMetricEventDelegate = metricEventAdapter;
    }

    public MetricEvent(String str, String str2) {
        DevicePlatformIdentifierUtil devicePlatformIdentifierUtil = DevicePlatformIdentifierUtil.getInstance();
        this.mDevicePlatformIdentifierUtil = devicePlatformIdentifierUtil;
        if (devicePlatformIdentifierUtil.isDevicePlatformFireOS()) {
            this.mMetricEventDelegate = new FireOSMetricEventAdapter(str, str2);
        } else {
            this.mMetricEventDelegate = new AndroidMetricEventAdapter(str, str2);
        }
    }

    public MetricEvent(String str, String str2, int i2) {
        DevicePlatformIdentifierUtil devicePlatformIdentifierUtil = DevicePlatformIdentifierUtil.getInstance();
        this.mDevicePlatformIdentifierUtil = devicePlatformIdentifierUtil;
        if (devicePlatformIdentifierUtil.isDevicePlatformFireOS()) {
            this.mMetricEventDelegate = new FireOSMetricEventAdapter(str, str2, i2);
        } else {
            this.mMetricEventDelegate = new AndroidMetricEventAdapter(str, str2, i2);
        }
    }

    public void addBoolean(String str, boolean z2) {
        this.mMetricEventDelegate.addBoolean(str, z2);
    }

    public void addDouble(String str, double d2) {
        this.mMetricEventDelegate.addDouble(str, d2);
    }

    public void addLong(String str, long j2) {
        this.mMetricEventDelegate.addLong(str, j2);
    }

    public void addPredefined(Predefined predefined) {
        this.mMetricEventDelegate.addPredefined(predefined);
    }

    public void addString(String str, String str2) {
        this.mMetricEventDelegate.addString(str, str2);
    }

    public void addTimestamp(String str, Date date) {
        this.mMetricEventDelegate.addTimestamp(str, date);
    }

    public void addTimestamp(String str, Date date, TimeZone timeZone) {
        this.mMetricEventDelegate.addTimestamp(str, date, timeZone);
    }

    public DevicePlatformIdentifierUtil getDevicePlatformIdentifierUtil() {
        return this.mDevicePlatformIdentifierUtil;
    }

    public MetricEventAdapter getMetricEventDelegate() {
        return this.mMetricEventDelegate;
    }

    public String getMetricGroupId() {
        return this.mMetricEventDelegate.getMetricGroupId();
    }

    public String getSchemaId() {
        return this.mMetricEventDelegate.getSchemaId();
    }

    public boolean isLowPrioritySet() {
        return this.mMetricEventDelegate.isLowPrioritySet();
    }

    public void setLowPriority() {
        this.mMetricEventDelegate.setLowPriority();
    }

    public void setMetricEventDelegate(MetricEventAdapter metricEventAdapter) {
        this.mMetricEventDelegate = metricEventAdapter;
    }
}
