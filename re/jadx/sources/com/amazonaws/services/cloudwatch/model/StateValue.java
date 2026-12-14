package com.amazonaws.services.cloudwatch.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum StateValue {
    OK("OK"),
    ALARM("ALARM"),
    INSUFFICIENT_DATA("INSUFFICIENT_DATA");

    private static final Map<String, StateValue> enumMap;
    private String value;

    static {
        StateValue stateValue = OK;
        StateValue stateValue2 = ALARM;
        StateValue stateValue3 = INSUFFICIENT_DATA;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("OK", stateValue);
        map.put("ALARM", stateValue2);
        map.put("INSUFFICIENT_DATA", stateValue3);
    }

    StateValue(String str) {
        this.value = str;
    }

    public static StateValue fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, StateValue> map = enumMap;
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
