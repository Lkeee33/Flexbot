package com.amazon.rabbit.android.onroad.presentation.gotolocation.spotlight;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationSpotlightGuidanceStore.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/gotolocation/spotlight/NavigationSpotlightGuidanceStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isNavigationSpotlightGuidanceDisplayed", "", "()Z", "setNavigationSpotlightGuidanceDisplayed", "", "setNavigationSpotlightGuidanceDisplayed$RabbitAndroidOnRoad_release", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationSpotlightGuidanceStore implements RabbitPreferences {
    private static final String NAVIGATION_SPOTLIGHT_GUIDANCE_DISPLAYED = "navigation_spotlight_guidance_displayed";
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public NavigationSpotlightGuidanceStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("NavigationSpotlightGuidanceStore", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    public NavigationSpotlightGuidanceStore(SharedPreferences sharedPreferences) {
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

    public final boolean isNavigationSpotlightGuidanceDisplayed() {
        return this.sharedPreferences.getBoolean(NAVIGATION_SPOTLIGHT_GUIDANCE_DISPLAYED, false);
    }

    public final void setNavigationSpotlightGuidanceDisplayed$RabbitAndroidOnRoad_release() {
        RLog.i("NavigationSpotlightGuidanceStore", "Setting NavigationSpotlightGuidance displayed flag to true", (Throwable) null);
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, NAVIGATION_SPOTLIGHT_GUIDANCE_DISPLAYED, true);
    }
}
