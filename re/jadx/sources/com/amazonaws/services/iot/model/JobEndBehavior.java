package com.amazonaws.services.iot.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum JobEndBehavior {
    STOP_ROLLOUT("STOP_ROLLOUT"),
    CANCEL("CANCEL"),
    FORCE_CANCEL("FORCE_CANCEL");

    private static final Map<String, JobEndBehavior> enumMap;
    private String value;

    static {
        JobEndBehavior jobEndBehavior = STOP_ROLLOUT;
        JobEndBehavior jobEndBehavior2 = CANCEL;
        JobEndBehavior jobEndBehavior3 = FORCE_CANCEL;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("STOP_ROLLOUT", jobEndBehavior);
        map.put("CANCEL", jobEndBehavior2);
        map.put("FORCE_CANCEL", jobEndBehavior3);
    }

    JobEndBehavior(String str) {
        this.value = str;
    }

    public static JobEndBehavior fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, JobEndBehavior> map = enumMap;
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
