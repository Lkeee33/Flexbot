package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import com.amazon.rabbit.android.scheduler.job.SyncJob;

/* JADX INFO: loaded from: classes28.dex */
public interface SyncProvider {

    @Deprecated
    public interface CheckRegisterCallback {
    }

    @Deprecated
    public interface DeregisterCallback {
    }

    @Deprecated
    public interface RegisterCallback {
    }

    @Deprecated
    public interface SynchronisedScheduleSyncCallback {
    }

    void deregisterProvider(DeregisterCallback deregisterCallback);

    boolean isRegistered(CheckRegisterCallback checkRegisterCallback);

    void registerProvider(RegisterCallback registerCallback);

    void scheduleJob(SyncJob syncJob);

    void scheduleSync(int i2, Context context);

    void scheduleSync(Context context);

    @Deprecated
    void synchronisedScheduleSync(SynchronisedScheduleSyncCallback synchronisedScheduleSyncCallback);
}
