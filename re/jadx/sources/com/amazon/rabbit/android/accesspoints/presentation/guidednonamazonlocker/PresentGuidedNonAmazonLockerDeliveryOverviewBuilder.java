package com.amazon.rabbit.android.accesspoints.presentation.guidednonamazonlocker;

import com.amazon.rabbit.android.onroad.core.presentoverview.PresentOverviewBuilder;
import com.amazon.rabbit.android.onroad.core.presentoverview.PresentOverviewContract;
import com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarLayoutBuilder;
import com.amazon.rabbit.brics.Builder;
import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentGuidedNonAmazonLockerDeliveryOverviewBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/guidednonamazonlocker/PresentGuidedNonAmazonLockerDeliveryOverviewBuilder;", "Lcom/amazon/rabbit/brics/Builder;", "<init>", "()V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/Router;", "contract", "Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentGuidedNonAmazonLockerDeliveryOverviewBuilder implements Builder {
    @Inject
    public PresentGuidedNonAmazonLockerDeliveryOverviewBuilder() {
    }

    public final Router<?> build(PresentOverviewContract contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new PresentOverviewBuilder().build(contract, taskListener, (ToolbarLayoutBuilder.Listener) null);
    }
}
