package com.amazon.minerva.client.thirdparty.configuration;

/* JADX INFO: loaded from: classes26.dex */
public enum RemoteConfigurationConstant {
    THROTTLE_SWITCH(0),
    MAX_THROTTLE_CREDIT(1),
    DEFAULT_THROTTLE_CREDIT_HOUR(2),
    DEFAULT_SAMPLING_RATE(3),
    MAX_KEY_VALUE_PAIR_COUNT(4),
    MAX_KEY_SIZE(5),
    MAX_VALUE_SIZE(6),
    MAX_METRIC_EVENT_SIZE(7);

    private final int index;

    RemoteConfigurationConstant(int i2) {
        this.index = i2;
    }

    public int getIndex() {
        return this.index;
    }
}
