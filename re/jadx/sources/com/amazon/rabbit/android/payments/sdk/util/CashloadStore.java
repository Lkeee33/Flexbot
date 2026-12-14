package com.amazon.rabbit.android.payments.sdk.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: CashloadStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/util/CashloadStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "setCashloadForPrepaidDoneFlag", "", "trId", "", "isCashloadShown", "", "getPrepaidCashloadDoneFlag", "storeCashloadAmount", "cashloadAmount", "getCashloadAmount", "storeCashloadCurrency", "getCashloadCurrency", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CashloadStore implements RabbitPreferences {
    private static final String CASHLOAD_AMOUNT = "cashload_amount";
    private static final String CASHLOAD_CURRENCY = "cashload_currency";
    private static final String CASHLOAD_SHARED_PREF_FILE = "cashload_shared_pref_file";
    private final SharedPreferences sharedPreferences;

    @Inject
    public CashloadStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(CASHLOAD_SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public String getCashloadAmount(String trId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        String string = this.sharedPreferences.getString(trId + CASHLOAD_AMOUNT, WebrtcBuildVersion.maint_version);
        return string == null ? "" : string;
    }

    public String getCashloadCurrency(String trId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        String string = this.sharedPreferences.getString(trId + CASHLOAD_CURRENCY, "INR");
        return string == null ? "" : string;
    }

    public boolean getPrepaidCashloadDoneFlag(String trId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        return this.sharedPreferences.getBoolean(trId, false);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public void setCashloadForPrepaidDoneFlag(String trId, boolean isCashloadShown) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, trId, isCashloadShown);
    }

    public void storeCashloadAmount(String trId, String cashloadAmount) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(cashloadAmount, "cashloadAmount");
        this.sharedPreferences.edit().putString(trId + CASHLOAD_AMOUNT, cashloadAmount).apply();
    }

    public void storeCashloadCurrency(String trId, String cashloadAmount) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(cashloadAmount, "cashloadAmount");
        this.sharedPreferences.edit().putString(trId + CASHLOAD_CURRENCY, cashloadAmount).apply();
    }
}
