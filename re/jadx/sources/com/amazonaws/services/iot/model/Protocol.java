package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpVersion;

/* JADX INFO: loaded from: classes18.dex */
public enum Protocol {
    MQTT("MQTT"),
    HTTP(HttpVersion.HTTP);

    private static final Map<String, Protocol> enumMap;
    private String value;

    static {
        Protocol protocol = MQTT;
        Protocol protocol2 = HTTP;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("MQTT", protocol);
        map.put(HttpVersion.HTTP, protocol2);
    }

    Protocol(String str) {
        this.value = str;
    }

    public static Protocol fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, Protocol> map = enumMap;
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
