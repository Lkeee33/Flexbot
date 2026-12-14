package com.amazon.accesspointdxcore.model.common.enums;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public enum PackageState {
    EXPECTED("Expected"),
    WITH_ACCESS_POINT("WithAccessPoint"),
    UNDELIVERABLE("Undeliverable"),
    DEPARTED("Departed"),
    CANCELLED("Cancelled"),
    ERROR("Error");

    private String value;

    PackageState(String str) {
        this.value = str;
    }

    public static PackageState fromValue(String str) {
        if (str == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        for (PackageState packageState : values()) {
            if (packageState.value.equals(str)) {
                return packageState;
            }
        }
        throw new IllegalArgumentException("Invalid PackageState value ".concat(str));
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "PackageState." + name() + "(value=" + getValue() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
