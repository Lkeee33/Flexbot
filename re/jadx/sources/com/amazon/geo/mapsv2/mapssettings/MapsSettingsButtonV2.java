package com.amazon.geo.mapsv2.mapssettings;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.amazon.geo.mapsv2.R;
import com.amazon.geospatial.ui.MapViewWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsSettingsButtonV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/MapsSettingsButtonV2;", "Lcom/amazon/geospatial/ui/MapViewWidget;", "container", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "defaultLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "defaultBottomMarginPx", "", "getDefaultBottomMarginPx", "()I", "setBottomMarginPx", "", "px", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsSettingsButtonV2 extends MapViewWidget {
    private static final int MAPS_SETTINGS_BTN_BOTTOM_MARGIN_DP = 82;
    private static final int MAPS_SETTINGS_BTN_END_MARGIN_DP = 16;
    private final int defaultBottomMarginPx;
    private final FrameLayout.LayoutParams defaultLayoutParams;

    /* JADX WARN: Illegal instructions before constructor call */
    public MapsSettingsButtonV2(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 82.0f, container.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, container.getResources().getDisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        this.defaultLayoutParams = layoutParams;
        layoutParams.bottomMargin = iApplyDimension;
        layoutParams.setMarginEnd(iApplyDimension2);
        layoutParams.gravity = 8388693;
        this.defaultBottomMarginPx = iApplyDimension;
        container.addView(this, layoutParams);
        setIcon(R.drawable.maps_settings_button_cog);
        setTag("MapsSettingsButton");
        setContentDescription("MapsSettingsButton");
    }

    public final int getDefaultBottomMarginPx() {
        return this.defaultBottomMarginPx;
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
