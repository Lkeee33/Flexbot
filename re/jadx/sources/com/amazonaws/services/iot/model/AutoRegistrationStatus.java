package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum AutoRegistrationStatus {
    ENABLE("ENABLE"),
    DISABLE("DISABLE");

    private static final Map<String, AutoRegistrationStatus> enumMap;
    private String value;

    static {
        AutoRegistrationStatus autoRegistrationStatus = ENABLE;
        AutoRegistrationStatus autoRegistrationStatus2 = DISABLE;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("ENABLE", autoRegistrationStatus);
        map.put("DISABLE", autoRegistrationStatus2);
    }

    AutoRegistrationStatus(String str) {
        this.value = str;
    }

    public static AutoRegistrationStatus fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, AutoRegistrationStatus> map = enumMap;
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
