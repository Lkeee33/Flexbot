package com.amazon.rabbit.android.onroad.core.securedelivery;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public enum DeliveryMethod {
    STANDARD,
    IN_HOME,
    GARAGE,
    IN_BOX,
    NOT_DETERMINED;

    public static DeliveryMethod fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (DeliveryMethod deliveryMethod : values()) {
            if (str.equalsIgnoreCase(deliveryMethod.name())) {
                return deliveryMethod;
            }
        }
        return null;
    }
}
