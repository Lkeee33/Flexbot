package com.amazon.rabbit.android.data.remoteconfig;

/* JADX INFO: loaded from: classes3.dex */
public interface RemoteConfigId {
    String getName();

    default boolean getRecordMetric() {
        return false;
    }

    RemoteConfigValueType getValueType();

    default boolean isBoolean() {
        return getValueType() == RemoteConfigValueType.BOOLEAN;
    }

    default boolean isDouble() {
        return getValueType() == RemoteConfigValueType.DOUBLE;
    }

    default boolean isString() {
        return getValueType() == RemoteConfigValueType.STRING;
    }
}
