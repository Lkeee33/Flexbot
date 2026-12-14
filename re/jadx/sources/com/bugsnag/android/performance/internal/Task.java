package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface Task {

    /* JADX INFO: compiled from: Worker.kt */
    public static final class DefaultImpls {
        public static void onAttach(Task task, Worker worker) {
            Intrinsics.checkNotNullParameter(worker, "worker");
        }

        public static void onDetach(Task task, Worker worker) {
            Intrinsics.checkNotNullParameter(worker, "worker");
        }
    }

    boolean execute();

    void onAttach(Worker worker);

    void onDetach(Worker worker);
}
