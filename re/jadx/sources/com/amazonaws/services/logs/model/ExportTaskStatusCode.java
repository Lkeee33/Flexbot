package com.amazonaws.services.logs.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ExportTaskStatusCode {
    CANCELLED("CANCELLED"),
    COMPLETED("COMPLETED"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    PENDING_CANCEL("PENDING_CANCEL"),
    RUNNING("RUNNING");

    private static final Map<String, ExportTaskStatusCode> enumMap;
    private String value;

    static {
        ExportTaskStatusCode exportTaskStatusCode = CANCELLED;
        ExportTaskStatusCode exportTaskStatusCode2 = COMPLETED;
        ExportTaskStatusCode exportTaskStatusCode3 = FAILED;
        ExportTaskStatusCode exportTaskStatusCode4 = PENDING;
        ExportTaskStatusCode exportTaskStatusCode5 = PENDING_CANCEL;
        ExportTaskStatusCode exportTaskStatusCode6 = RUNNING;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("CANCELLED", exportTaskStatusCode);
        map.put("COMPLETED", exportTaskStatusCode2);
        map.put("FAILED", exportTaskStatusCode3);
        map.put("PENDING", exportTaskStatusCode4);
        map.put("PENDING_CANCEL", exportTaskStatusCode5);
        map.put("RUNNING", exportTaskStatusCode6);
    }

    ExportTaskStatusCode(String str) {
        this.value = str;
    }

    public static ExportTaskStatusCode fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ExportTaskStatusCode> map = enumMap;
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
