package com.amazon.geo.mapsv2.mapssettings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.amazon.geo.mapsv2.R;
import com.amazon.geospatial.ui.MapViewWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackButtonV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/FeedbackButtonV2;", "Lcom/amazon/geospatial/ui/MapViewWidget;", "container", "Landroid/view/ViewGroup;", "referenceLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "<init>", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout$LayoutParams;)V", "defaultLayoutParams", "setBottomMarginPx", "", "px", "", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class FeedbackButtonV2 extends MapViewWidget {
    private static final String CONTENT_DESCRIPTION = "FeedbackButton";
    private static final int FEEDBACK_BTN_BOTTOM_MARGIN_DP = 65;
    private static final int FEEDBACK_BTN_END_MARGIN_DP = 16;
    private static final String TAG = "FeedbackButton";
    private final FrameLayout.LayoutParams defaultLayoutParams;

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedbackButtonV2(ViewGroup container, FrameLayout.LayoutParams referenceLayoutParams) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(referenceLayoutParams, "referenceLayoutParams");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        int iApplyDimension = referenceLayoutParams.bottomMargin + ((int) TypedValue.applyDimension(1, 65.0f, container.getResources().getDisplayMetrics()));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        this.defaultLayoutParams = layoutParams;
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = iApplyDimension;
        layoutParams.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, container.getResources().getDisplayMetrics()));
        container.addView(this, layoutParams);
        setImageResource(R.drawable.feedback_suggest_edit_icon);
        setTag("FeedbackButton");
        setContentDescription("FeedbackButton");
    }

    public final void setBottomMarginPx(int px) {
        FrameLayout.LayoutParams layoutParams = this.defaultLayoutParams;
        if (layoutParams.bottomMargin == px) {
            return;
        }
        layoutParams.bottomMargin = px;
        setLayoutParams(layoutParams);
    }
}
