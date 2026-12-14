package com.amazonaws.services.logs.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum Distribution {
    Random("Random"),
    ByLogStream("ByLogStream");

    private static final Map<String, Distribution> enumMap;
    private String value;

    static {
        Distribution distribution = Random;
        Distribution distribution2 = ByLogStream;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("Random", distribution);
        map.put("ByLogStream", distribution2);
    }

    Distribution(String str) {
        this.value = str;
    }

    public static Distribution fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, Distribution> map = enumMap;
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
