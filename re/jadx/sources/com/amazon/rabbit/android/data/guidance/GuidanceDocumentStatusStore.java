package com.amazon.rabbit.android.data.guidance;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidanceDocumentStatusStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/guidance/GuidanceDocumentStatusStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferencesName", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "clear", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "isGuidanceDocumentProcessed", "", "suggestionId", "setGuidanceDocumentAsProcessed", "removeGuidanceDocument", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class GuidanceDocumentStatusStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final Context context;
    private final String preferencesName;
    private final SharedPreferences sharedPreferences;

    @Inject
    public GuidanceDocumentStatusStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.preferencesName = "DriverGuidanceDocumentStatusSharedPrefFile";
        this.sharedPreferences = context.getSharedPreferences("DriverGuidanceDocumentStatusSharedPrefFile", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public boolean isGuidanceDocumentProcessed(String suggestionId) {
        Intrinsics.checkNotNullParameter(suggestionId, "suggestionId");
        return this.sharedPreferences.getBoolean(suggestionId, false);
    }

    public void removeGuidanceDocument(String suggestionId) {
        Intrinsics.checkNotNullParameter(suggestionId, "suggestionId");
        this.sharedPreferences.edit().remove(suggestionId).apply();
    }

    public void setGuidanceDocumentAsProcessed(String suggestionId) {
        Intrinsics.checkNotNullParameter(suggestionId, "suggestionId");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, suggestionId, true);
    }
}
