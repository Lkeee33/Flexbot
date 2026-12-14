package com.amazon.rabbit.android.presentation.dialog.ftux;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.presentation.dialog.FirstTimeExperience;
import com.amazon.rabbit.android.presentation.dialog.modal.FirstTimeSpotlightExperience;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirstTimeDialogStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/ftux/FirstTimeDialogStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferencesName", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "isFirstTimeFor", "", "firstTimeExperience", "Lcom/amazon/rabbit/android/presentation/dialog/FirstTimeExperience;", "firstTimeSpotlightExperience", "Lcom/amazon/rabbit/android/presentation/dialog/modal/FirstTimeSpotlightExperience;", "sharedPrefKey", "setFirstTimeFor", "resetFirstTimeFor", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FirstTimeDialogStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final String preferencesName;
    private final SharedPreferences sharedPreferences;

    @Inject
    public FirstTimeDialogStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferencesName = "firstTimeHelpSharedPrefFile";
        this.sharedPreferences = context.getSharedPreferences("firstTimeHelpSharedPrefFile", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public boolean isFirstTimeFor(FirstTimeExperience firstTimeExperience) {
        Intrinsics.checkNotNullParameter(firstTimeExperience, "firstTimeExperience");
        return isFirstTimeFor(firstTimeExperience.getSharedPrefKey());
    }

    public boolean isFirstTimeFor(FirstTimeSpotlightExperience firstTimeSpotlightExperience) {
        Intrinsics.checkNotNullParameter(firstTimeSpotlightExperience, "firstTimeSpotlightExperience");
        return isFirstTimeFor(firstTimeSpotlightExperience.getSharedPrefKey());
    }

    public boolean isFirstTimeFor(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        return this.sharedPreferences.getBoolean(sharedPrefKey, true);
    }

    public void resetFirstTimeFor(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, sharedPrefKey, true);
    }

    public void setFirstTimeFor(FirstTimeExperience firstTimeExperience) {
        Intrinsics.checkNotNullParameter(firstTimeExperience, "firstTimeExperience");
        setFirstTimeFor(firstTimeExperience.getSharedPrefKey());
    }

    public void setFirstTimeFor(FirstTimeSpotlightExperience firstTimeSpotlightExperience) {
        Intrinsics.checkNotNullParameter(firstTimeSpotlightExperience, "firstTimeSpotlightExperience");
        setFirstTimeFor(firstTimeSpotlightExperience.getSharedPrefKey());
    }

    public void setFirstTimeFor(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, sharedPrefKey, false);
    }
}
