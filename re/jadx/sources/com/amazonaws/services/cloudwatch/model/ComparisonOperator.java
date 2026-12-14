package com.amazonaws.services.cloudwatch.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ComparisonOperator {
    GreaterThanOrEqualToThreshold("GreaterThanOrEqualToThreshold"),
    GreaterThanThreshold("GreaterThanThreshold"),
    LessThanThreshold("LessThanThreshold"),
    LessThanOrEqualToThreshold("LessThanOrEqualToThreshold");

    private static final Map<String, ComparisonOperator> enumMap;
    private String value;

    static {
        ComparisonOperator comparisonOperator = GreaterThanOrEqualToThreshold;
        ComparisonOperator comparisonOperator2 = GreaterThanThreshold;
        ComparisonOperator comparisonOperator3 = LessThanThreshold;
        ComparisonOperator comparisonOperator4 = LessThanOrEqualToThreshold;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("GreaterThanOrEqualToThreshold", comparisonOperator);
        map.put("GreaterThanThreshold", comparisonOperator2);
        map.put("LessThanThreshold", comparisonOperator3);
        map.put("LessThanOrEqualToThreshold", comparisonOperator4);
    }

    ComparisonOperator(String str) {
        this.value = str;
    }

    public static ComparisonOperator fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ComparisonOperator> map = enumMap;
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
