package com.amazonaws.services.kinesis.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ScalingType {
    UNIFORM_SCALING("UNIFORM_SCALING");

    private static final Map<String, ScalingType> enumMap;
    private String value;

    static {
        ScalingType scalingType = UNIFORM_SCALING;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("UNIFORM_SCALING", scalingType);
    }

    ScalingType(String str) {
        this.value = str;
    }

    public static ScalingType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ScalingType> map = enumMap;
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
