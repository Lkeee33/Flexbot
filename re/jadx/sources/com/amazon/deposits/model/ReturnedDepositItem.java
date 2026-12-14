package com.amazon.deposits.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnedDepositItem.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R$\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/amazon/deposits/model/ReturnedDepositItem;", "Lcom/amazon/deposits/model/IReturnedDepositItem;", "depositItem", "Lcom/amazon/deposits/model/IDepositItem;", "<init>", "(Lcom/amazon/deposits/model/IDepositItem;)V", "quant", "", "(Lcom/amazon/deposits/model/IDepositItem;I)V", "getDepositItem", "()Lcom/amazon/deposits/model/IDepositItem;", "setDepositItem", "value", "quantity", "getQuantity", "()I", "setQuantity", "(I)V", "getTotalRefundAmount", "Lcom/amazon/deposits/model/MonetaryAmount;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnedDepositItem implements IReturnedDepositItem {
    private IDepositItem depositItem;
    private int quantity;

    public ReturnedDepositItem(IDepositItem depositItem) {
        Intrinsics.checkNotNullParameter(depositItem, "depositItem");
        this.depositItem = depositItem;
        this.quantity = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReturnedDepositItem(IDepositItem depositItem, int i2) {
        this(depositItem);
        Intrinsics.checkNotNullParameter(depositItem, "depositItem");
        setQuantity(i2);
    }

    @Override // com.amazon.deposits.model.IReturnedDepositItem
    public IDepositItem getDepositItem() {
        return this.depositItem;
    }

    @Override // com.amazon.deposits.model.IReturnedDepositItem
    public int getQuantity() {
        return this.quantity;
    }

    public final MonetaryAmount getTotalRefundAmount() {
        return getDepositItem().getRefundAmount().times(getQuantity());
    }

    public void setDepositItem(IDepositItem iDepositItem) {
        Intrinsics.checkNotNullParameter(iDepositItem, "<set-?>");
        this.depositItem = iDepositItem;
    }

    public void setQuantity(int i2) {
        this.quantity = i2;
        if (i2 < 0) {
            this.quantity = 0;
        }
    }
}
