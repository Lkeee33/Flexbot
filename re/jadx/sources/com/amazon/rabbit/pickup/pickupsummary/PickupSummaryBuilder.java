package com.amazon.rabbit.pickup.pickupsummary;

import android.content.Context;
import android.view.ViewGroup;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.presentation.genericstackedcontent.GenericStackedContentView;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbit.pickup.pickupsummaryextension.PickupSummaryRefactorView;
import com.amazon.rabbit.platform.tasks.FunctionalBuilder;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryBuilder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericStackedContentView;", "Lcom/amazon/rabbit/platform/tasks/FunctionalBuilder;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryExtensionContract;", "<init>", "()V", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryRouter;", "contract", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PickupSummaryBuilder implements ViewBuilder<GenericStackedContentView>, FunctionalBuilder<PickupSummaryExtensionContract> {
    @Inject
    public PickupSummaryBuilder() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.tasks.FunctionalBuilder
    public PickupSummaryRouter build(PickupSummaryExtensionContract contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new PickupSummaryRouter(contract, new PickupSummaryInteractor(contract), this, taskListener);
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public GenericStackedContentView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PickupSummaryRefactorView(context);
    }
}
