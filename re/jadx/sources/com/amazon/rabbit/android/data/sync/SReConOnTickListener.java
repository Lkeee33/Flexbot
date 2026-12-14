package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SReConOnTickListener.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SReConOnTickListener;", "Lcom/amazon/rabbit/android/data/sync/AbstractOnTickListener;", "syncProvider", "Lcom/amazon/rabbit/android/data/sync/SyncProvider;", "context", "Landroid/content/Context;", "<init>", "(Lcom/amazon/rabbit/android/data/sync/SyncProvider;Landroid/content/Context;)V", "onTick", "", "updateLastSReConSyncTime", "getLastSReConSyncTime", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SReConOnTickListener extends AbstractOnTickListener {
    private final Context context;
    private final SyncProvider syncProvider;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String SRECON_SHARED_PREFS = "SReConOnTickListener";
    private static final String LAST_SYNC_TIMESTAMP = "LAST_SYNC_TIMESTAMP";

    /* JADX INFO: compiled from: SReConOnTickListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SReConOnTickListener$Companion;", "", "<init>", "()V", "SRECON_SHARED_PREFS", "", "kotlin.jvm.PlatformType", "getSRECON_SHARED_PREFS", "()Ljava/lang/String;", "LAST_SYNC_TIMESTAMP", "getLAST_SYNC_TIMESTAMP", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getLAST_SYNC_TIMESTAMP() {
            return SReConOnTickListener.LAST_SYNC_TIMESTAMP;
        }

        public final String getSRECON_SHARED_PREFS() {
            return SReConOnTickListener.SRECON_SHARED_PREFS;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public SReConOnTickListener(SyncProvider syncProvider, Context context) {
        Intrinsics.checkNotNullParameter(syncProvider, "syncProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        String SRECON_SHARED_PREFS2 = SRECON_SHARED_PREFS;
        Intrinsics.checkNotNullExpressionValue(SRECON_SHARED_PREFS2, "SRECON_SHARED_PREFS");
        super(context, SRECON_SHARED_PREFS2, LAST_SYNC_TIMESTAMP);
        this.syncProvider = syncProvider;
        this.context = context;
    }

    private final long getLastSReConSyncTime() {
        long j2 = this.context.getSharedPreferences(SRECON_SHARED_PREFS, 0).getLong(LAST_SYNC_TIMESTAMP, 0L);
        if (j2 != 0 && j2 <= SystemClock.elapsedRealtime()) {
            return j2;
        }
        updateLastSReConSyncTime();
        return getLastSReConSyncTime();
    }

    private final void updateLastSReConSyncTime() {
        this.context.getSharedPreferences(SRECON_SHARED_PREFS, 0).edit().putLong(LAST_SYNC_TIMESTAMP, SystemClock.elapsedRealtime()).apply();
    }

    @Override // com.amazon.rabbit.android.data.sync.AbstractOnTickListener, com.amazon.rabbit.android.data.sync.SyncSchedulerImpl.OnTickListener
    public void onTick() {
        if (SystemClock.elapsedRealtime() - getLastSReConSyncTime() > TimeUnit.MINUTES.toMillis(30L)) {
            this.syncProvider.scheduleSync(17, this.context);
            updateLastSReConSyncTime();
        }
    }
}
