package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractOnTickListener.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/AbstractOnTickListener;", "Lcom/amazon/rabbit/android/data/sync/SyncSchedulerImpl$OnTickListener;", "context", "Landroid/content/Context;", "sharedPrefsName", "", "lastSyncTimestamp", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "onTick", "", "updateLastSyncTime", "lastSyncTime", "", "getLastSyncTime", "()J", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractOnTickListener implements SyncSchedulerImpl.OnTickListener {
    public static final int $stable = 8;
    private final Context context;
    private final String lastSyncTimestamp;
    private final String sharedPrefsName;

    public AbstractOnTickListener(Context context, String sharedPrefsName, String lastSyncTimestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPrefsName, "sharedPrefsName");
        Intrinsics.checkNotNullParameter(lastSyncTimestamp, "lastSyncTimestamp");
        this.context = context;
        this.sharedPrefsName = sharedPrefsName;
        this.lastSyncTimestamp = lastSyncTimestamp;
    }

    public final long getLastSyncTime() {
        long j2 = this.context.getSharedPreferences(this.sharedPrefsName, 0).getLong(this.lastSyncTimestamp, 0L);
        if (j2 != 0 && j2 <= SystemClock.elapsedRealtime()) {
            return j2;
        }
        updateLastSyncTime();
        return getLastSyncTime();
    }

    @Override // com.amazon.rabbit.android.data.sync.SyncSchedulerImpl.OnTickListener
    public abstract void onTick();

    public final void updateLastSyncTime() {
        this.context.getSharedPreferences(this.sharedPrefsName, 0).edit().putLong(this.lastSyncTimestamp, SystemClock.elapsedRealtime()).apply();
    }
}
