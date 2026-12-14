package com.amazon.rabbit.doorstepservices.business.exchange;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.util.JsonUtils;
import com.amazon.rabbit.doorstepservices.tasks.ExchangeItemVerificationStoreTask;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeVerificationStatusStore.kt */
/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeVerificationStatusStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "getExchangeVerificationStatusForStopId", "Lcom/amazon/rabbit/doorstepservices/tasks/ExchangeItemVerificationStoreTask$ExchangeVerificationStatus;", "stopId", "", "setExchangeVerificationStatusForStopId", "exchangeVerificationStatus", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ExchangeVerificationStatusStore implements RabbitPreferences {
    private static final String ITEM_VERIFICATION_STATUS_STORE_SHARED_PREF_FILE = "item_verification_status_shared_prefs";
    private static final String ITEM_VERIFICATION_STATUS_SUFFIX = "ITEM_VERIFICATION_STATUS";
    private final SharedPreferences sharedPreferences;

    @Inject
    public ExchangeVerificationStatusStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(ITEM_VERIFICATION_STATUS_STORE_SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public ExchangeItemVerificationStoreTask.ExchangeVerificationStatus getExchangeVerificationStatusForStopId(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        String string = this.sharedPreferences.getString(stopId + ITEM_VERIFICATION_STATUS_SUFFIX, null);
        if (string == null || string.length() == 0) {
            return null;
        }
        try {
            return (ExchangeItemVerificationStoreTask.ExchangeVerificationStatus) JsonUtils.GSON.fromJson(ExchangeItemVerificationStoreTask.ExchangeVerificationStatus.class, string);
        } catch (JsonSyntaxException e2) {
            RLog.e("ExchangeVerificationStatusStore", "Fail to fetch item verification status in device memory for the stopId " + stopId + " due to exception " + e2, (Throwable) null);
            throw new IllegalStateException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Failed to parse item verification status for stopId ", stopId, " - data may be corrupted"), e2);
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public void setExchangeVerificationStatusForStopId(String stopId, ExchangeItemVerificationStoreTask.ExchangeVerificationStatus exchangeVerificationStatus) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(exchangeVerificationStatus, "exchangeVerificationStatus");
        try {
            String json = JsonUtils.GSON.toJson(exchangeVerificationStatus);
            this.sharedPreferences.edit().putString(stopId + ITEM_VERIFICATION_STATUS_SUFFIX, json).apply();
        } catch (JsonIOException e2) {
            RLog.e("ExchangeVerificationStatusStore", "Fail to save item verification status in device memory for the stopId " + stopId + " due to exception " + e2, (Throwable) null);
            throw new IllegalStateException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to save item verification status for stopId ", stopId), e2);
        }
    }
}
