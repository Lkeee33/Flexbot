package com.amazon.rabbit.android.accesspoints.business.elockers.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.accesspoints.R;
import com.amazon.rabbit.android.accesspoints.databinding.ViewElockerContainerLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerToolbarContainerView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/base/ELockerToolbarContainerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/amazon/rabbit/android/accesspoints/databinding/ViewElockerContainerLayoutBinding;", "getBinding", "()Lcom/amazon/rabbit/android/accesspoints/databinding/ViewElockerContainerLayoutBinding;", "statusContainer", "getStatusContainer", "()Landroid/widget/FrameLayout;", "contentContainer", "getContentContainer", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ELockerToolbarContainerView extends FrameLayout {
    private final ViewElockerContainerLayoutBinding binding;
    private final FrameLayout contentContainer;
    private final FrameLayout statusContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ELockerToolbarContainerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_elocker_container_layout, this);
        ViewElockerContainerLayoutBinding viewElockerContainerLayoutBindingInflate = ViewElockerContainerLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewElockerContainerLayoutBindingInflate, "inflate(...)");
        this.binding = viewElockerContainerLayoutBindingInflate;
        FrameLayout monitorStatusContainer = viewElockerContainerLayoutBindingInflate.monitorStatusContainer;
        Intrinsics.checkNotNullExpressionValue(monitorStatusContainer, "monitorStatusContainer");
        this.statusContainer = monitorStatusContainer;
        FrameLayout contentContainer = viewElockerContainerLayoutBindingInflate.contentContainer;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        this.contentContainer = contentContainer;
    }

    public final ViewElockerContainerLayoutBinding getBinding() {
        return this.binding;
    }

    public final FrameLayout getContentContainer() {
        return this.contentContainer;
    }

    public final FrameLayout getStatusContainer() {
        return this.statusContainer;
    }
}
