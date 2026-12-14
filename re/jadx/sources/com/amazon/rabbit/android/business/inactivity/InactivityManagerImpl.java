package com.amazon.rabbit.android.business.inactivity;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.data.sync.broadcast.BroadcastIntentDefinitions;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbit.android.util.ApplicationUtils;
import com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate;
import com.amazon.transportercommon.model.CompanyType;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class InactivityManagerImpl implements InactivityManager {
    private static final String ALARM_IPC_THREAD_NAME = "InactivityAlarmIpc";
    private static final String COUNTER_ALARM_IPC_CANCEL_FAILURE = "InactivityAlarmIpcCancelFailure";
    private static final String COUNTER_ALARM_IPC_CREATE_FAILURE = "InactivityAlarmIpcCreateFailure";
    private static final String COUNTER_ALARM_IPC_REARM_FAILURE = "InactivityAlarmIpcRearmFailure";
    private static final String METRIC_OPERATION_ALARM_IPC = "InactivityAlarmIpc";
    private static final String RABBIT_INACTIVITY_FILE_TAG = "RabbitInactivityFile";
    private static final String RABBIT_INACTIVITY_STATUS = "RabbitInactivityStatus";
    private static final String TAG = "InactivityManagerImpl";
    private final Executor mAlarmIpcExecutor;
    protected final AlarmManager mAlarmManager;
    protected final ConnectedDevicesGate mConnectedDevicesGate;
    protected final Context mContext;
    private PendingIntent mInactivityBroadcastIntent;
    protected final TransporterAttributeStore mTransporterAttributeStore;

    @Inject
    public InactivityManagerImpl(Context context, AlarmManager alarmManager, TransporterAttributeStore transporterAttributeStore, ConnectedDevicesGate connectedDevicesGate) {
        this(context, alarmManager, transporterAttributeStore, connectedDevicesGate, Executors.newSingleThreadExecutor(new InactivityManagerImpl$$ExternalSyntheticLambda0()));
    }

    @VisibleForTesting
    public InactivityManagerImpl(Context context, AlarmManager alarmManager, TransporterAttributeStore transporterAttributeStore, ConnectedDevicesGate connectedDevicesGate, Executor executor) {
        this.mContext = context;
        this.mAlarmManager = alarmManager;
        this.mTransporterAttributeStore = transporterAttributeStore;
        this.mConnectedDevicesGate = connectedDevicesGate;
        this.mAlarmIpcExecutor = executor;
        final long inactivityTimeInterval = getInactivityTimeInterval();
        executor.execute(new Runnable() { // from class: com.amazon.rabbit.android.business.inactivity.InactivityManagerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$1(inactivityTimeInterval);
            }
        });
    }

    private PendingIntent createInactivityBroadcastIntent(long j2) {
        Intent intent = new Intent(this.mContext, (Class<?>) InactivityBroadcastReceiver.class);
        intent.putExtra(InactivityManager.RABBIT_INACTIVITY_INTERVAL, j2);
        intent.setAction(BroadcastIntentDefinitions.INTENT_ACTION_INACTIVITY_LOGOUT_STARTED);
        return PendingIntent.getBroadcast(this.mContext, 0, intent, ApplicationUtils.getPendingIntentFlags(134217728));
    }

    private long getInactivityTimeInterval() {
        return (CompanyType.MM_CARRIER.equals(this.mTransporterAttributeStore.getTransporterType()) || this.mConnectedDevicesGate.isEnabledAndConnected()) ? InactivityManager.MIDDLE_MILE_INACTIVITY_TIME_INTERVAL : InactivityManager.EXTENDED_INACTIVITY_TIME_INTERVAL;
    }

    private SharedPreferences getSharedPrefs() {
        return this.mContext.getSharedPreferences(RABBIT_INACTIVITY_FILE_TAG, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelInactivityBroadcast$3() {
        try {
            PendingIntent pendingIntent = this.mInactivityBroadcastIntent;
            if (pendingIntent != null) {
                this.mAlarmManager.cancel(pendingIntent);
            }
        } catch (Throwable th) {
            recordAlarmIpcFailure("cancel the inactivity auto-logout alarm", COUNTER_ALARM_IPC_CANCEL_FAILURE, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$new$0(Runnable runnable) {
        return new Thread(runnable, "InactivityAlarmIpc");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(long j2) {
        try {
            this.mInactivityBroadcastIntent = createInactivityBroadcastIntent(j2);
        } catch (Throwable th) {
            recordAlarmIpcFailure("create the initial inactivity auto-logout PendingIntent", COUNTER_ALARM_IPC_CREATE_FAILURE, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetInactivityBroadcast$2(long j2) {
        try {
            PendingIntent pendingIntent = this.mInactivityBroadcastIntent;
            if (pendingIntent != null) {
                this.mAlarmManager.cancel(pendingIntent);
            }
            this.mInactivityBroadcastIntent = createInactivityBroadcastIntent(j2);
            this.mAlarmManager.set(2, SystemClock.elapsedRealtime() + j2, this.mInactivityBroadcastIntent);
        } catch (Throwable th) {
            recordAlarmIpcFailure("re-arm the inactivity auto-logout alarm", COUNTER_ALARM_IPC_REARM_FAILURE, th);
        }
    }

    private static void recordAlarmIpcFailure(String str, String str2, Throwable th) {
        RLog.e(TAG, "Failed to " + str, th);
        MetricEvent metricEventCreateEvent = Metrics.createEvent("InactivityAlarmIpc");
        metricEventCreateEvent.addCounter(str2, 1.0d);
        Metrics.record(metricEventCreateEvent);
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }

    @Override // com.amazon.rabbit.android.business.inactivity.InactivityManager
    public void cancelInactivityBroadcast() {
        this.mAlarmIpcExecutor.execute(new Runnable() { // from class: com.amazon.rabbit.android.business.inactivity.InactivityManagerImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$cancelInactivityBroadcast$3();
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.inactivity.InactivityManager
    public boolean isInactivityTimePassed() {
        return getSharedPrefs().getBoolean(RABBIT_INACTIVITY_STATUS, false);
    }

    @Override // com.amazon.rabbit.android.business.inactivity.InactivityManager
    public void resetInactivityBroadcast() {
        RLog.i(TAG, "resetInactivityBroadcast");
        final long inactivityTimeInterval = getInactivityTimeInterval();
        this.mAlarmIpcExecutor.execute(new Runnable() { // from class: com.amazon.rabbit.android.business.inactivity.InactivityManagerImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$resetInactivityBroadcast$2(inactivityTimeInterval);
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.inactivity.InactivityManager
    public void setInactivityStatus(boolean z2) {
        Parser$Builder$$ExternalSyntheticLambda0.m("setInactivityStatus: ", TAG, z2);
        AppLaunchChecker$$ExternalSyntheticOutline0.m(getSharedPrefs(), RABBIT_INACTIVITY_STATUS, z2);
    }
}
