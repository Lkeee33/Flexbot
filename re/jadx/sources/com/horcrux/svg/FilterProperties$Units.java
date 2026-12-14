package com.horcrux.svg;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public enum FilterProperties$Units {
    OBJECT_BOUNDING_BOX("objectBoundingBox"),
    USER_SPACE_ON_USE("userSpaceOnUse");

    private static final Map<String, FilterProperties$Units> unitsToEnum = new HashMap();
    private final String units;

    static {
        for (FilterProperties$Units filterProperties$Units : values()) {
            unitsToEnum.put(filterProperties$Units.units, filterProperties$Units);
        }
    }

    FilterProperties$Units(String str) {
        this.units = str;
    }

    public static FilterProperties$Units getEnum(String str) {
        Map<String, FilterProperties$Units> map = unitsToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown 'Unit' Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.units;
    }
}
