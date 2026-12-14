package com.amazon.geospatial.ui.cards;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.amazon.majixplatform.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorBarCardView.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/amazon/geospatial/ui/cards/ColorBarCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "accentBar", "Landroid/view/View;", "titleTextView", "Landroid/widget/TextView;", "contentView", "Landroid/widget/FrameLayout;", "getContentView", "()Landroid/widget/FrameLayout;", "configure", "", "title", "", "accentColor", "isEmpty", "", "Companion", "GeospatialAndroidUIComponents_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ColorBarCardView extends CardView {
    private static final float CARD_CORNER_RADIUS_DP = 4.0f;
    private static final float CARD_ELEVATION_DP = 2.0f;
    private final View accentBar;
    private final FrameLayout contentView;
    private final TextView titleTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorBarCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorBarCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorBarCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        setRadius(context.getResources().getDisplayMetrics().density * 4.0f);
        setCardElevation(context.getResources().getDisplayMetrics().density * 2.0f);
        setContentPadding(0, 0, 0, 0);
        setUseCompatPadding(true);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.maps_background_primary, typedValue, true);
        setCardBackgroundColor(typedValue.data);
        LayoutInflater.from(context).inflate(com.amazon.geospatial.ui.R.layout.color_bar_card_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(com.amazon.geospatial.ui.R.id.simple_card_accent_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.accentBar = viewFindViewById;
        View viewFindViewById2 = findViewById(com.amazon.geospatial.ui.R.id.simple_card_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.amazon.geospatial.ui.R.id.simple_card_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.contentView = (FrameLayout) viewFindViewById3;
    }

    public /* synthetic */ ColorBarCardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final void configure(String title, int accentColor) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.titleTextView.setText(title);
        this.accentBar.setBackgroundColor(accentColor);
    }

    public final FrameLayout getContentView() {
        return this.contentView;
    }

    public boolean isEmpty() {
        return false;
    }
}
