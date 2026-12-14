package com.amazon.rabbit.doorstepservices.android.data.cod.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.RLog;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodSummary.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0018\u001a\u00020\bH\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/cod/model/CodSummary;", "", "pastCashTransactions", "", "Lcom/amazon/rabbit/doorstepservices/android/data/cod/model/StopTransaction;", "upcomingTransactions", "pastCardTransactions", "cachedCashOnHand", "Lcom/amazon/rabbit/android/data/currency/Money;", "cachedCashOnCard", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;)V", "getPastCashTransactions", "()Ljava/util/List;", "getUpcomingTransactions", "getPastCardTransactions", "cashOnHand", "getCashOnHand", "()Lcom/amazon/rabbit/android/data/currency/Money;", "setCashOnHand", "(Lcom/amazon/rabbit/android/data/currency/Money;)V", "cashByCard", "getCashByCard", "setCashByCard", "zeroBill", "currency", "Ljava/util/Currency;", "getCurrency", "()Ljava/util/Currency;", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodSummary {
    private static final String TAG = "CodSummary";
    private Money cashByCard;
    private Money cashOnHand;
    private final List<StopTransaction> pastCardTransactions;
    private final List<StopTransaction> pastCashTransactions;
    private final List<StopTransaction> upcomingTransactions;

    public CodSummary(List<StopTransaction> pastCashTransactions, List<StopTransaction> upcomingTransactions, List<StopTransaction> pastCardTransactions, Money cachedCashOnHand, Money cachedCashOnCard) {
        Intrinsics.checkNotNullParameter(pastCashTransactions, "pastCashTransactions");
        Intrinsics.checkNotNullParameter(upcomingTransactions, "upcomingTransactions");
        Intrinsics.checkNotNullParameter(pastCardTransactions, "pastCardTransactions");
        Intrinsics.checkNotNullParameter(cachedCashOnHand, "cachedCashOnHand");
        Intrinsics.checkNotNullParameter(cachedCashOnCard, "cachedCashOnCard");
        this.pastCashTransactions = pastCashTransactions;
        this.upcomingTransactions = upcomingTransactions;
        this.pastCardTransactions = pastCardTransactions;
        Money money = Money.ZERO;
        this.cashOnHand = Intrinsics.areEqual(cachedCashOnHand, money) ? zeroBill() : cachedCashOnHand;
        this.cashByCard = Intrinsics.areEqual(cachedCashOnCard, money) ? zeroBill() : cachedCashOnCard;
    }

    private final Currency getCurrency() {
        Currency currency;
        if (!this.upcomingTransactions.isEmpty()) {
            Currency currency2 = this.upcomingTransactions.get(0).getBalanceDue().currency;
            Intrinsics.checkNotNull(currency2);
            return currency2;
        }
        try {
            currency = Currency.getInstance(Locale.getDefault());
        } catch (IllegalArgumentException e2) {
            RLog.w("CodSummary", TAG + " Unable to guess currency from locale.", e2);
            currency = Currency.getInstance("USD");
        }
        Intrinsics.checkNotNull(currency);
        return currency;
    }

    private final Money zeroBill() {
        return new Money(BigDecimal.ZERO, getCurrency());
    }

    public final Money getCashByCard() {
        return this.cashByCard;
    }

    public final Money getCashOnHand() {
        return this.cashOnHand;
    }

    public final List<StopTransaction> getPastCardTransactions() {
        return this.pastCardTransactions;
    }

    public final List<StopTransaction> getPastCashTransactions() {
        return this.pastCashTransactions;
    }

    public final List<StopTransaction> getUpcomingTransactions() {
        return this.upcomingTransactions;
    }

    public final void setCashByCard(Money money) {
        Intrinsics.checkNotNullParameter(money, "<set-?>");
        this.cashByCard = money;
    }

    public final void setCashOnHand(Money money) {
        Intrinsics.checkNotNullParameter(money, "<set-?>");
        this.cashOnHand = money;
    }
}
