package com.amazon.rabbit.android.dvic.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirstTimeDialogStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/dvic/util/FirstTimeDialogStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferencesName", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "lastFTUXShowedTimeDVIC", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "isFirstTimeFor", "", "sharedPrefKey", "setLastShowedTime", "milliSec", "", "getLastShowedTime", "setFirstTimeFor", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FirstTimeDialogStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final String lastFTUXShowedTimeDVIC;
    private final String preferencesName;
    private final SharedPreferences sharedPreferences;

    @Inject
    public FirstTimeDialogStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferencesName = "firstTimeHelpSharedPrefFile";
        this.sharedPreferences = context.getSharedPreferences("firstTimeHelpSharedPrefFile", 0);
        this.lastFTUXShowedTimeDVIC = "DVIC_LastFTUXShowedTime";
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public final long getLastShowedTime() {
        return this.sharedPreferences.getLong(this.lastFTUXShowedTimeDVIC, 0L);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public boolean isFirstTimeFor(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        return this.sharedPreferences.getBoolean(sharedPrefKey, true);
    }

    public void setFirstTimeFor(String sharedPrefKey) {
        Intrinsics.checkNotNullParameter(sharedPrefKey, "sharedPrefKey");
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(sharedPrefKey, false);
        editorEdit.apply();
    }

    public final void setLastShowedTime(long milliSec) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong(this.lastFTUXShowedTimeDVIC, milliSec);
        editorEdit.apply();
    }
}
