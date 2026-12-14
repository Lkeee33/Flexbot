package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum PackageVersionStatus {
    DRAFT("DRAFT"),
    PUBLISHED("PUBLISHED"),
    DEPRECATED("DEPRECATED");

    private static final Map<String, PackageVersionStatus> enumMap;
    private String value;

    static {
        PackageVersionStatus packageVersionStatus = DRAFT;
        PackageVersionStatus packageVersionStatus2 = PUBLISHED;
        PackageVersionStatus packageVersionStatus3 = DEPRECATED;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("DRAFT", packageVersionStatus);
        map.put("PUBLISHED", packageVersionStatus2);
        map.put("DEPRECATED", packageVersionStatus3);
    }

    PackageVersionStatus(String str) {
        this.value = str;
    }

    public static PackageVersionStatus fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, PackageVersionStatus> map = enumMap;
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
