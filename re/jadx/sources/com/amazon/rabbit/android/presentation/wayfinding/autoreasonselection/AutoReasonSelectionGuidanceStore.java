package com.amazon.rabbit.android.presentation.wayfinding.autoreasonselection;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonSelectionGuidanceStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/autoreasonselection/AutoReasonSelectionGuidanceStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "setAutoReasonSelectionGuidanceDisplayed", "", "setAutoReasonSelectionGuidanceDisplayed$app_StandaloneDefaultPermProdRelease", "isAutoReasonSelectionGuidanceDisplayed", "", "isAutoReasonSelectionGuidanceDisplayed$app_StandaloneDefaultPermProdRelease", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class AutoReasonSelectionGuidanceStore implements RabbitPreferences {
    private static final String AUTO_REASON_SELECTION_GUIDANCE_DISPLAYED = "auto_reason_selection_displayed";
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public AutoReasonSelectionGuidanceStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("AutoReasonSelectionGuidanceStore", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    public AutoReasonSelectionGuidanceStore(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final boolean isAutoReasonSelectionGuidanceDisplayed$app_StandaloneDefaultPermProdRelease() {
        return this.sharedPreferences.getBoolean(AUTO_REASON_SELECTION_GUIDANCE_DISPLAYED, false);
    }

    public final void setAutoReasonSelectionGuidanceDisplayed$app_StandaloneDefaultPermProdRelease() {
        RLog.i("AutoReasonSelectionGuidanceStore", "Setting AutoReasonSelectionGuidance displayed flag to true", (Throwable) null);
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, AUTO_REASON_SELECTION_GUIDANCE_DISPLAYED, true);
    }
}
