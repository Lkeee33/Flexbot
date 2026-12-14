package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetStatisticsResult implements Serializable {
    private Statistics statistics;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetStatisticsResult)) {
            return false;
        }
        GetStatisticsResult getStatisticsResult = (GetStatisticsResult) obj;
        if ((getStatisticsResult.getStatistics() == null) ^ (getStatistics() == null)) {
            return false;
        }
        return getStatisticsResult.getStatistics() == null || getStatisticsResult.getStatistics().equals(getStatistics());
    }

    public Statistics getStatistics() {
        return this.statistics;
    }

    public int hashCode() {
        return 31 + (getStatistics() == null ? 0 : getStatistics().hashCode());
    }

    public void setStatistics(Statistics statistics) {
        this.statistics = statistics;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getStatistics() != null) {
            sb.append("statistics: " + getStatistics());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetStatisticsResult withStatistics(Statistics statistics) {
        this.statistics = statistics;
        return this;
    }
}
