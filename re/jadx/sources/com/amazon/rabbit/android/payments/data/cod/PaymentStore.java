package com.amazon.rabbit.android.payments.data.cod;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.payments.common.model.PaymentMethod;
import com.google.common.base.Optional;
import com.google.common.collect.Sets;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
public class PaymentStore implements RabbitPreferences {
    private static final String CASH_CHANGE_PREFIX = "cash_change_returned_";
    private static final String CASH_ON_CARD_KEY = "cash_on_card_key";
    private static final String CASH_ON_HAND_KEY = "cash_on_hand_key";
    private static final String CURRENCY_KEY = "currency_key";
    private static final String SHARED_PREF_FILE = "payment_method_store_refactored";
    private static final String SVA_CASH_LOAD_PREFIX = "sva_cash_load_";
    private static final String TAG = "PaymentStore";
    private static final String TRANSACTION_ID_PREFIX = "transaction_id_";
    private Money mCashOnCard;
    private Money mCashOnHand;
    private final Context mContext;

    @Inject
    public PaymentStore(Context context) {
        this.mContext = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREF_FILE, 0);
        BigDecimal bigDecimal = new BigDecimal(sharedPreferences.getString(CASH_ON_HAND_KEY, WebrtcBuildVersion.maint_version));
        BigDecimal bigDecimal2 = new BigDecimal(sharedPreferences.getString(CASH_ON_CARD_KEY, WebrtcBuildVersion.maint_version));
        Currency currency = Currency.getInstance(sharedPreferences.getString(CURRENCY_KEY, Money.ZERO.currency.getCurrencyCode()));
        this.mCashOnHand = new Money(bigDecimal, currency);
        this.mCashOnCard = new Money(bigDecimal2, currency);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        this.mCashOnHand = new Money(bigDecimal, this.mCashOnHand.currency);
        this.mCashOnCard = new Money(bigDecimal, this.mCashOnCard.currency);
        this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).edit().clear().apply();
    }

    public Optional<Money> getCashChangeReturned(String str) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(CASH_CHANGE_PREFIX, str);
        return (sharedPreferences.contains(strM) && sharedPreferences.contains(CURRENCY_KEY)) ? Optional.of(new Money(new BigDecimal(sharedPreferences.getString(strM, null)), sharedPreferences.getString(CURRENCY_KEY, null))) : Optional.absent();
    }

    public PaymentMethod getPaymentMethod(String str) {
        String string = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).getString(str, null);
        RLog.i(TAG, "payment method %s for trid %s", string, str);
        if (string != null) {
            return PaymentMethod.valueOf(string);
        }
        return null;
    }

    public Set<PaymentMethod> getPaymentMethods(Stop stop) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
        HashSet hashSetNewHashSet = Sets.newHashSet();
        Iterator<String> it = StopHelper.getTrIds(stop).iterator();
        while (it.hasNext()) {
            String string = sharedPreferences.getString(it.next(), null);
            if (string != null) {
                hashSetNewHashSet.add(PaymentMethod.valueOf(string));
                if (hashSetNewHashSet.size() >= PaymentMethod.values().length) {
                    break;
                }
            }
        }
        return hashSetNewHashSet;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public Optional<Money> getSvaCashLoad(String str) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(SVA_CASH_LOAD_PREFIX, str);
        return (sharedPreferences.contains(strM) && sharedPreferences.contains(CURRENCY_KEY)) ? Optional.of(new Money(new BigDecimal(sharedPreferences.getString(strM, null)), sharedPreferences.getString(CURRENCY_KEY, null))) : Optional.absent();
    }

    public Money getTotalCardPayment() {
        return this.mCashOnCard;
    }

    public Money getTotalCashPayment() {
        return this.mCashOnHand;
    }

    public Optional<String> getTransactionId(String str) {
        return Optional.fromNullable(this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).getString(TRANSACTION_ID_PREFIX + str, null));
    }

    public void storeCashChangeReturned(String str, Money money) {
        this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).edit().putString(CURRENCY_KEY, money.currency.toString()).putString(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(CASH_CHANGE_PREFIX, str), money.amount.toPlainString()).apply();
    }

    public void storePayment(String str, Money money, PaymentMethod paymentMethod) {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).edit();
        if (paymentMethod == PaymentMethod.CASH) {
            this.mCashOnHand = this.mCashOnHand.add(money);
            this.mCashOnCard = new Money(this.mCashOnCard.amount, money.currency);
            editorEdit.putString(CASH_ON_HAND_KEY, this.mCashOnHand.amount.toString()).putString(CURRENCY_KEY, this.mCashOnHand.currency.toString());
        } else if (paymentMethod == PaymentMethod.CARD) {
            this.mCashOnCard = this.mCashOnCard.add(money);
            this.mCashOnHand = new Money(this.mCashOnHand.amount, money.currency);
            editorEdit.putString(CASH_ON_CARD_KEY, this.mCashOnCard.amount.toString()).putString(CURRENCY_KEY, this.mCashOnCard.currency.toString());
        }
        RLog.i("PaymentStore", "Putting payment method %s for tr id %s as %s", paymentMethod, str, money);
        editorEdit.putString(str, paymentMethod.name()).apply();
    }

    public void storeSvaCashLoad(String str, Money money) {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).edit();
        Money moneyAdd = this.mCashOnHand.add(money);
        this.mCashOnHand = moneyAdd;
        editorEdit.putString(CASH_ON_HAND_KEY, moneyAdd.amount.toString()).putString(CURRENCY_KEY, this.mCashOnHand.currency.toString()).putString(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(SVA_CASH_LOAD_PREFIX, str), money.amount.toPlainString()).apply();
    }

    public void storeTransactionId(String str, String str2) {
        this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0).edit().putString(TRANSACTION_ID_PREFIX + str, str2).apply();
    }
}
