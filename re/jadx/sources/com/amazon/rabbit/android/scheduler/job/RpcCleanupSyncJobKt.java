package com.amazon.rabbit.android.scheduler.job;

import com.birbit.android.jobqueue.Params;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RpcCleanupSyncJob.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"RPC_CLEANUP_JOB_TAG", "", "RPC_PHOTOS_PARAM", "Lcom/birbit/android/jobqueue/Params;", "getRPC_PHOTOS_PARAM", "()Lcom/birbit/android/jobqueue/Params;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RpcCleanupSyncJobKt {
    private static final String RPC_CLEANUP_JOB_TAG = "Operation_Rpc_Photos_Cleanup_Job";
    private static final Params RPC_PHOTOS_PARAM;

    static {
        Params params = new Params(100);
        params.addTags(RPC_CLEANUP_JOB_TAG);
        params.singleId = RPC_CLEANUP_JOB_TAG;
        if (params.requiredNetworkType != 2) {
            params.requiredNetworkType = 1;
        }
        Intrinsics.checkNotNullExpressionValue(params, "requireNetwork(...)");
        RPC_PHOTOS_PARAM = params;
    }

    public static final Params getRPC_PHOTOS_PARAM() {
        return RPC_PHOTOS_PARAM;
    }
}
