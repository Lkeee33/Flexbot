package com.horcrux.svg;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public enum FilterProperties$FeColorMatrixType {
    MATRIX("matrix"),
    SATURATE("saturate"),
    HUE_ROTATE("hueRotate"),
    LUMINANCE_TO_ALPHA("luminanceToAlpha");

    private static final Map<String, FilterProperties$FeColorMatrixType> typeToEnum = new HashMap();
    private final String type;

    static {
        for (FilterProperties$FeColorMatrixType filterProperties$FeColorMatrixType : values()) {
            typeToEnum.put(filterProperties$FeColorMatrixType.type, filterProperties$FeColorMatrixType);
        }
    }

    FilterProperties$FeColorMatrixType(String str) {
        this.type = str;
    }

    public static FilterProperties$FeColorMatrixType getEnum(String str) {
        Map<String, FilterProperties$FeColorMatrixType> map = typeToEnum;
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
