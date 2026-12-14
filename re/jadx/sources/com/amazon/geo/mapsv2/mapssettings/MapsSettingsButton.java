package com.amazon.geo.mapsv2.mapssettings;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.amazon.geo.mapsv2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsSettingsButton.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/MapsSettingsButton;", "Landroidx/appcompat/widget/AppCompatImageView;", "container", "Landroid/view/ViewGroup;", "isDark", "", "<init>", "(Landroid/view/ViewGroup;Z)V", "defaultLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsSettingsButton extends AppCompatImageView {
    private static final int MAPS_SETTINGS_BTN_BOTTOM_MARGIN_DP = 65;
    private static final int MAPS_SETTINGS_BTN_END_MARGIN_DP = 5;
    private static final int MAPS_SETTINGS_BTN_SIZE_DP = 56;
    private final FrameLayout.LayoutParams defaultLayoutParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapsSettingsButton(ViewGroup container, boolean z2) {
        super(container.getContext());
        Intrinsics.checkNotNullParameter(container, "container");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 56.0f, container.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 65.0f, container.getResources().getDisplayMetrics());
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 5.0f, container.getResources().getDisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension);
        this.defaultLayoutParams = layoutParams;
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = iApplyDimension2;
        layoutParams.setMarginEnd(iApplyDimension3);
        container.addView(this, layoutParams);
        if (z2) {
            setImageResource(R.drawable.ic_settings_dark);
        } else {
            setImageResource(R.drawable.maps_settings_button);
        }
        setId(R.id.maps_settings_button);
        setTag("MapsSettingsButton");
        setContentDescription("MapsSettingsButton");
    }
}
