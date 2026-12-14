package com.amazonaws.services.iot.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class JobExecutionStatusDetails implements Serializable {
    private Map<String, String> detailsMap;

    public JobExecutionStatusDetails adddetailsMapEntry(String str, String str2) {
        if (this.detailsMap == null) {
            this.detailsMap = new HashMap();
        }
        if (this.detailsMap.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.detailsMap.put(str, str2);
        return this;
    }

    public JobExecutionStatusDetails cleardetailsMapEntries() {
        this.detailsMap = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof JobExecutionStatusDetails)) {
            return false;
        }
        JobExecutionStatusDetails jobExecutionStatusDetails = (JobExecutionStatusDetails) obj;
        if ((jobExecutionStatusDetails.getDetailsMap() == null) ^ (getDetailsMap() == null)) {
            return false;
        }
        return jobExecutionStatusDetails.getDetailsMap() == null || jobExecutionStatusDetails.getDetailsMap().equals(getDetailsMap());
    }

    public Map<String, String> getDetailsMap() {
        return this.detailsMap;
    }

    public int hashCode() {
        return 31 + (getDetailsMap() == null ? 0 : getDetailsMap().hashCode());
    }

    public void setDetailsMap(Map<String, String> map) {
        this.detailsMap = map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDetailsMap() != null) {
            sb.append("detailsMap: " + getDetailsMap());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public JobExecutionStatusDetails withDetailsMap(Map<String, String> map) {
        this.detailsMap = map;
        return this;
    }
}
