package com.amazon.rabbit.blackbox.impl.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagStoreImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/internal/FeatureFlagStoreImpl;", "Lcom/amazon/rabbit/blackbox/impl/internal/FeatureFlagStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getPrefs", "()Landroid/content/SharedPreferences;", "setBlackboxOverrideEnabled", "", "enabled", "", "isBlackboxOverrideEnabled", "Companion", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureFlagStoreImpl implements FeatureFlagStore {
    public static final String KEY_OVERRIDE_ENABLED = "blackbox_itinerary_override_enabled";
    public static final String PREFS_NAME = "blackbox_testing_prefs";
    private final Context context;

    @Inject
    public FeatureFlagStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.amazon.rabbit.blackbox.impl.internal.FeatureFlagStore
    public boolean isBlackboxOverrideEnabled() {
        return getPrefs().getBoolean(KEY_OVERRIDE_ENABLED, false);
    }

    @Override // com.amazon.rabbit.blackbox.impl.internal.FeatureFlagStore
    public void setBlackboxOverrideEnabled(boolean enabled) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(getPrefs(), KEY_OVERRIDE_ENABLED, enabled);
    }
}
