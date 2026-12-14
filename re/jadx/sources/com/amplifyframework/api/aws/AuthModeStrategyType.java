package com.amplifyframework.api.aws;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
public enum AuthModeStrategyType {
    DEFAULT("default"),
    MULTIAUTH("multiauth");

    private final String strategyName;

    AuthModeStrategyType(String str) {
        this.strategyName = str;
    }

    public AuthModeStrategyType from(String str) {
        for (AuthModeStrategyType authModeStrategyType : values()) {
            if (authModeStrategyType.name().equalsIgnoreCase(str) || authModeStrategyType.strategyName.equalsIgnoreCase(str)) {
                return authModeStrategyType;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Cannot find an authorization strategy for ", str));
    }
}
