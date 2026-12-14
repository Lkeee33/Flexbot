package com.amazonaws.services.cloudwatch.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum Statistic {
    SampleCount("SampleCount"),
    Average("Average"),
    Sum("Sum"),
    Minimum("Minimum"),
    Maximum("Maximum");

    private static final Map<String, Statistic> enumMap;
    private String value;

    static {
        Statistic statistic = SampleCount;
        Statistic statistic2 = Average;
        Statistic statistic3 = Sum;
        Statistic statistic4 = Minimum;
        Statistic statistic5 = Maximum;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("SampleCount", statistic);
        map.put("Average", statistic2);
        map.put("Sum", statistic3);
        map.put("Minimum", statistic4);
        map.put("Maximum", statistic5);
    }

    Statistic(String str) {
        this.value = str;
    }

    public static Statistic fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, Statistic> map = enumMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Cannot create enum from ", str, " value!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
