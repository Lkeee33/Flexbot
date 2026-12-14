package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum LogLevel {
    DEBUG("DEBUG"),
    INFO("INFO"),
    ERROR("ERROR"),
    WARN("WARN"),
    DISABLED("DISABLED");

    private static final Map<String, LogLevel> enumMap;
    private String value;

    static {
        LogLevel logLevel = DEBUG;
        LogLevel logLevel2 = INFO;
        LogLevel logLevel3 = ERROR;
        LogLevel logLevel4 = WARN;
        LogLevel logLevel5 = DISABLED;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("DEBUG", logLevel);
        map.put("INFO", logLevel2);
        map.put("ERROR", logLevel3);
        map.put("WARN", logLevel4);
        map.put("DISABLED", logLevel5);
    }

    LogLevel(String str) {
        this.value = str;
    }

    public static LogLevel fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, LogLevel> map = enumMap;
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
