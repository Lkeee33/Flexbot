package com.amazon.rabbit.android.data.sync.broadcast;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.data.sync.SyncScheduler;
import com.amazon.rabbit.android.log.metrics.BatteryDrainRecorder;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class BatteryStatusBroadcastReceiver extends AbstractRabbitBroadcastReceiver {
    private static final int BATTERY_LOW = 20;
    public static final String TAG = "BatteryStatusBroadcastReceiver";
    private final BatteryDrainRecorder mBatteryDrainRecorder;
    private final SyncScheduler mSyncScheduler;

    @Inject
    public BatteryStatusBroadcastReceiver(Context context, SyncScheduler syncScheduler, BatteryDrainRecorder batteryDrainRecorder) {
        super(context);
        this.mSyncScheduler = syncScheduler;
        this.mBatteryDrainRecorder = batteryDrainRecorder;
    }

    private void manageBatteryDrainMetric(Intent intent) {
        if ("android.intent.action.ACTION_POWER_DISCONNECTED".equals(intent.getAction())) {
            this.mBatteryDrainRecorder.startNewCycle();
        } else if ("android.intent.action.ACTION_POWER_CONNECTED".equals(intent.getAction())) {
            this.mBatteryDrainRecorder.stopCurrentCycle();
        }
    }

    private void manageSyncSchedule(Intent intent) {
        if ("android.intent.action.BATTERY_LOW".equals(intent.getAction())) {
            this.mSyncScheduler.changeBatteryState(SyncScheduler.BatteryState.LOW);
        } else if ("android.intent.action.BATTERY_OKAY".equals(intent.getAction())) {
            this.mSyncScheduler.changeBatteryState(SyncScheduler.BatteryState.OK);
        } else if ("android.intent.action.ACTION_POWER_CONNECTED".equals(intent.getAction())) {
            this.mSyncScheduler.changeChargingState(SyncScheduler.ChargingState.CHARGING);
        } else if ("android.intent.action.ACTION_POWER_DISCONNECTED".equals(intent.getAction())) {
            this.mSyncScheduler.changeChargingState(SyncScheduler.ChargingState.DISCHARGING);
        } else if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
            this.mSyncScheduler.changeBatteryState((((double) intent.getIntExtra("level", -1)) / ((double) intent.getIntExtra("scale", -1))) * 100.0d < 20.0d ? SyncScheduler.BatteryState.LOW : SyncScheduler.BatteryState.OK);
        }
        int intExtra = intent.getIntExtra("plugged", -1);
        if (intExtra != -1) {
            if (intExtra == 1 || intExtra == 2 || intExtra == 4) {
                this.mSyncScheduler.changeChargingState(SyncScheduler.ChargingState.CHARGING);
            } else {
                this.mSyncScheduler.changeChargingState(SyncScheduler.ChargingState.DISCHARGING);
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.sync.broadcast.AbstractRabbitBroadcastReceiver
    public IntentFilter getIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        return intentFilter;
    }

    @Override // com.amazon.rabbit.android.data.sync.broadcast.RabbitBroadcastReceiver
    @NonNull
    public String getTag() {
        return TAG;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null && getIntentFilter().hasAction(intent.getAction())) {
            manageSyncSchedule(intent);
            manageBatteryDrainMetric(intent);
        }
    }
}
