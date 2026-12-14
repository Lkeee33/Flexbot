package com.amazon.deposits.gateway.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItems.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/deposits/gateway/model/DepositItems;", "", "depositCategory", "Lcom/amazon/deposits/gateway/model/DepositCategory;", "count", "", "<init>", "(Lcom/amazon/deposits/gateway/model/DepositCategory;I)V", "getDepositCategory", "()Lcom/amazon/deposits/gateway/model/DepositCategory;", "getCount", "()I", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositItems {
    private final int count;
    private final DepositCategory depositCategory;

    public DepositItems(DepositCategory depositCategory, int i2) {
        Intrinsics.checkNotNullParameter(depositCategory, "depositCategory");
        this.depositCategory = depositCategory;
        this.count = i2;
    }

    public final int getCount() {
        return this.count;
    }

    public final DepositCategory getDepositCategory() {
        return this.depositCategory;
    }
}
