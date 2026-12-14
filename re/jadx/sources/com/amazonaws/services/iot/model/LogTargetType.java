package com.amazonaws.services.iot.model;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum LogTargetType {
    DEFAULT(TakePhotoTaskHandlerContractKt.DEFAULT),
    THING_GROUP("THING_GROUP"),
    CLIENT_ID("CLIENT_ID"),
    SOURCE_IP("SOURCE_IP"),
    PRINCIPAL_ID("PRINCIPAL_ID");

    private static final Map<String, LogTargetType> enumMap;
    private String value;

    static {
        LogTargetType logTargetType = DEFAULT;
        LogTargetType logTargetType2 = THING_GROUP;
        LogTargetType logTargetType3 = CLIENT_ID;
        LogTargetType logTargetType4 = SOURCE_IP;
        LogTargetType logTargetType5 = PRINCIPAL_ID;
        HashMap map = new HashMap();
        enumMap = map;
        map.put(TakePhotoTaskHandlerContractKt.DEFAULT, logTargetType);
        map.put("THING_GROUP", logTargetType2);
        map.put("CLIENT_ID", logTargetType3);
        map.put("SOURCE_IP", logTargetType4);
        map.put("PRINCIPAL_ID", logTargetType5);
    }

    LogTargetType(String str) {
        this.value = str;
    }

    public static LogTargetType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, LogTargetType> map = enumMap;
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
