package com.amazon.deposits.gateway.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositCategory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/deposits/gateway/model/DepositCategory;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "name", "getName", "setName", "refundAmount", "Lcom/amazon/deposits/gateway/model/DepositRefundAmount;", "getRefundAmount", "()Lcom/amazon/deposits/gateway/model/DepositRefundAmount;", "setRefundAmount", "(Lcom/amazon/deposits/gateway/model/DepositRefundAmount;)V", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositCategory {
    private String id = "";
    private String name = "";
    private DepositRefundAmount refundAmount = new DepositRefundAmount();

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final DepositRefundAmount getRefundAmount() {
        return this.refundAmount;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setRefundAmount(DepositRefundAmount depositRefundAmount) {
        Intrinsics.checkNotNullParameter(depositRefundAmount, "<set-?>");
        this.refundAmount = depositRefundAmount;
    }
}
