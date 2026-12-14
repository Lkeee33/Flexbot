package com.amazon.rabbit.android.presentation.reason;

/* JADX INFO: loaded from: classes9.dex */
public enum OperationAttribute {
    STANDARD,
    SECURE_DELIVERY,
    BULK_DELIVERY,
    BULK_DELIVERY_ADDENDUM;

    public boolean isBulkDelivery() {
        return this == BULK_DELIVERY || this == BULK_DELIVERY_ADDENDUM;
    }
}
