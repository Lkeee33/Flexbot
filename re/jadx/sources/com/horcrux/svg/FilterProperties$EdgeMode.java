package com.horcrux.svg;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public enum FilterProperties$EdgeMode {
    UNKNOWN("unknown"),
    DUPLICATE("duplicate"),
    WRAP("wrap"),
    NONE("none");

    private static final Map<String, FilterProperties$EdgeMode> edgeModeToEnum = new HashMap();
    private final String edgeMode;

    static {
        for (FilterProperties$EdgeMode filterProperties$EdgeMode : values()) {
            edgeModeToEnum.put(filterProperties$EdgeMode.edgeMode, filterProperties$EdgeMode);
        }
    }

    FilterProperties$EdgeMode(String str) {
        this.edgeMode = str;
    }

    public static FilterProperties$EdgeMode getEnum(String str) {
        Map<String, FilterProperties$EdgeMode> map = edgeModeToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown 'edgeMode' Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.edgeMode;
    }
}
