package com.amazon.rabbit.android.darkmode.business;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitDarkModeManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH'J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH&J\b\u0010\u0011\u001a\u00020\rH&J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0018H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "", "applyDarkModeGlobally", "", "applyDarkMode", "activity", "Landroid/app/Activity;", "inflaterByTheme", "Landroid/view/LayoutInflater;", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "inflater", "lightThemeResId", "", "darkThemeResId", "updateGlobalDarkMode", "behaviour", "getGlobalDarkModePreference", "getActivityDarkMode", "getSystemDarkMode", "context", "Landroid/content/Context;", "setAllowListFlag", "enabled", "", "getAllowListFlag", "applyMaskThemeToActivity", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitDarkModeManager {

    /* JADX INFO: compiled from: RabbitDarkModeManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void applyMaskThemeToActivity(RabbitDarkModeManager rabbitDarkModeManager, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            RabbitDarkModeManager.super.applyMaskThemeToActivity(activity);
        }
    }

    void applyDarkMode(Activity activity);

    void applyDarkModeGlobally();

    default void applyMaskThemeToActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    int getActivityDarkMode(Activity activity);

    boolean getAllowListFlag();

    int getGlobalDarkModePreference();

    int getSystemDarkMode(Context context);

    LayoutInflater inflaterByTheme(Activity activity, Fragment fragment, LayoutInflater inflater);

    @Deprecated
    LayoutInflater inflaterByTheme(Activity activity, Fragment fragment, LayoutInflater inflater, int lightThemeResId, int darkThemeResId);

    void setAllowListFlag(boolean enabled);

    void updateGlobalDarkMode(int behaviour);
}
