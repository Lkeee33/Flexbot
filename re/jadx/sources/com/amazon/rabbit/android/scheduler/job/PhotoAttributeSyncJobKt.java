package com.amazon.rabbit.android.scheduler.job;

import com.birbit.android.jobqueue.Params;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoAttributeSyncJob.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"HIGH_PRIORITY_PHOTOS_JOB_TAG", "", "ALL_PHOTOS_JOB_TAG", "HIGH_PRIORITY_PHOTOS_PARAM", "Lcom/birbit/android/jobqueue/Params;", "getHIGH_PRIORITY_PHOTOS_PARAM", "()Lcom/birbit/android/jobqueue/Params;", "ALL_PHOTOS_PARAM", "getALL_PHOTOS_PARAM", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoAttributeSyncJobKt {
    private static final String ALL_PHOTOS_JOB_TAG = "Operation_All_Photo_Attribute_Sync_Job";
    private static final Params ALL_PHOTOS_PARAM;
    private static final String HIGH_PRIORITY_PHOTOS_JOB_TAG = "Operation_High_Priority_Photo_Attribute_Sync_Job";
    private static final Params HIGH_PRIORITY_PHOTOS_PARAM;

    static {
        Params params = new Params(200);
        params.addTags(HIGH_PRIORITY_PHOTOS_JOB_TAG);
        params.singleId = HIGH_PRIORITY_PHOTOS_JOB_TAG;
        if (params.requiredNetworkType != 2) {
            params.requiredNetworkType = 1;
        }
        Intrinsics.checkNotNullExpressionValue(params, "requireNetwork(...)");
        HIGH_PRIORITY_PHOTOS_PARAM = params;
        Params params2 = new Params(100);
        params2.addTags(ALL_PHOTOS_JOB_TAG);
        params2.singleId = ALL_PHOTOS_JOB_TAG;
        if (params2.requiredNetworkType != 2) {
            params2.requiredNetworkType = 1;
        }
        Intrinsics.checkNotNullExpressionValue(params2, "requireNetwork(...)");
        ALL_PHOTOS_PARAM = params2;
    }

    public static final Params getALL_PHOTOS_PARAM() {
        return ALL_PHOTOS_PARAM;
    }

    public static final Params getHIGH_PRIORITY_PHOTOS_PARAM() {
        return HIGH_PRIORITY_PHOTOS_PARAM;
    }
}
