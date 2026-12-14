package com.amazon.rabbit.android.presentation.fullfunnel;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullFunnelDatastore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/fullfunnel/FullFunnelDatastore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefsKey", "", "preferences", "Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "referrerInfoAlreadySent", "", "transporterId", "referrerInfoSent", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FullFunnelDatastore implements RabbitPreferences {
    public static final int $stable = 8;
    private final SharedPreferences preferences;
    private final String prefsKey;

    public FullFunnelDatastore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefsKey = "FullFunnel";
        SharedPreferences sharedPreferences = context.getSharedPreferences("FullFunnel", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.preferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.preferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public final boolean referrerInfoAlreadySent(String transporterId) {
        if (transporterId != null) {
            return this.preferences.getBoolean(transporterId, false);
        }
        return false;
    }

    public final void referrerInfoSent(String transporterId) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.preferences, transporterId, true);
    }
}
