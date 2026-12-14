package com.amazon.rabbit.doorstepservices.business.buybacktoregular;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuyBackDriverGuidanceStore.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016R\u001c\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/buybacktoregular/BuyBackDriverGuidanceStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences$RabbitAndroidDoorStepServices_release$annotations", "()V", "getSharedPreferences$RabbitAndroidDoorStepServices_release", "()Landroid/content/SharedPreferences;", "shouldShowDriverGuidance", "", "sharedPrefKey", "", "incrementGuidanceShownCount", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BuyBackDriverGuidanceStore implements RabbitPreferences {
    private static final int MAX_NAVI_COUNT = 10;
    private final SharedPreferences sharedPreferences;

    @Inject
    public BuyBackDriverGuidanceStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(BuyBackDriverGuidanceStore.class.getName(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    @VisibleForTesting
    public static /* synthetic */ void getSharedPreferences$RabbitAndroidDoorStepServices_release$annotations() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    /* JADX INFO: renamed from: getSharedPreferences$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public void incrementGuidanceShownCount(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        this.sharedPreferences.edit().putInt(sharedPrefKey, this.sharedPreferences.getInt(sharedPrefKey, 0) + 1).apply();
    }

    public boolean shouldShowDriverGuidance(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        return this.sharedPreferences.getInt(sharedPrefKey, 0) < 10;
    }
}
