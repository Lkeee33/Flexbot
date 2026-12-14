package com.amazonaws.services.iot.model;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum DimensionValueOperator {
    IN(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE),
    NOT_IN("NOT_IN");

    private static final Map<String, DimensionValueOperator> enumMap;
    private String value;

    static {
        DimensionValueOperator dimensionValueOperator = IN;
        DimensionValueOperator dimensionValueOperator2 = NOT_IN;
        HashMap map = new HashMap();
        enumMap = map;
        map.put(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, dimensionValueOperator);
        map.put("NOT_IN", dimensionValueOperator2);
    }

    DimensionValueOperator(String str) {
        this.value = str;
    }

    public static DimensionValueOperator fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, DimensionValueOperator> map = enumMap;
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
