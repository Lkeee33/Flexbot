package com.amazonaws.services.iot.model;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum Status {
    InProgress("InProgress"),
    Completed(GuidanceActions.COMPLETED),
    Failed("Failed"),
    Cancelled("Cancelled"),
    Cancelling("Cancelling");

    private static final Map<String, Status> enumMap;
    private String value;

    static {
        Status status = InProgress;
        Status status2 = Completed;
        Status status3 = Failed;
        Status status4 = Cancelled;
        Status status5 = Cancelling;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("InProgress", status);
        map.put(GuidanceActions.COMPLETED, status2);
        map.put("Failed", status3);
        map.put("Cancelled", status4);
        map.put("Cancelling", status5);
    }

    Status(String str) {
        this.value = str;
    }

    public static Status fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, Status> map = enumMap;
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
