package com.amazon.minerva.client.thirdparty.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes26.dex */
public class AggregatedDouble {
    private List<Double> mCounts;
    private List<Double> mValues;

    public AggregatedDouble(List<Double> list, List<Double> list2) {
        Objects.requireNonNull(list, "Values array cannot be null");
        Objects.requireNonNull(list2, "Counts array cannot be null");
        if (list.isEmpty() || list2.isEmpty()) {
            throw new IllegalArgumentException("Values and Counts cannot be empty!");
        }
        if (list.size() != list2.size()) {
            throw new IllegalArgumentException("Values and Counts must be the same length");
        }
        this.mValues = list;
        this.mCounts = list2;
    }

    public static AggregatedDouble parseAggregatedDouble(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String[] strArrSplit = str.split(";");
        for (String str2 : strArrSplit[0].split(":")[1].split(",")) {
            arrayList.add(Double.valueOf(Double.parseDouble(str2)));
        }
        for (String str3 : strArrSplit[1].split(":")[1].split(",")) {
            arrayList2.add(Double.valueOf(Double.parseDouble(str3)));
        }
        return new AggregatedDouble(arrayList, arrayList2);
    }

    public List<Double> getCounts() {
        return this.mCounts;
    }

    public int getSizeInBytes() {
        return (this.mCounts.size() - 1) + (this.mValues.size() - 1) + 1 + (this.mCounts.size() * 8) + (this.mValues.size() * 8) + 20;
    }

    public List<Double> getValues() {
        return this.mValues;
    }

    public boolean isEmpty() {
        List<Double> list = this.mValues;
        return list == null || this.mCounts == null || list.isEmpty() || this.mCounts.isEmpty();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("values:");
        for (int i2 = 0; i2 < this.mValues.size(); i2++) {
            sb.append(this.mValues.get(i2));
            if (i2 != this.mValues.size() - 1) {
                sb.append(",");
            }
        }
        sb.append(";counts:");
        for (int i3 = 0; i3 < this.mCounts.size(); i3++) {
            sb.append(this.mCounts.get(i3));
            if (i3 != this.mCounts.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}
