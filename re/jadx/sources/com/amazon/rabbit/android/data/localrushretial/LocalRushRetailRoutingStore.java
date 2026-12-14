package com.amazon.rabbit.android.data.localrushretial;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailRoutingStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/data/localrushretial/LocalRushRetailRoutingStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "setSelectedNavigationPackage", "", "selectedPackage", "", "setSelectedNavigationClassName", "selectedClassName", "getSelectedNavigationPackage", "getSelectedNavigationClassName", "setSkipSubsequentPickupStops", "skipSubsequentStops", "", "shouldSkipSubsequentPickupStops", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRushRetailRoutingStore implements RabbitPreferences {
    private static final String LOCALRUSH_NAV_SHARED_PREF_FILE = "local_rush_navigation_shared_prefs";
    private static final String SELECTED_CLASS_NAME = "selected_nav_class_name";
    private static final String SELECTED_NAVIGATION = "selected_nav_package";
    private static final String SKIP_SUBSEQUENT_STOPS = "skip_subsequent_stops";
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public LocalRushRetailRoutingStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(LOCALRUSH_NAV_SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public String getSelectedNavigationClassName() {
        return this.sharedPreferences.getString(SELECTED_CLASS_NAME, null);
    }

    public String getSelectedNavigationPackage() {
        return this.sharedPreferences.getString(SELECTED_NAVIGATION, null);
    }

    public void setSelectedNavigationClassName(String selectedClassName) {
        Intrinsics.checkNotNullParameter(selectedClassName, "selectedClassName");
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, SELECTED_CLASS_NAME, selectedClassName);
    }

    public void setSelectedNavigationPackage(String selectedPackage) {
        Intrinsics.checkNotNullParameter(selectedPackage, "selectedPackage");
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, SELECTED_NAVIGATION, selectedPackage);
    }

    public void setSkipSubsequentPickupStops(boolean skipSubsequentStops) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, SKIP_SUBSEQUENT_STOPS, skipSubsequentStops);
    }

    public boolean shouldSkipSubsequentPickupStops() {
        return this.sharedPreferences.getBoolean(SKIP_SUBSEQUENT_STOPS, false);
    }
}
