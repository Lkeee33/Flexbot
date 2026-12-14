package com.amazon.rabbit.android.data.sync.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.amazon.rabbit.android.data.sync.DataLifecycleEventDispatcher;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserActionBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/broadcast/UserActionBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "localBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "dataLifecycleEventDispatcher", "Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventDispatcher;", "<init>", "(Landroidx/localbroadcastmanager/content/LocalBroadcastManager;Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventDispatcher;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "registerForBroadcasts", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserActionBroadcastReceiver extends BroadcastReceiver {
    public static final int $stable = 8;
    private final DataLifecycleEventDispatcher dataLifecycleEventDispatcher;
    private final LocalBroadcastManager localBroadcastManager;

    @Inject
    public UserActionBroadcastReceiver(LocalBroadcastManager localBroadcastManager, DataLifecycleEventDispatcher dataLifecycleEventDispatcher) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(dataLifecycleEventDispatcher, "dataLifecycleEventDispatcher");
        this.localBroadcastManager = localBroadcastManager;
        this.dataLifecycleEventDispatcher = dataLifecycleEventDispatcher;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RLog.i("UserActionBroadcastReceiver", String.valueOf(intent.getAction()), (Throwable) null);
        String action = intent.getAction();
        if (action == null) {
            RLog.wtf("UserActionBroadcastReceiver", "UserAction invoked incorrectly without an action in Intent: " + intent, (Throwable) null);
            return;
        }
        switch (action.hashCode()) {
            case -2032494869:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_USER_SIGNED_IN)) {
                    this.dataLifecycleEventDispatcher.dispatchLogin();
                    break;
                }
                break;
            case -1713862727:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_USER_ON_DUTY)) {
                    this.dataLifecycleEventDispatcher.dispatchOnDuty();
                    break;
                }
                break;
            case 95049091:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_USER_OFF_DUTY)) {
                    this.dataLifecycleEventDispatcher.dispatchOffDuty();
                    break;
                }
                break;
            case 330172881:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_USER_INACTIVITY)) {
                    this.dataLifecycleEventDispatcher.dispatchUserInactive();
                    break;
                }
                break;
            case 898394999:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_WIPE_DEVICE)) {
                    this.dataLifecycleEventDispatcher.dispatchWipe();
                    break;
                }
                break;
            case 1417174600:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_USER_SIGNED_OUT)) {
                    this.dataLifecycleEventDispatcher.dispatchLogout();
                    break;
                }
                break;
            case 1451075897:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_CLEAR_CACHE)) {
                    this.dataLifecycleEventDispatcher.dispatchClearCache();
                    break;
                }
                break;
            case 1463080054:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_DEVICE_REBOOTED)) {
                    this.dataLifecycleEventDispatcher.dispatchDeregister();
                    break;
                }
                break;
            case 2080893961:
                if (action.equals(BroadcastIntentDefinitions.INTENT_ACTION_SWITCH_DEVICES)) {
                    this.dataLifecycleEventDispatcher.dispatchSwitchDevices();
                    break;
                }
                break;
        }
    }

    public final void registerForBroadcasts() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_USER_SIGNED_IN);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_USER_SIGNED_OUT);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_WIPE_DEVICE);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_USER_ON_DUTY);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_USER_OFF_DUTY);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_SWITCH_DEVICES);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_DEVICE_REBOOTED);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_USER_INACTIVITY);
        intentFilter.addAction(BroadcastIntentDefinitions.INTENT_ACTION_CLEAR_CACHE);
        this.localBroadcastManager.registerReceiver(this, intentFilter);
    }
}
