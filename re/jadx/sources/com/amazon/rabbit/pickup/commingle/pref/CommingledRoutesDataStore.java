package com.amazon.rabbit.pickup.commingle.pref;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommingledRoutesDataStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/pref/CommingledRoutesDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "mSharedPreferences", "Landroid/content/SharedPreferences;", "saveValue", "", "key", "", "value", "getValue", "defaultValue", "getPrefKey", "pickupStage", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "getGuidanceStage", "stage", "isPrefCleared", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CommingledRoutesDataStore implements RabbitPreferences {
    private static final String AUTO_ASSIGN_COMMINGLE_PICKUP_SHARED_PREF_FILE = "auto_assign_commingle_pickup_shared_pref_file";
    private static final String GROCERY_LOADING_STAGE_PREF_KEY = "grocery_loading_stage_pref_key";
    private static final String GROCERY_PICKUP_STAGE_PREF_KEY = "grocery_pickup_stage_pref_key";
    private static final String SSD_LOADING_STAGE_PREF_KEY = "ssd_loading_stage_pref_key";
    private static final String SSD_PICKUP_STAGE_PREF_KEY = "ssd_pickup_stage_pref_key";
    private final Context context;
    private final SharedPreferences mSharedPreferences;

    @Inject
    public CommingledRoutesDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences(AUTO_ASSIGN_COMMINGLE_PICKUP_SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mSharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.mSharedPreferences);
    }

    public final Context getContext() {
        return this.context;
    }

    public final CommingledPickupStage getGuidanceStage(CommingledPickupStage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        stage.setCompletionState(CommingledPickupStage.CompletionState.valueOf(getValue(getPrefKey(stage), CommingledPickupStage.CompletionState.PENDING.toString())));
        return stage;
    }

    public final String getPrefKey(CommingledPickupStage pickupStage) {
        Intrinsics.checkNotNullParameter(pickupStage, "pickupStage");
        if (Intrinsics.areEqual(pickupStage, CommingledPickupStage.SSDGuidanceStage.INSTANCE)) {
            return SSD_PICKUP_STAGE_PREF_KEY;
        }
        if (Intrinsics.areEqual(pickupStage, CommingledPickupStage.SSDLoadingStage.INSTANCE)) {
            return SSD_LOADING_STAGE_PREF_KEY;
        }
        if (Intrinsics.areEqual(pickupStage, CommingledPickupStage.GroceryGuidanceStage.INSTANCE)) {
            return GROCERY_PICKUP_STAGE_PREF_KEY;
        }
        if (Intrinsics.areEqual(pickupStage, CommingledPickupStage.GroceryLoadingStage.INSTANCE)) {
            return GROCERY_LOADING_STAGE_PREF_KEY;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final String getValue(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = this.mSharedPreferences.getString(key, defaultValue);
        return string == null ? defaultValue : string;
    }

    public final boolean isPrefCleared() {
        return this.mSharedPreferences.getAll().isEmpty();
    }

    public final void saveValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mSharedPreferences, key, value);
    }
}
