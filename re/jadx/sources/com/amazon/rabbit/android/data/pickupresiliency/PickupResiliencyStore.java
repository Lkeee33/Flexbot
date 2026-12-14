package com.amazon.rabbit.android.data.pickupresiliency;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import io.ktor.utils.io.charsets.UTFKt$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupResiliencyStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\fJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/pickupresiliency/PickupResiliencyStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPickupResiliencyCacheEligibilityStatus", "Lcom/amazon/rabbit/android/data/pickupresiliency/PickupResiliencyCacheEligibilityStatus;", "setPickupResiliencyCacheEligibilityStatus", "", "status", "clearPickupResiliencyCacheEligibilityStatus", "disableCacheEligibilityForInactiveSession", "enableCacheEligibilityForActiveSession", "disableCacheEligibilityAfterItineraryRefresh", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public class PickupResiliencyStore implements RabbitPreferences {
    private static final String CACHE_ELIGIBILITY_STATUS_KEY = "pickup_resiliency_cache_eligibility_status";
    private static final String PICKUP_RESILIENCY_SHARED_PREF_FILE = "pickup_resiliency_shared_prefs";
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public PickupResiliencyStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(PICKUP_RESILIENCY_SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        clearPickupResiliencyCacheEligibilityStatus();
    }

    public final void clearPickupResiliencyCacheEligibilityStatus() {
        this.sharedPreferences.edit().remove(CACHE_ELIGIBILITY_STATUS_KEY).apply();
        RLog.i("PickupResiliencyStore", "[PickupResiliency] Clear Cache Eligibility Status", (Throwable) null);
    }

    public final void disableCacheEligibilityAfterItineraryRefresh() {
        if (getPickupResiliencyCacheEligibilityStatus() != null) {
            setPickupResiliencyCacheEligibilityStatus(PickupResiliencyCacheEligibilityStatus.DISABLED);
            RLog.i("PickupResiliencyStore", "[PickupResiliency] Set Cache Eligibility Status to DISABLED", (Throwable) null);
        }
    }

    public final void disableCacheEligibilityForInactiveSession() {
        setPickupResiliencyCacheEligibilityStatus(PickupResiliencyCacheEligibilityStatus.DISABLED);
        RLog.i("PickupResiliencyStore", "[PickupResiliency] Set Cache Eligibility Status to DISABLED", (Throwable) null);
    }

    public final void enableCacheEligibilityForActiveSession() {
        if (getPickupResiliencyCacheEligibilityStatus() != null) {
            setPickupResiliencyCacheEligibilityStatus(PickupResiliencyCacheEligibilityStatus.ENABLED);
            RLog.i("PickupResiliencyStore", "[PickupResiliency] Set Cache Eligibility Status to ENABLED", (Throwable) null);
        }
    }

    public final PickupResiliencyCacheEligibilityStatus getPickupResiliencyCacheEligibilityStatus() {
        String string = this.sharedPreferences.getString(CACHE_ELIGIBILITY_STATUS_KEY, null);
        UTFKt$$ExternalSyntheticOutline0.m("[PickupResiliency] Get Cache Eligibility Status: ", string, "PickupResiliencyStore", (Throwable) null);
        if (string != null) {
            return PickupResiliencyCacheEligibilityStatus.valueOf(string);
        }
        return null;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    public final void setPickupResiliencyCacheEligibilityStatus(PickupResiliencyCacheEligibilityStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.sharedPreferences.edit().putString(CACHE_ELIGIBILITY_STATUS_KEY, status.name()).apply();
        UTFKt$$ExternalSyntheticOutline0.m("[PickupResiliency] Set Cache Eligibility Status to ", status.name(), "PickupResiliencyStore", (Throwable) null);
    }
}
