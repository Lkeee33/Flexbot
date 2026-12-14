package com.amazon.rabbit.android.chrome.observers;

import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.chrome.ChromeBaseActivity;
import com.amazon.rabbit.chrome.contracts.ChromeLocaleProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocaleThemeObserver.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u00012\u00020\u0002:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/chrome/observers/LocaleThemeObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;", "chromeLocaleProvider", "Lcom/amazon/rabbit/chrome/contracts/ChromeLocaleProvider;", "<init>", "(Lcom/amazon/rabbit/chrome/contracts/ChromeLocaleProvider;)V", "savedLocale", "", "onCreate", "", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER, "Landroidx/lifecycle/LifecycleOwner;", "saveState", "Landroid/os/Bundle;", "Companion", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocaleThemeObserver implements DefaultLifecycleObserver, SavedStateRegistry.SavedStateProvider {
    private static final String KEY_LOCALE = "locale";
    private static final String PROVIDER_KEY = "LocaleThemeObserver";
    private final ChromeLocaleProvider chromeLocaleProvider;
    private String savedLocale;

    @Inject
    public LocaleThemeObserver(ChromeLocaleProvider chromeLocaleProvider) {
        Intrinsics.checkNotNullParameter(chromeLocaleProvider, "chromeLocaleProvider");
        this.chromeLocaleProvider = chromeLocaleProvider;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ChromeBaseActivity chromeBaseActivity = owner instanceof ChromeBaseActivity ? (ChromeBaseActivity) owner : null;
        if (chromeBaseActivity == null) {
            return;
        }
        this.chromeLocaleProvider.overrideLocaleIfNeeded(chromeBaseActivity);
        SavedStateRegistry savedStateRegistry = chromeBaseActivity.getSavedStateRegistry();
        savedStateRegistry.registerSavedStateProvider(PROVIDER_KEY, this);
        Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey(PROVIDER_KEY);
        String string = bundleConsumeRestoredStateForKey != null ? bundleConsumeRestoredStateForKey.getString("locale") : null;
        String currentLocale = this.chromeLocaleProvider.getCurrentLocale();
        this.savedLocale = currentLocale;
        if (string == null || Intrinsics.areEqual(string, currentLocale)) {
            return;
        }
        this.chromeLocaleProvider.onLocaleChanged();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        bundle.putString("locale", this.savedLocale);
        return bundle;
    }
}
