package com.amazon.flex.scheduling.offers.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.currency.Money;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FSKCurrencyFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Deprecated
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/offers/utils/FSKCurrencyFormat;", "", "<init>", "()V", "currencyFormat", "Ljava/text/NumberFormat;", "format", "", "money", "Lcom/amazon/rabbit/android/data/currency/Money;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FSKCurrencyFormat {
    public static final int $stable = 8;
    private NumberFormat currencyFormat;

    public FSKCurrencyFormat() {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        this.currencyFormat = currencyInstance;
    }

    public final String format(Money money) {
        Intrinsics.checkNotNullParameter(money, "money");
        this.currencyFormat.setCurrency(money.currency);
        String str = this.currencyFormat.format(money.amount);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
