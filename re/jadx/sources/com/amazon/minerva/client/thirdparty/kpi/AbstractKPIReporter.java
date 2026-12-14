package com.amazon.minerva.client.thirdparty.kpi;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes26.dex */
public abstract class AbstractKPIReporter {
    protected static Set<String> mKPIKeys;
    protected HashMap<String, HashMap<String, Long>> mKPIMap = new HashMap<>();

    static {
        HashSet hashSet = new HashSet();
        for (KPIMetric kPIMetric : KPIMetric.values()) {
            hashSet.add(kPIMetric.getMetricName());
        }
        mKPIKeys = Collections.unmodifiableSet(hashSet);
    }

    public synchronized void clear() {
        this.mKPIMap.clear();
    }

    public synchronized Map<String, HashMap<String, Long>> getAndClear() {
        HashMap<String, HashMap<String, Long>> map;
        map = this.mKPIMap;
        this.mKPIMap = new HashMap<>();
        return map;
    }

    public Set<String> getKeys() {
        return mKPIKeys;
    }

    public synchronized void report(String str, String str2, long j2) {
        try {
            Objects.requireNonNull(str, "kpiKey cannot be null in report method.");
            Objects.requireNonNull(str2, "MetricGroupId cannot be null in report method.");
            if (!mKPIKeys.contains(str) || str2.isEmpty() || j2 < 0) {
                throw new IllegalArgumentException("Key, MetricGroupID, or Value is invalid in report method.");
            }
            if (j2 == 0) {
                return;
            }
            HashMap<String, Long> map = this.mKPIMap.get(str2);
            if (map == null) {
                map = new HashMap<>();
                this.mKPIMap.put(str2, map);
            }
            if (map.containsKey(str)) {
                j2 += map.get(str).longValue();
            }
            map.put(str, Long.valueOf(j2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void shutdown();

    public synchronized int size() {
        return this.mKPIMap.size();
    }
}
