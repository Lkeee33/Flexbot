package com.amazon.rabbit.android.presentation.wayfinding.substopselection.shim;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.databinding.ViewWayfindingToolbarBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopSelectionView.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/substopselection/shim/SubstopSelectionView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "substopSelectionContainer", "getSubstopSelectionContainer$app_StandaloneDefaultPermProdRelease", "()Landroid/widget/FrameLayout;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubstopSelectionView extends FrameLayout {
    public static final int $stable = 8;
    private final FrameLayout substopSelectionContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubstopSelectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewWayfindingToolbarBinding viewWayfindingToolbarBindingInflate = ViewWayfindingToolbarBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewWayfindingToolbarBindingInflate, "inflate(...)");
        FrameLayout wayfindingContainer = viewWayfindingToolbarBindingInflate.wayfindingContainer;
        Intrinsics.checkNotNullExpressionValue(wayfindingContainer, "wayfindingContainer");
        this.substopSelectionContainer = wayfindingContainer;
    }

    /* JADX INFO: renamed from: getSubstopSelectionContainer$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final FrameLayout getSubstopSelectionContainer() {
        return this.substopSelectionContainer;
    }
}
