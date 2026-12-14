package com.amazon.rabbit.android.scheduler.job;

import com.birbit.android.jobqueue.Params;
import kotlin.Metadata;

/* JADX INFO: compiled from: RegisterTransporterForNewsfeedJob.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"JOB_TAG", "", "PARAMS", "Lcom/birbit/android/jobqueue/Params;", "kotlin.jvm.PlatformType", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RegisterTransporterForNewsfeedJobKt {
    private static final String JOB_TAG = "Operation_Sync_RegisterTransporterForNewsfeed";
    private static final Params PARAMS;

    static {
        Params params = new Params(300);
        params.addTags(JOB_TAG);
        params.singleId = JOB_TAG;
        PARAMS = params;
    }
}
