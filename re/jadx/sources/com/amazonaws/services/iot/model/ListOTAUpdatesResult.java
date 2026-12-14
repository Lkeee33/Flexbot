package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListOTAUpdatesResult implements Serializable {
    private String nextToken;
    private List<OTAUpdateSummary> otaUpdates;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListOTAUpdatesResult)) {
            return false;
        }
        ListOTAUpdatesResult listOTAUpdatesResult = (ListOTAUpdatesResult) obj;
        if ((listOTAUpdatesResult.getOtaUpdates() == null) ^ (getOtaUpdates() == null)) {
            return false;
        }
        if (listOTAUpdatesResult.getOtaUpdates() != null && !listOTAUpdatesResult.getOtaUpdates().equals(getOtaUpdates())) {
            return false;
        }
        if ((listOTAUpdatesResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listOTAUpdatesResult.getNextToken() == null || listOTAUpdatesResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<OTAUpdateSummary> getOtaUpdates() {
        return this.otaUpdates;
    }

    public int hashCode() {
        return (((getOtaUpdates() == null ? 0 : getOtaUpdates().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setOtaUpdates(Collection<OTAUpdateSummary> collection) {
        if (collection == null) {
            this.otaUpdates = null;
        } else {
            this.otaUpdates = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getOtaUpdates() != null) {
            sb.append("otaUpdates: " + getOtaUpdates() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListOTAUpdatesResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListOTAUpdatesResult withOtaUpdates(Collection<OTAUpdateSummary> collection) {
        setOtaUpdates(collection);
        return this;
    }

    public ListOTAUpdatesResult withOtaUpdates(OTAUpdateSummary... oTAUpdateSummaryArr) {
        if (getOtaUpdates() == null) {
            this.otaUpdates = new ArrayList(oTAUpdateSummaryArr.length);
        }
        for (OTAUpdateSummary oTAUpdateSummary : oTAUpdateSummaryArr) {
            this.otaUpdates.add(oTAUpdateSummary);
        }
        return this;
    }
}
