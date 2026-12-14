package com.amazon.rabbit.android.chrome.adapters;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.sync.SyncProvider;
import com.amazon.rabbit.chrome.contracts.ChromeSyncProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChromeSyncProviderImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/chrome/adapters/ChromeSyncProviderImpl;", "Lcom/amazon/rabbit/chrome/contracts/ChromeSyncProvider;", "syncProvider", "Lcom/amazon/rabbit/android/data/sync/SyncProvider;", "context", "Landroid/content/Context;", "<init>", "(Lcom/amazon/rabbit/android/data/sync/SyncProvider;Landroid/content/Context;)V", "scheduleSync", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChromeSyncProviderImpl implements ChromeSyncProvider {
    public static final int $stable = 8;
    private final Context context;
    private final SyncProvider syncProvider;

    @Inject
    public ChromeSyncProviderImpl(SyncProvider syncProvider, Context context) {
        Intrinsics.checkNotNullParameter(syncProvider, "syncProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.syncProvider = syncProvider;
        this.context = context;
    }

    @Override // com.amazon.rabbit.chrome.contracts.ChromeSyncProvider
    public void scheduleSync() {
        this.syncProvider.scheduleSync(1, this.context);
    }
}
