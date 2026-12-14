package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum BehaviorCriteriaType {
    STATIC("STATIC"),
    STATISTICAL("STATISTICAL"),
    MACHINE_LEARNING("MACHINE_LEARNING");

    private static final Map<String, BehaviorCriteriaType> enumMap;
    private String value;

    static {
        BehaviorCriteriaType behaviorCriteriaType = STATIC;
        BehaviorCriteriaType behaviorCriteriaType2 = STATISTICAL;
        BehaviorCriteriaType behaviorCriteriaType3 = MACHINE_LEARNING;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("STATIC", behaviorCriteriaType);
        map.put("STATISTICAL", behaviorCriteriaType2);
        map.put("MACHINE_LEARNING", behaviorCriteriaType3);
    }

    BehaviorCriteriaType(String str) {
        this.value = str;
    }

    public static BehaviorCriteriaType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, BehaviorCriteriaType> map = enumMap;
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
