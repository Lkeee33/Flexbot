package com.amazonaws.services.kinesis.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum EncryptionType {
    NONE("NONE"),
    KMS("KMS");

    private static final Map<String, EncryptionType> enumMap;
    private String value;

    static {
        EncryptionType encryptionType = NONE;
        EncryptionType encryptionType2 = KMS;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("NONE", encryptionType);
        map.put("KMS", encryptionType2);
    }

    EncryptionType(String str) {
        this.value = str;
    }

    public static EncryptionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, EncryptionType> map = enumMap;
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
