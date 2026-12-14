package com.amazon.client.metrics.thirdparty;

import a.c$$ExternalSyntheticOutline0;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class MetricEntry {
    private final List<DataPoint> mDatapoints;
    private final String mProgram;
    private final String mSource;
    private final long mTimestamp;

    public MetricEntry(long j2, String str, String str2, List<DataPoint> list) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("program cannot be empty or null");
        }
        if (str2 == null || str2.isEmpty()) {
            throw new IllegalArgumentException("source cannot be empty or null");
        }
        if (list == null) {
            throw new IllegalArgumentException("data points cannot be null");
        }
        this.mTimestamp = j2;
        this.mProgram = str;
        this.mSource = str2;
        this.mDatapoints = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetricEntry metricEntry = (MetricEntry) obj;
        return this.mDatapoints.equals(metricEntry.mDatapoints) && this.mProgram.equals(metricEntry.mProgram) && this.mSource.equals(metricEntry.mSource) && this.mTimestamp == metricEntry.mTimestamp;
    }

    public List<DataPoint> getDatapoints() {
        return this.mDatapoints;
    }

    public String getProgram() {
        return this.mProgram;
    }

    public String getSource() {
        return this.mSource;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.mDatapoints.hashCode() + 31) * 31, 31, this.mProgram), 31, this.mSource);
        long j2 = this.mTimestamp;
        return iM + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mTimestamp);
        sb.append(" ");
        sb.append(this.mProgram);
        sb.append(" ");
        sb.append(this.mSource);
        sb.append(" ");
        for (int i2 = 0; i2 < this.mDatapoints.size(); i2++) {
            sb.append(this.mDatapoints.get(i2).toString());
        }
        return sb.toString();
    }
}
