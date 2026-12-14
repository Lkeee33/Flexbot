package com.amazon.rabbit.android.presentation.checkin.linkedhelper.linkedcheckinworkflowmanager;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.databinding.ViewLinkedCheckinWorkflowManagerBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkedCheckinWorkflowManagerView.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "progressBar", "Landroid/widget/ProgressBar;", "render", "", "viewState", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerViewState;", "render$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LinkedCheckinWorkflowManagerView extends FrameLayout {
    public static final int $stable = 8;
    private final ProgressBar progressBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedCheckinWorkflowManagerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ProgressBar simpleLoadingProgressBar = ViewLinkedCheckinWorkflowManagerBinding.inflate(LayoutInflater.from(context), this).simpleLoadingProgressBar;
        Intrinsics.checkNotNullExpressionValue(simpleLoadingProgressBar, "simpleLoadingProgressBar");
        this.progressBar = simpleLoadingProgressBar;
    }

    public final void render$app_StandaloneDefaultPermProdRelease(LinkedCheckinWorkflowManagerViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof LinkedCheckinWorkflowManagerViewState.Loading) {
            this.progressBar.setVisibility(0);
        } else {
            if (!(viewState instanceof LinkedCheckinWorkflowManagerViewState.Ready)) {
                throw new NoWhenBranchMatchedException();
            }
            this.progressBar.setVisibility(8);
        }
    }
}
