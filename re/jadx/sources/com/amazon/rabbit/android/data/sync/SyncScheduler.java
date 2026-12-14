package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes28.dex */
public interface SyncScheduler {
    public static final int GEOTRACE_SYNC_REQUEST_CODE = 12;
    public static final int ITINERARY_REFRESH_SYNC_REQUEST_CODE = 13;
    public static final int PRIORITY_SYNC_REQUEST_CODE = 11;
    public static final int SYNC_REQUEST_CODE = 10;

    public enum BatteryState {
        LOW,
        OK
    }

    public enum ChargingState {
        CHARGING,
        DISCHARGING
    }

    public enum ConnectivityState {
        CONNECTED,
        DISCONNECTED
    }

    public enum UserState {
        ON_DUTY,
        OFF_DUTY
    }

    void cancelItineraryRefreshSyncOverrideInterval();

    void changeBatteryState(BatteryState batteryState);

    void changeChargingState(ChargingState chargingState);

    void changeConnectivityState(ConnectivityState connectivityState);

    void changeUserState(UserState userState);

    SyncIntervalType getSyncIntervalType();

    @WorkerThread
    void onTick(Context context, Intent intent);

    void reschedule();

    void rescheduleItineraryRefreshSyncOverrideInterval(int i2);

    void start();

    void stop();
}
