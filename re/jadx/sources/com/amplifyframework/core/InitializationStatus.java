package com.amplifyframework.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
public enum InitializationStatus {
    SUCCEEDED,
    FAILED;

    @NonNull
    public static InitializationStatus fromString(@Nullable String str) {
        for (InitializationStatus initializationStatus : values()) {
            if (initializationStatus.toString().equals(str)) {
                return initializationStatus;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown status = ", str));
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name();
    }
}
