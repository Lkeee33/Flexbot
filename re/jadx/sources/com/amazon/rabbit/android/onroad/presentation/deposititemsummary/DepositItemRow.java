package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "name", "", "count", "", "price", "Lcom/amazon/rabbit/android/data/currency/Money;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/data/currency/Money;)V", "getName", "()Ljava/lang/String;", "getCount", "()I", "getPrice", "()Lcom/amazon/rabbit/android/data/currency/Money;", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DepositItemRow implements TreeNodeValue {
    private final int count;
    private final String name;
    private final Money price;

    public DepositItemRow(String name, int i2, Money price) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(price, "price");
        this.name = name;
        this.count = i2;
        this.price = price;
    }

    public static /* synthetic */ DepositItemRow copy$default(DepositItemRow depositItemRow, String str, int i2, Money money, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = depositItemRow.name;
        }
        if ((i3 & 2) != 0) {
            i2 = depositItemRow.count;
        }
        if ((i3 & 4) != 0) {
            money = depositItemRow.price;
        }
        return depositItemRow.copy(str, i2, money);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Money getPrice() {
        return this.price;
    }

    public final DepositItemRow copy(String name, int count, Money price) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(price, "price");
        return new DepositItemRow(name, count, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositItemRow)) {
            return false;
        }
        DepositItemRow depositItemRow = (DepositItemRow) other;
        return Intrinsics.areEqual(this.name, depositItemRow.name) && this.count == depositItemRow.count && Intrinsics.areEqual(this.price, depositItemRow.price);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final Money getPrice() {
        return this.price;
    }

    public int hashCode() {
        return this.price.hashCode() + F$$ExternalSyntheticOutline0.m(this.count, this.name.hashCode() * 31, 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof DepositItemRow)) {
            return false;
        }
        DepositItemRow depositItemRow = (DepositItemRow) other;
        return Intrinsics.areEqual(this.name, depositItemRow.name) && this.count == depositItemRow.count;
    }

    public String toString() {
        String str = this.name;
        int i2 = this.count;
        Money money = this.price;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "DepositItemRow(name=", str, ", count=", ", price=");
        sbM.append(money);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
