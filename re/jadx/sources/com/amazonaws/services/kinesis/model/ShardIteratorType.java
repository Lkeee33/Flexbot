package com.amazonaws.services.kinesis.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum ShardIteratorType {
    AT_SEQUENCE_NUMBER("AT_SEQUENCE_NUMBER"),
    AFTER_SEQUENCE_NUMBER("AFTER_SEQUENCE_NUMBER"),
    TRIM_HORIZON("TRIM_HORIZON"),
    LATEST("LATEST"),
    AT_TIMESTAMP("AT_TIMESTAMP");

    private static final Map<String, ShardIteratorType> enumMap;
    private String value;

    static {
        ShardIteratorType shardIteratorType = AT_SEQUENCE_NUMBER;
        ShardIteratorType shardIteratorType2 = AFTER_SEQUENCE_NUMBER;
        ShardIteratorType shardIteratorType3 = TRIM_HORIZON;
        ShardIteratorType shardIteratorType4 = LATEST;
        ShardIteratorType shardIteratorType5 = AT_TIMESTAMP;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("AT_SEQUENCE_NUMBER", shardIteratorType);
        map.put("AFTER_SEQUENCE_NUMBER", shardIteratorType2);
        map.put("TRIM_HORIZON", shardIteratorType3);
        map.put("LATEST", shardIteratorType4);
        map.put("AT_TIMESTAMP", shardIteratorType5);
    }

    ShardIteratorType(String str) {
        this.value = str;
    }

    public static ShardIteratorType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, ShardIteratorType> map = enumMap;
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
