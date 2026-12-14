package com.amazon.rabbit.android.presentation.pickup.summaryscreen;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.presentation.genericstackedcontent.GenericStackedContentView;
import com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarFunctionalBuilder;
import com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarLayoutBuilder;
import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbit.pickup.pickupsummary.PickupSummaryContract;
import com.amazon.rabbit.pickup.pickupsummary.PickupSummaryInteractor;
import com.amazon.rabbit.pickup.pickupsummary.PickupSummaryView;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyPickupSummaryBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J&\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/summaryscreen/LegacyPickupSummaryBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericStackedContentView;", "Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryContract;", "<init>", "()V", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/Router;", "contract", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "toolbarListener", "Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarLayoutBuilder$Listener;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LegacyPickupSummaryBuilder implements ViewBuilder<GenericStackedContentView>, ToolbarFunctionalBuilder<PickupSummaryContract> {
    public static final int $stable = 0;

    @Inject
    public LegacyPickupSummaryBuilder() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarFunctionalBuilder, com.amazon.rabbit.platform.tasks.FunctionalBuilder
    public Router<?> build(PickupSummaryContract contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new ToolbarLayoutBuilder().build(new LegacyPickupSummaryBuilder(), contract, taskListener);
    }

    @Override // com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarFunctionalBuilder
    public Router<?> build(PickupSummaryContract contract, TaskListener taskListener, ToolbarLayoutBuilder.Listener toolbarListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new LegacyPickupSummaryRouter(contract, new PickupSummaryInteractor(contract), this, toolbarListener);
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public GenericStackedContentView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PickupSummaryView(context);
    }
}
