package com.amazonaws.services.iot.model;

import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ConfidenceLevel {
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH(EarningsConstants.PRIORITY_HIGH);

    private static final Map<String, ConfidenceLevel> enumMap;
    private String value;

    static {
        ConfidenceLevel confidenceLevel = LOW;
        ConfidenceLevel confidenceLevel2 = MEDIUM;
        ConfidenceLevel confidenceLevel3 = HIGH;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("LOW", confidenceLevel);
        map.put("MEDIUM", confidenceLevel2);
        map.put(EarningsConstants.PRIORITY_HIGH, confidenceLevel3);
    }

    ConfidenceLevel(String str) {
        this.value = str;
    }

    public static ConfidenceLevel fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ConfidenceLevel> map = enumMap;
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
