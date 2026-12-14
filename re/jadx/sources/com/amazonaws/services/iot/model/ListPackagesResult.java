package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackagesResult implements Serializable {
    private String nextToken;
    private List<PackageSummary> packageSummaries;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListPackagesResult)) {
            return false;
        }
        ListPackagesResult listPackagesResult = (ListPackagesResult) obj;
        if ((listPackagesResult.getPackageSummaries() == null) ^ (getPackageSummaries() == null)) {
            return false;
        }
        if (listPackagesResult.getPackageSummaries() != null && !listPackagesResult.getPackageSummaries().equals(getPackageSummaries())) {
            return false;
        }
        if ((listPackagesResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listPackagesResult.getNextToken() == null || listPackagesResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<PackageSummary> getPackageSummaries() {
        return this.packageSummaries;
    }

    public int hashCode() {
        return (((getPackageSummaries() == null ? 0 : getPackageSummaries().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setPackageSummaries(Collection<PackageSummary> collection) {
        if (collection == null) {
            this.packageSummaries = null;
        } else {
            this.packageSummaries = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageSummaries() != null) {
            sb.append("packageSummaries: " + getPackageSummaries() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListPackagesResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListPackagesResult withPackageSummaries(Collection<PackageSummary> collection) {
        setPackageSummaries(collection);
        return this;
    }

    public ListPackagesResult withPackageSummaries(PackageSummary... packageSummaryArr) {
        if (getPackageSummaries() == null) {
            this.packageSummaries = new ArrayList(packageSummaryArr.length);
        }
        for (PackageSummary packageSummary : packageSummaryArr) {
            this.packageSummaries.add(packageSummary);
        }
        return this;
    }
}
