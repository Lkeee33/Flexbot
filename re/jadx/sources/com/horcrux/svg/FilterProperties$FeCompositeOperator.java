package com.horcrux.svg;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public enum FilterProperties$FeCompositeOperator {
    OVER("over"),
    IN("in"),
    OUT("out"),
    ATOP("atop"),
    XOR("xor"),
    ARITHMETIC("arithmetic");

    private static final Map<String, FilterProperties$FeCompositeOperator> typeToEnum = new HashMap();
    private final String type;

    static {
        for (FilterProperties$FeCompositeOperator filterProperties$FeCompositeOperator : values()) {
            typeToEnum.put(filterProperties$FeCompositeOperator.type, filterProperties$FeCompositeOperator);
        }
    }

    FilterProperties$FeCompositeOperator(String str) {
        this.type = str;
    }

    public static FilterProperties$FeCompositeOperator getEnum(String str) {
        Map<String, FilterProperties$FeCompositeOperator> map = typeToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown String Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
