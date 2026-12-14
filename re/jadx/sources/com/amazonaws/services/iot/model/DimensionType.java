package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum DimensionType {
    TOPIC_FILTER("TOPIC_FILTER");

    private static final Map<String, DimensionType> enumMap;
    private String value;

    static {
        DimensionType dimensionType = TOPIC_FILTER;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("TOPIC_FILTER", dimensionType);
    }

    DimensionType(String str) {
        this.value = str;
    }

    public static DimensionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, DimensionType> map = enumMap;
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
