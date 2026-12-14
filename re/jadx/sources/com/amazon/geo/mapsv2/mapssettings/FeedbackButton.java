package com.amazon.geo.mapsv2.mapssettings;

import android.annotation.SuppressLint;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.amazon.geo.mapsv2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackButton.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/FeedbackButton;", "Landroidx/appcompat/widget/AppCompatImageView;", "container", "Landroid/view/ViewGroup;", "referenceLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "<init>", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout$LayoutParams;)V", "defaultLayoutParams", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class FeedbackButton extends AppCompatImageView {
    private static final int ADDITIONAL_MARGIN_DP = 56;
    private static final String CONTENT_DESCRIPTION = "FeedbackButton";
    private static final int MAPS_SETTINGS_BTN_SIZE_DP = 56;
    private static final String TAG = "FeedbackButton";
    private final FrameLayout.LayoutParams defaultLayoutParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackButton(ViewGroup container, FrameLayout.LayoutParams referenceLayoutParams) {
        super(container.getContext());
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(referenceLayoutParams, "referenceLayoutParams");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 56.0f, container.getResources().getDisplayMetrics());
        int iApplyDimension2 = referenceLayoutParams.bottomMargin + ((int) TypedValue.applyDimension(1, 56.0f, container.getResources().getDisplayMetrics()));
        int marginEnd = referenceLayoutParams.getMarginEnd();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.defaultLayoutParams = layoutParams;
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = iApplyDimension2;
        layoutParams.setMarginEnd(marginEnd);
        container.addView(this, layoutParams);
        setImageResource(R.drawable.feedback_suggest_edit_button);
        setTag("FeedbackButton");
        setContentDescription("FeedbackButton");
    }
}
