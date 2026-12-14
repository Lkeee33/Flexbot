package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum DomainConfigurationStatus {
    ENABLED("ENABLED"),
    DISABLED("DISABLED");

    private static final Map<String, DomainConfigurationStatus> enumMap;
    private String value;

    static {
        DomainConfigurationStatus domainConfigurationStatus = ENABLED;
        DomainConfigurationStatus domainConfigurationStatus2 = DISABLED;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("ENABLED", domainConfigurationStatus);
        map.put("DISABLED", domainConfigurationStatus2);
    }

    DomainConfigurationStatus(String str) {
        this.value = str;
    }

    public static DomainConfigurationStatus fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, DomainConfigurationStatus> map = enumMap;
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
