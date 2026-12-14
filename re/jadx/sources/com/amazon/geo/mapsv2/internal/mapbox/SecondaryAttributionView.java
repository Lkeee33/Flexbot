package com.amazon.geo.mapsv2.internal.mapbox;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.geo.mapsv2.R;
import com.facebook.react.uimanager.ViewProps;
import e.E1$$ExternalSyntheticLambda1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecondaryAttributionView.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fR\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/SecondaryAttributionView;", "Landroid/widget/FrameLayout;", "container", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "textView$delegate", "Lkotlin/Lazy;", "adjustPadding", "", ViewProps.LEFT, "", ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecondaryAttributionView extends FrameLayout {
    private static final int MARGIN_DP = 4;

    /* JADX INFO: renamed from: textView$delegate, reason: from kotlin metadata */
    private final Lazy textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondaryAttributionView(ViewGroup container) {
        super(container.getContext());
        Intrinsics.checkNotNullParameter(container, "container");
        this.textView = LazyKt.lazy(new E1$$ExternalSyntheticLambda1(this, 2));
        int iApplyDimension = (int) TypedValue.applyDimension(1, 4.0f, getContext().getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 4.0f, getContext().getResources().getDisplayMetrics());
        View.inflate(getContext(), R.layout.secondary_attribuition_view, this);
        setVisibility(4);
        getTextView().setText(getContext().getText(R.string.here_attribution));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, iApplyDimension2, iApplyDimension);
        layoutParams.gravity = 8388693;
        layoutParams.setLayoutDirection(0);
        container.addView(this, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView textView_delegate$lambda$0(SecondaryAttributionView secondaryAttributionView) {
        return (TextView) secondaryAttributionView.findViewById(R.id.secondary_attribution_text);
    }

    public final void adjustPadding(int left, int top, int right, int bottom) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(left, top, right, bottom);
        setLayoutParams(layoutParams2);
    }

    public final TextView getTextView() {
        Object value = this.textView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }
}
