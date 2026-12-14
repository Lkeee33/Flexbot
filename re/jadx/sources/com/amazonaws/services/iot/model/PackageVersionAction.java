package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum PackageVersionAction {
    PUBLISH("PUBLISH"),
    DEPRECATE("DEPRECATE");

    private static final Map<String, PackageVersionAction> enumMap;
    private String value;

    static {
        PackageVersionAction packageVersionAction = PUBLISH;
        PackageVersionAction packageVersionAction2 = DEPRECATE;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("PUBLISH", packageVersionAction);
        map.put("DEPRECATE", packageVersionAction2);
    }

    PackageVersionAction(String str) {
        this.value = str;
    }

    public static PackageVersionAction fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, PackageVersionAction> map = enumMap;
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
