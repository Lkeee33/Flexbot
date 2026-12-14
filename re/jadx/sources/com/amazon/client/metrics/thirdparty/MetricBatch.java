package com.amazon.client.metrics.thirdparty;

import com.amazon.client.metrics.thirdparty.codec.EncodedMetricEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class MetricBatch {
    private long mBatchSizeInBytes;
    private boolean mContainsUserMetrics;
    private String mDeviceSerialNumber;
    private String mDeviceType;
    private final List<EncodedMetricEntry> mSerializedMetricEntryList = new ArrayList();
    private final Map<String, String> mDeviceInfoMap = new HashMap();

    public MetricBatch() {
    }

    public MetricBatch(Map<String, String> map) {
        putMetricsDeviceInfo(map);
    }

    public synchronized void addEntry(EncodedMetricEntry encodedMetricEntry) {
        this.mSerializedMetricEntryList.add(encodedMetricEntry);
        this.mBatchSizeInBytes += (long) encodedMetricEntry.getEncodedSize();
    }

    public synchronized boolean containsUserMetrics() {
        return this.mContainsUserMetrics;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetricBatch metricBatch = (MetricBatch) obj;
        if (getMetricEntryCount() != metricBatch.getMetricEntryCount()) {
            return false;
        }
        for (int i2 = 0; i2 < getMetricEntryCount(); i2++) {
            if (!getMetricEntry(i2).equals(metricBatch.getMetricEntry(i2))) {
                return false;
            }
        }
        return true;
    }

    public synchronized long getBatchSizeInBytes() {
        return this.mBatchSizeInBytes;
    }

    public Map<String, String> getDeviceInfoMap() {
        return this.mDeviceInfoMap;
    }

    public String getDeviceSerialNumber() {
        return this.mDeviceSerialNumber;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public synchronized EncodedMetricEntry getMetricEntry(int i2) {
        return this.mSerializedMetricEntryList.get(i2);
    }

    public synchronized int getMetricEntryCount() {
        return this.mSerializedMetricEntryList.size();
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i2 = 0; i2 < getMetricEntryCount(); i2++) {
            iHashCode = (iHashCode * 31) + getMetricEntry(i2).hashCode();
        }
        return iHashCode;
    }

    public void putMetricsDeviceInfo(Map<String, String> map) {
        if (map == null) {
            throw new IllegalArgumentException("Device Info Map is null");
        }
        this.mDeviceInfoMap.putAll(map);
        this.mDeviceSerialNumber = this.mDeviceInfoMap.remove("deviceId");
        this.mDeviceType = this.mDeviceInfoMap.remove("deviceType");
        String str = this.mDeviceSerialNumber;
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("Device Info Map missing device ID");
        }
    }

    public synchronized void setContainsUserMetrics(boolean z2) {
        this.mContainsUserMetrics = z2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDeviceSerialNumber);
        sb.append("\n");
        sb.append(this.mDeviceType);
        sb.append("\n");
        sb.append(this.mDeviceInfoMap.toString());
        sb.append("\n");
        sb.append(this.mBatchSizeInBytes);
        sb.append("\n");
        for (int i2 = 0; i2 < this.mSerializedMetricEntryList.size(); i2++) {
            sb.append(this.mSerializedMetricEntryList.get(i2).toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
