package com.amazon.rabbit.android.scheduler.job;

import com.birbit.android.jobqueue.Params;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerGroupedCheckoutSyncJob.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ELOCKER_GRC_JOB_TAG", "", "GRC_PARAM", "Lcom/birbit/android/jobqueue/Params;", "getGRC_PARAM", "()Lcom/birbit/android/jobqueue/Params;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ELockerGroupedCheckoutSyncJobKt {
    private static final String ELOCKER_GRC_JOB_TAG = "Operation_ELocker_Grc_Job";
    private static final Params GRC_PARAM;

    static {
        Params params = new Params(200);
        params.addTags(ELOCKER_GRC_JOB_TAG);
        params.singleId = ELOCKER_GRC_JOB_TAG;
        Intrinsics.checkNotNullExpressionValue(params, "singleInstanceBy(...)");
        GRC_PARAM = params;
    }

    public static final Params getGRC_PARAM() {
        return GRC_PARAM;
    }
}
