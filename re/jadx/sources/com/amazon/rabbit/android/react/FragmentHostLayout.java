package com.amazon.rabbit.android.react;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RenderSynchronizer$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: FragmentHostLayout.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/react/FragmentHostLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "requestLayout", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FragmentHostLayout extends FrameLayout {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentHostLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLayout$lambda$0(FragmentHostLayout fragmentHostLayout) {
        fragmentHostLayout.measure(View.MeasureSpec.makeMeasureSpec(fragmentHostLayout.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(fragmentHostLayout.getHeight(), 1073741824));
        fragmentHostLayout.layout(fragmentHostLayout.getLeft(), fragmentHostLayout.getTop(), fragmentHostLayout.getRight(), fragmentHostLayout.getBottom());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(new RenderSynchronizer$$ExternalSyntheticLambda2(this, 5));
    }
}
