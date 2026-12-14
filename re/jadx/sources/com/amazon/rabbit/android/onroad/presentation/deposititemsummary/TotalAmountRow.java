package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/TotalAmountRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "amount", "Lcom/amazon/rabbit/android/data/currency/Money;", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;)V", "getAmount", "()Lcom/amazon/rabbit/android/data/currency/Money;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TotalAmountRow implements TreeNodeValue {
    private final Money amount;

    public TotalAmountRow(Money amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.amount = amount;
    }

    public static /* synthetic */ TotalAmountRow copy$default(TotalAmountRow totalAmountRow, Money money, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = totalAmountRow.amount;
        }
        return totalAmountRow.copy(money);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getAmount() {
        return this.amount;
    }

    public final TotalAmountRow copy(Money amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new TotalAmountRow(amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TotalAmountRow) && Intrinsics.areEqual(this.amount, ((TotalAmountRow) other).amount);
    }

    public final Money getAmount() {
        return this.amount;
    }

    public int hashCode() {
        return this.amount.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof TotalAmountRow) && Intrinsics.areEqual(this.amount, ((TotalAmountRow) other).amount);
    }

    public String toString() {
        return "TotalAmountRow(amount=" + this.amount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
