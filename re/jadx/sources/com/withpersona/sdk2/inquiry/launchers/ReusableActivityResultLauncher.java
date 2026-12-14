package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import com.withpersona.sdk2.inquiry.internal.InquiryFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReusableActivityResultLauncher.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReusableActivityResultLauncher<I, O> extends ActivityResultLauncher<I> {
    public final ActivityResultCallback<O> callback;
    public final ActivityResultContract<I, O> contract;
    public ActivityResultLauncher<I> currentLauncher;

    public ReusableActivityResultLauncher(ActivityResultContract<I, O> contract, ActivityResultCallback<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.contract = contract;
        this.callback = callback;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final ActivityResultContract<I, O> getContract() {
        return this.contract;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void launch(I i2, ActivityOptionsCompat activityOptionsCompat) {
        ActivityResultLauncher<I> activityResultLauncher = this.currentLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(i2, activityOptionsCompat);
        }
    }

    public final void register(InquiryFragment activityResultCaller) {
        Intrinsics.checkNotNullParameter(activityResultCaller, "activityResultCaller");
        this.currentLauncher = activityResultCaller.registerForActivityResult(this.contract, this.callback);
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void unregister() {
        ActivityResultLauncher<I> activityResultLauncher = this.currentLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
    }
}
