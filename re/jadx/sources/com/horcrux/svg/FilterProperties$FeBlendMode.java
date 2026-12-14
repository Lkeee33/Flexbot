package com.horcrux.svg;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.gateways.online.BitmapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public enum FilterProperties$FeBlendMode {
    UNKNOWN("unknown"),
    NORMAL(BitmapUtils.EVENT_ATTRIBUTE_ORIENTATION_NORMAL),
    MULTIPLY("multiply"),
    SCREEN("screen"),
    DARKEN("darken"),
    LIGHTEN("lighten");

    private static final Map<String, FilterProperties$FeBlendMode> typeToEnum = new HashMap();
    private final String mode;

    static {
        for (FilterProperties$FeBlendMode filterProperties$FeBlendMode : values()) {
            typeToEnum.put(filterProperties$FeBlendMode.mode, filterProperties$FeBlendMode);
        }
    }

    FilterProperties$FeBlendMode(String str) {
        this.mode = str;
    }

    public static FilterProperties$FeBlendMode getEnum(String str) {
        Map<String, FilterProperties$FeBlendMode> map = typeToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown String Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mode;
    }
}
