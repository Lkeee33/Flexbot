package com.amazon.rabbit.android.payments.sdk.presentation.cashcollection;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.payments.sdk.R;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: CashCollectionContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000j\u0002\b\bj\u0002\b\t¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/cashcollection/CashChangeDrawableType;", "", "currencyCode", "", "drawableRes", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "INR", "OTHER", "toDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "Companion", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CashChangeDrawableType {
    INR("inr", R.drawable.return_cash_inr),
    OTHER("", R.drawable.return_cash);

    private final String currencyCode;

    @DrawableRes
    private final int drawableRes;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CashCollectionContract.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/cashcollection/CashChangeDrawableType$Companion;", "", "<init>", "()V", "forCurrency", "Lcom/amazon/rabbit/android/payments/sdk/presentation/cashcollection/CashChangeDrawableType;", "currency", "Ljava/util/Currency;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CashChangeDrawableType forCurrency(Currency currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            String currencyCode = currency.getCurrencyCode();
            Intrinsics.checkNotNullExpressionValue(currencyCode, "getCurrencyCode(...)");
            Locale locale = Locale.ROOT;
            String strM = AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, Logger.ROOT_LOGGER_NAME, currencyCode, locale, "toLowerCase(...)");
            for (CashChangeDrawableType cashChangeDrawableType : CashChangeDrawableType.values()) {
                if (Intrinsics.areEqual(cashChangeDrawableType.currencyCode, strM)) {
                    return cashChangeDrawableType;
                }
            }
            return CashChangeDrawableType.OTHER;
        }
    }

    CashChangeDrawableType(String str, int i2) {
        this.currencyCode = str;
        this.drawableRes = i2;
    }

    public static EnumEntries<CashChangeDrawableType> getEntries() {
        return $ENTRIES;
    }

    public final Drawable toDrawable(Context context) {
        if (context != null) {
            return context.getDrawable(this.drawableRes);
        }
        return null;
    }
}
