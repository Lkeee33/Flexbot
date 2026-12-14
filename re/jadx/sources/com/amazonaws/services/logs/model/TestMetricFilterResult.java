package com.amazonaws.services.logs.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TestMetricFilterResult implements Serializable {
    private List<MetricFilterMatchRecord> matches;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TestMetricFilterResult)) {
            return false;
        }
        TestMetricFilterResult testMetricFilterResult = (TestMetricFilterResult) obj;
        if ((testMetricFilterResult.getMatches() == null) ^ (getMatches() == null)) {
            return false;
        }
        return testMetricFilterResult.getMatches() == null || testMetricFilterResult.getMatches().equals(getMatches());
    }

    public List<MetricFilterMatchRecord> getMatches() {
        return this.matches;
    }

    public int hashCode() {
        return 31 + (getMatches() == null ? 0 : getMatches().hashCode());
    }

    public void setMatches(Collection<MetricFilterMatchRecord> collection) {
        if (collection == null) {
            this.matches = null;
        } else {
            this.matches = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMatches() != null) {
            sb.append("matches: " + getMatches());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TestMetricFilterResult withMatches(Collection<MetricFilterMatchRecord> collection) {
        setMatches(collection);
        return this;
    }

    public TestMetricFilterResult withMatches(MetricFilterMatchRecord... metricFilterMatchRecordArr) {
        if (getMatches() == null) {
            this.matches = new ArrayList(metricFilterMatchRecordArr.length);
        }
        for (MetricFilterMatchRecord metricFilterMatchRecord : metricFilterMatchRecordArr) {
            this.matches.add(metricFilterMatchRecord);
        }
        return this;
    }
}
