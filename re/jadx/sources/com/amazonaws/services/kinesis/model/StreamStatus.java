package com.amazonaws.services.kinesis.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum StreamStatus {
    CREATING("CREATING"),
    DELETING("DELETING"),
    ACTIVE("ACTIVE"),
    UPDATING("UPDATING");

    private static final Map<String, StreamStatus> enumMap;
    private String value;

    static {
        StreamStatus streamStatus = CREATING;
        StreamStatus streamStatus2 = DELETING;
        StreamStatus streamStatus3 = ACTIVE;
        StreamStatus streamStatus4 = UPDATING;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("CREATING", streamStatus);
        map.put("DELETING", streamStatus2);
        map.put("ACTIVE", streamStatus3);
        map.put("UPDATING", streamStatus4);
    }

    StreamStatus(String str) {
        this.value = str;
    }

    public static StreamStatus fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, StreamStatus> map = enumMap;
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
