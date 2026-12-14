package com.amazon.rabbit.android.data.busey;

import android.os.AsyncTask;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.sync.DataSyncFailedException;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.MetricKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BuseyAsyncTask extends AsyncTask {
    public static final String TAG = "BuseyAsyncTask";
    private static List<BuseyCallback> callbacks;
    private final BuseySyncManager mBuseySyncManager;
    private BuseySyncTypes mBuseySyncType;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.data.busey.BuseyAsyncTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$data$busey$BuseyAsyncTask$BuseySyncTypes;

        static {
            int[] iArr = new int[BuseySyncTypes.values().length];
            $SwitchMap$com$amazon$rabbit$android$data$busey$BuseyAsyncTask$BuseySyncTypes = iArr;
            try {
                iArr[BuseySyncTypes.FetchWorkingSchedule.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$data$busey$BuseyAsyncTask$BuseySyncTypes[BuseySyncTypes.FetchWorkingScheduleOnSubstitute.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum BuseySyncTypes {
        FetchWorkingSchedule,
        FetchWorkingScheduleOnSubstitute
    }

    public BuseyAsyncTask(BuseySyncManager buseySyncManager, BuseySyncTypes buseySyncTypes) {
        this.mBuseySyncManager = buseySyncManager;
        this.mBuseySyncType = buseySyncTypes;
    }

    public static void deregisterCallback(BuseyCallback buseyCallback) {
        List<BuseyCallback> list = callbacks;
        if (list == null || buseyCallback == null) {
            return;
        }
        list.remove(buseyCallback);
    }

    public static void registerCallback(BuseyCallback buseyCallback) {
        if (callbacks == null) {
            callbacks = new LinkedList();
        }
        if (buseyCallback != null) {
            callbacks.add(buseyCallback);
        }
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        try {
            int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$data$busey$BuseyAsyncTask$BuseySyncTypes[this.mBuseySyncType.ordinal()];
            if (i2 == 1) {
                this.mBuseySyncManager.fetchWorkingSchedule(Metrics.createEvent(MetricKeys.OPERATION_GET_SCHEDULED_ASSIGNMENT));
            } else if (i2 == 2) {
                this.mBuseySyncManager.fetchWorkingScheduleOnSubstitute(Metrics.createEvent(MetricKeys.OPERATION_GET_SCHEDULED_ASSIGNMENT));
            }
            return Boolean.TRUE;
        } catch (NetworkFailureException e2) {
            RLog.e(TAG, e2.getMessage());
            return Boolean.FALSE;
        } catch (DataSyncFailedException e3) {
            RLog.e(TAG, e3.getMessage());
            return Boolean.FALSE;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        List<BuseyCallback> list = callbacks;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (BuseyCallback buseyCallback : callbacks) {
            if (buseyCallback.isEqual(this.mBuseySyncType)) {
                buseyCallback.fetchResults(((Boolean) obj).booleanValue());
            }
        }
    }
}
