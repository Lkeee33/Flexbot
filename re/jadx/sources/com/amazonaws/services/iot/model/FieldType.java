package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum FieldType {
    Number("Number"),
    String("String"),
    Boolean("Boolean");

    private static final Map<String, FieldType> enumMap;
    private String value;

    static {
        FieldType fieldType = Number;
        FieldType fieldType2 = String;
        FieldType fieldType3 = Boolean;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("Number", fieldType);
        map.put("String", fieldType2);
        map.put("Boolean", fieldType3);
    }

    FieldType(String str) {
        this.value = str;
    }

    public static FieldType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, FieldType> map = enumMap;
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
