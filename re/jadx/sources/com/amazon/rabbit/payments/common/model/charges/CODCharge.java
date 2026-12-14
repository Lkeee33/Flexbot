package com.amazon.rabbit.payments.common.model.charges;

import com.amazon.rabbit.android.data.currency.Money;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CODCharge.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/payments/common/model/charges/CODCharge;", "Lcom/amazon/rabbit/payments/common/model/charges/IChargeType;", "amount", "", "currencyCode", "", "<init>", "(DLjava/lang/String;)V", "itemsPriceList", "", "(DLjava/lang/String;Ljava/util/List;)V", "getAmount", "()D", "setAmount", "(D)V", "getCurrencyCode", "()Ljava/lang/String;", "setCurrencyCode", "(Ljava/lang/String;)V", "getCharge", "Lcom/amazon/rabbit/android/data/currency/Money;", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CODCharge implements IChargeType {
    private double amount;
    private String currencyCode;
    private List<Double> itemsPriceList;

    public CODCharge(double d2, String currencyCode) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        this.itemsPriceList = CollectionsKt__CollectionsKt.emptyList();
        setAmount(d2);
        setCurrencyCode(currencyCode);
    }

    public CODCharge(double d2, String currencyCode, List<Double> itemsPriceList) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(itemsPriceList, "itemsPriceList");
        this.itemsPriceList = CollectionsKt__CollectionsKt.emptyList();
        setAmount(d2);
        setCurrencyCode(currencyCode);
        this.itemsPriceList = itemsPriceList;
    }

    @Override // com.amazon.rabbit.payments.common.model.charges.IChargeType
    public double getAmount() {
        return this.amount;
    }

    @Override // com.amazon.rabbit.payments.common.model.charges.IChargeType
    public Money getCharge() {
        if (this.itemsPriceList.isEmpty()) {
            return new Money(BigDecimal.valueOf(getAmount()), getCurrencyCode());
        }
        BigDecimal bigDecimalAdd = BigDecimal.ZERO;
        Iterator<T> it = this.itemsPriceList.iterator();
        while (it.hasNext()) {
            bigDecimalAdd = bigDecimalAdd.add(BigDecimal.valueOf(((Number) it.next()).doubleValue()));
        }
        return new Money(bigDecimalAdd, getCurrencyCode());
    }

    @Override // com.amazon.rabbit.payments.common.model.charges.IChargeType
    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public void setAmount(double d2) {
        this.amount = d2;
    }

    public void setCurrencyCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currencyCode = str;
    }
}
