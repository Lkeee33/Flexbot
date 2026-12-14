package com.amazonaws.services.logs.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class MetricFilterMatchRecord implements Serializable {
    private String eventMessage;
    private Long eventNumber;
    private Map<String, String> extractedValues;

    public MetricFilterMatchRecord addextractedValuesEntry(String str, String str2) {
        if (this.extractedValues == null) {
            this.extractedValues = new HashMap();
        }
        if (this.extractedValues.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.extractedValues.put(str, str2);
        return this;
    }

    public MetricFilterMatchRecord clearextractedValuesEntries() {
        this.extractedValues = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MetricFilterMatchRecord)) {
            return false;
        }
        MetricFilterMatchRecord metricFilterMatchRecord = (MetricFilterMatchRecord) obj;
        if ((metricFilterMatchRecord.getEventNumber() == null) ^ (getEventNumber() == null)) {
            return false;
        }
        if (metricFilterMatchRecord.getEventNumber() != null && !metricFilterMatchRecord.getEventNumber().equals(getEventNumber())) {
            return false;
        }
        if ((metricFilterMatchRecord.getEventMessage() == null) ^ (getEventMessage() == null)) {
            return false;
        }
        if (metricFilterMatchRecord.getEventMessage() != null && !metricFilterMatchRecord.getEventMessage().equals(getEventMessage())) {
            return false;
        }
        if ((metricFilterMatchRecord.getExtractedValues() == null) ^ (getExtractedValues() == null)) {
            return false;
        }
        return metricFilterMatchRecord.getExtractedValues() == null || metricFilterMatchRecord.getExtractedValues().equals(getExtractedValues());
    }

    public String getEventMessage() {
        return this.eventMessage;
    }

    public Long getEventNumber() {
        return this.eventNumber;
    }

    public Map<String, String> getExtractedValues() {
        return this.extractedValues;
    }

    public int hashCode() {
        return (((((getEventNumber() == null ? 0 : getEventNumber().hashCode()) + 31) * 31) + (getEventMessage() == null ? 0 : getEventMessage().hashCode())) * 31) + (getExtractedValues() != null ? getExtractedValues().hashCode() : 0);
    }

    public void setEventMessage(String str) {
        this.eventMessage = str;
    }

    public void setEventNumber(Long l2) {
        this.eventNumber = l2;
    }

    public void setExtractedValues(Map<String, String> map) {
        this.extractedValues = map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getEventNumber() != null) {
            sb.append("eventNumber: " + getEventNumber() + ",");
        }
        if (getEventMessage() != null) {
            sb.append("eventMessage: " + getEventMessage() + ",");
        }
        if (getExtractedValues() != null) {
            sb.append("extractedValues: " + getExtractedValues());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public MetricFilterMatchRecord withEventMessage(String str) {
        this.eventMessage = str;
        return this;
    }

    public MetricFilterMatchRecord withEventNumber(Long l2) {
        this.eventNumber = l2;
        return this;
    }

    public MetricFilterMatchRecord withExtractedValues(Map<String, String> map) {
        this.extractedValues = map;
        return this;
    }
}
