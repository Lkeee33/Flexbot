package com.birbit.android.jobqueue.scheduling;

import android.annotation.TargetApi;
import android.os.PersistableBundle;
import androidx.annotation.VisibleForTesting;
import java.util.UUID;

/* JADX INFO: loaded from: classes26.dex */
@TargetApi(21)
public final class FrameworkScheduler extends Scheduler {
    private static final String KEY_DEADLINE = "keyDeadline";
    private static final String KEY_DELAY = "delay";

    @VisibleForTesting
    static final String KEY_ID = "id";
    private static final String KEY_NETWORK_STATUS = "networkStatus";
    private static final String KEY_UUID = "uuid";

    @VisibleForTesting
    public static SchedulerConstraint fromBundle(PersistableBundle persistableBundle) throws Exception {
        String string = persistableBundle.getString(KEY_UUID);
        SchedulerConstraint schedulerConstraint = new SchedulerConstraint();
        schedulerConstraint.uuid = string;
        if (string == null) {
            schedulerConstraint.uuid = UUID.randomUUID().toString();
        }
        schedulerConstraint.networkStatus = persistableBundle.getInt(KEY_NETWORK_STATUS, 0);
        schedulerConstraint.delayInMs = persistableBundle.getLong(KEY_DELAY, 0L);
        if (persistableBundle.containsKey(KEY_DEADLINE)) {
            schedulerConstraint.overrideDeadlineInMs = Long.valueOf(persistableBundle.getLong(KEY_DEADLINE, Long.MAX_VALUE));
        }
        return schedulerConstraint;
    }

    @VisibleForTesting
    public static PersistableBundle toPersistentBundle(SchedulerConstraint schedulerConstraint) {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(KEY_UUID, schedulerConstraint.uuid);
        persistableBundle.putInt(KEY_NETWORK_STATUS, schedulerConstraint.networkStatus);
        persistableBundle.putLong(KEY_DELAY, schedulerConstraint.delayInMs);
        Long l2 = schedulerConstraint.overrideDeadlineInMs;
        if (l2 != null) {
            persistableBundle.putLong(KEY_DEADLINE, l2.longValue());
        }
        return persistableBundle;
    }
}
