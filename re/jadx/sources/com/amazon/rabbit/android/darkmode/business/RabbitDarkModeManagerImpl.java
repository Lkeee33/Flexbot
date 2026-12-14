package com.amazon.rabbit.android.darkmode.business;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.darkmode.R;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitDarkModeManagerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J0\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\u0011H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManagerImpl;", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "<init>", "()V", "mDarkModeStore", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeStore;", "getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease", "()Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeStore;", "setMDarkModeStore$RabbitAndroidDarkMode_ProdRelease", "(Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeStore;)V", "darkModeProvider", "Lcom/amazon/rabbit/android/darkmode/business/DarkModeProvider;", "getDarkModeProvider$RabbitAndroidDarkMode_ProdRelease", "()Lcom/amazon/rabbit/android/darkmode/business/DarkModeProvider;", "setDarkModeProvider$RabbitAndroidDarkMode_ProdRelease", "(Lcom/amazon/rabbit/android/darkmode/business/DarkModeProvider;)V", "rabbitLightTheme", "", "rabbitDarkTheme", "applyDarkModeGlobally", "", "applyDarkMode", "activity", "Landroid/app/Activity;", "inflaterByTheme", "Landroid/view/LayoutInflater;", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "inflater", "lightThemeResId", "darkThemeResId", "updateGlobalDarkMode", "behaviour", "getGlobalDarkModePreference", "setAllowListFlag", "enabled", "", "getAllowListFlag", "getActivityDarkMode", "getSystemDarkMode", "context", "Landroid/content/Context;", "applyMaskThemeToActivity", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitDarkModeManagerImpl implements RabbitDarkModeManager {

    @Inject
    public DarkModeProvider darkModeProvider;

    @Inject
    public RabbitDarkModeStore mDarkModeStore;
    private final int rabbitLightTheme = R.style.MeridianThemeIndigoLightNoParent;
    private final int rabbitDarkTheme = R.style.MeridianThemeIndigoDarkNoParent;

    @Inject
    public RabbitDarkModeManagerImpl() {
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public void applyDarkMode(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public void applyDarkModeGlobally() {
        AppCompatDelegate.setDefaultNightMode(getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease().getDarkModeBehaviour());
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public void applyMaskThemeToActivity(Activity activity) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int globalDarkModePreference = getGlobalDarkModePreference();
        if (globalDarkModePreference == 1) {
            i2 = this.rabbitLightTheme;
        } else if (globalDarkModePreference != 2) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            i2 = getSystemDarkMode(applicationContext) == 2 ? this.rabbitDarkTheme : this.rabbitLightTheme;
        } else {
            i2 = this.rabbitDarkTheme;
        }
        activity.getTheme().applyStyle(i2, true);
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public int getActivityDarkMode(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (activity.getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 1;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public boolean getAllowListFlag() {
        return getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease().getAllowListFlag();
    }

    public final DarkModeProvider getDarkModeProvider$RabbitAndroidDarkMode_ProdRelease() {
        DarkModeProvider darkModeProvider = this.darkModeProvider;
        if (darkModeProvider != null) {
            return darkModeProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("darkModeProvider");
        return null;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public int getGlobalDarkModePreference() {
        return getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease().getDarkModeBehaviour();
    }

    public final RabbitDarkModeStore getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease() {
        RabbitDarkModeStore rabbitDarkModeStore = this.mDarkModeStore;
        if (rabbitDarkModeStore != null) {
            return rabbitDarkModeStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDarkModeStore");
        return null;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public int getSystemDarkMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 1;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public LayoutInflater inflaterByTheme(Activity activity, Fragment fragment, LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public LayoutInflater inflaterByTheme(Activity activity, Fragment fragment, LayoutInflater inflater, int lightThemeResId, int darkThemeResId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public void setAllowListFlag(boolean enabled) {
        getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease().setAllowListFlag(enabled);
    }

    public final void setDarkModeProvider$RabbitAndroidDarkMode_ProdRelease(DarkModeProvider darkModeProvider) {
        Intrinsics.checkNotNullParameter(darkModeProvider, "<set-?>");
        this.darkModeProvider = darkModeProvider;
    }

    public final void setMDarkModeStore$RabbitAndroidDarkMode_ProdRelease(RabbitDarkModeStore rabbitDarkModeStore) {
        Intrinsics.checkNotNullParameter(rabbitDarkModeStore, "<set-?>");
        this.mDarkModeStore = rabbitDarkModeStore;
    }

    @Override // com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager
    public void updateGlobalDarkMode(int behaviour) {
        getMDarkModeStore$RabbitAndroidDarkMode_ProdRelease().setDarkModeBehaviour(behaviour);
        applyDarkModeGlobally();
    }
}
