package com.amazon.rabbit.android.instacheck.bric.egregious.cleanupmodel;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.instacheck.ModelCleaner;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EgregiousDeliveryCleanUpModelInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/egregious/cleanupmodel/EgregiousDeliveryCleanUpModelInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "contract", "Lcom/amazon/rabbit/android/instacheck/bric/egregious/cleanupmodel/EgregiousDeliveryCleanUpModelContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "modelCleaner", "Lcom/amazon/rabbit/android/instacheck/ModelCleaner;", "<init>", "(Lcom/amazon/rabbit/android/instacheck/bric/egregious/cleanupmodel/EgregiousDeliveryCleanUpModelContract;Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/android/instacheck/ModelCleaner;)V", "onAttach", "", "savedState", "Landroid/os/Bundle;", "performCleanup", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EgregiousDeliveryCleanUpModelInteractor extends Interactor {
    private final EgregiousDeliveryCleanUpModelContract contract;
    private final ModelCleaner modelCleaner;
    private final TaskListener taskListener;

    public EgregiousDeliveryCleanUpModelInteractor(EgregiousDeliveryCleanUpModelContract contract, TaskListener taskListener, ModelCleaner modelCleaner) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(modelCleaner, "modelCleaner");
        this.contract = contract;
        this.taskListener = taskListener;
        this.modelCleaner = modelCleaner;
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onAttach(Bundle savedState) {
        super.onAttach(savedState);
        performCleanup();
    }

    @VisibleForTesting
    public final void performCleanup() {
        this.modelCleaner.cleanModel(this.contract.getStopId());
        this.taskListener.onCompletion(new EgregiousDeliveryCleanUpModelResult());
    }
}
