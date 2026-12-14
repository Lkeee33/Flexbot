package com.bugsnag.android;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.Map;

/* JADX INFO: loaded from: classes27.dex */
public class MapUtils {
    public static Integer getInt(Map<String, Object> map, String str) {
        Number number = (Number) getOrNull(map, str);
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    public static Long getLong(Map<String, Object> map, String str) {
        Number number = (Number) getOrNull(map, str);
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    public static <T> T getOrNull(Map<String, Object> map, String... strArr) {
        for (String str : strArr) {
            T t2 = (T) map.get(str);
            if (t2 != null) {
                return t2;
            }
        }
        return null;
    }

    public static <T> T getOrThrow(Map<String, Object> map, String str) {
        T t2 = (T) map.get(str);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Missing required parameter ", str));
    }
}
