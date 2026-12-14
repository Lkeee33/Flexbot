package com.amazon.client.metrics.thirdparty;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class MetricsDeviceInfo {
    private final Map<String, String> mDeviceInfo = new HashMap();

    public void addDeviceInfoData(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("device info key cannot be null");
        }
        this.mDeviceInfo.put(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.mDeviceInfo.equals(((MetricsDeviceInfo) obj).mDeviceInfo);
    }

    public String getDeviceInfo(String str) {
        return this.mDeviceInfo.get(str);
    }

    public Map<String, String> getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public int hashCode() {
        return this.mDeviceInfo.hashCode() + 31;
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m("]", this.mDeviceInfo, new StringBuilder("MetricsDeviceInfo [mDeviceInfo="));
    }
}
