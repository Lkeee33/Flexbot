package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteworkflowmanager;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.amxl.onroad.databinding.ViewWasteWorkflowManagerBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteWorkflowManagerView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/amazon/rabbit/android/amxl/onroad/databinding/ViewWasteWorkflowManagerBinding;", "render", "", "viewState", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState;", "render$RabbitAMXLOnroad_Kotlin_release", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WasteWorkflowManagerView extends FrameLayout {
    private final ViewWasteWorkflowManagerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WasteWorkflowManagerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewWasteWorkflowManagerBinding viewWasteWorkflowManagerBindingInflate = ViewWasteWorkflowManagerBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewWasteWorkflowManagerBindingInflate, "inflate(...)");
        this.binding = viewWasteWorkflowManagerBindingInflate;
    }

    public final void render$RabbitAMXLOnroad_Kotlin_release(WasteWorkflowManagerViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof WasteWorkflowManagerViewState.Loading) {
            this.binding.simpleLoadingProgressBar.setVisibility(0);
        } else {
            if (!(viewState instanceof WasteWorkflowManagerViewState.Ready)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.simpleLoadingProgressBar.setVisibility(8);
        }
    }
}
