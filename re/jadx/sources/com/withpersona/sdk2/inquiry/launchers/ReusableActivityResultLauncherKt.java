package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReusableActivityResultLauncher.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReusableActivityResultLauncherKt {
    public static final <I, O> ReusableActivityResultLauncher<I, O> createLauncherForActivityResult(ActivityResultContract<I, O> contract, ActivityResultCallback<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new ReusableActivityResultLauncher<>(contract, callback);
    }
}
