package com.amazon.rabbit.android.business.tasks.syncTRs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.tasks.Callback;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncTRsTask.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/syncTRs/SyncTRsTask;", "", "mThreadPool", "Ljava/util/concurrent/Executor;", "mSyncTRsRunnableFactory", "Lcom/amazon/rabbit/android/business/tasks/syncTRs/SyncTRsRunnableFactory;", "<init>", "(Ljava/util/concurrent/Executor;Lcom/amazon/rabbit/android/business/tasks/syncTRs/SyncTRsRunnableFactory;)V", "syncAndSequenceTRs", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/business/tasks/Callback;", "Ljava/lang/Void;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncTRsTask {
    public static final int $stable = 8;
    private final SyncTRsRunnableFactory mSyncTRsRunnableFactory;
    private final Executor mThreadPool;

    @Inject
    public SyncTRsTask(Executor mThreadPool, SyncTRsRunnableFactory mSyncTRsRunnableFactory) {
        Intrinsics.checkNotNullParameter(mThreadPool, "mThreadPool");
        Intrinsics.checkNotNullParameter(mSyncTRsRunnableFactory, "mSyncTRsRunnableFactory");
        this.mThreadPool = mThreadPool;
        this.mSyncTRsRunnableFactory = mSyncTRsRunnableFactory;
    }

    public final void syncAndSequenceTRs(Callback<Void, Void> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mThreadPool.execute(this.mSyncTRsRunnableFactory.create(callback));
    }
}
