package com.amazon.rabbit.android.data.sync.broadcast;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.data.localrushretial.LocalRushRetailRoutingStore;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushIntentBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/broadcast/LocalRushIntentBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "localRushRetailRoutingStore", "Lcom/amazon/rabbit/android/data/localrushretial/LocalRushRetailRoutingStore;", "getLocalRushRetailRoutingStore", "()Lcom/amazon/rabbit/android/data/localrushretial/LocalRushRetailRoutingStore;", "setLocalRushRetailRoutingStore", "(Lcom/amazon/rabbit/android/data/localrushretial/LocalRushRetailRoutingStore;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRushIntentBroadcastReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    @Inject
    public LocalRushRetailRoutingStore localRushRetailRoutingStore;

    public LocalRushIntentBroadcastReceiver() {
        DaggerAndroid.inject(this);
    }

    public final LocalRushRetailRoutingStore getLocalRushRetailRoutingStore() {
        LocalRushRetailRoutingStore localRushRetailRoutingStore = this.localRushRetailRoutingStore;
        if (localRushRetailRoutingStore != null) {
            return localRushRetailRoutingStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("localRushRetailRoutingStore");
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ComponentName componentName = intent != null ? (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT") : null;
        if (componentName != null) {
            RLog.i("LocalRushIntentBroadcastReceiver", "Selected app for intent out " + componentName.getPackageName(), (Throwable) null);
            LocalRushRetailRoutingStore localRushRetailRoutingStore = getLocalRushRetailRoutingStore();
            String packageName = componentName.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            localRushRetailRoutingStore.setSelectedNavigationPackage(packageName);
            LocalRushRetailRoutingStore localRushRetailRoutingStore2 = getLocalRushRetailRoutingStore();
            String className = componentName.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            localRushRetailRoutingStore2.setSelectedNavigationClassName(className);
        }
    }

    public final void setLocalRushRetailRoutingStore(LocalRushRetailRoutingStore localRushRetailRoutingStore) {
        Intrinsics.checkNotNullParameter(localRushRetailRoutingStore, "<set-?>");
        this.localRushRetailRoutingStore = localRushRetailRoutingStore;
    }
}
