package com.amazon.visualnav.internal.ui.tripsafety.cards;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.geo.routing.R;
import com.amazon.geospatial.ui.cards.ColorBarCardView;
import com.amazon.visualnav.internal.ui.tripsafety.DestinationCue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DestinationCardView.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\rH\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/visualnav/internal/ui/tripsafety/cards/DestinationCardView;", "Lcom/amazon/geospatial/ui/cards/ColorBarCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "chipContainer", "Landroid/widget/GridLayout;", "updateCues", "", "cues", "", "Lcom/amazon/visualnav/internal/ui/tripsafety/DestinationCue;", "buildChip", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "cue", "updateCardVisibility", "isEmpty", "", "Companion", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DestinationCardView extends ColorBarCardView {
    private static final String ACCENT_COLOR = "#ABD994";
    public static final int CHIPS_PER_ROW = 2;
    private final GridLayout chipContainer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DestinationCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DestinationCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationCardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.destination_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        configure(string, Color.parseColor(ACCENT_COLOR));
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.destination_card_content, (ViewGroup) getContentView(), true).findViewById(R.id.destination_card_chip_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GridLayout gridLayout = (GridLayout) viewFindViewById;
        this.chipContainer = gridLayout;
        gridLayout.setVisibility(8);
        setVisibility(8);
    }

    public /* synthetic */ DestinationCardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final View buildChip(LayoutInflater inflater, DestinationCue cue) {
        View viewInflate = inflater.inflate(R.layout.safety_cue_chip, (ViewGroup) this.chipContainer, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.GridLayout.LayoutParams");
        GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) layoutParams;
        layoutParams2.width = 0;
        layoutParams2.height = -2;
        layoutParams2.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
        viewInflate.setLayoutParams(layoutParams2);
        String string = getContext().getString(cue.getLabelRes());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.chip_icon);
        imageView.setImageResource(cue.getIconRes());
        imageView.setVisibility(0);
        imageView.setContentDescription(string);
        ((TextView) viewInflate.findViewById(R.id.chip_name)).setText(string);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final void updateCardVisibility() {
        setVisibility(this.chipContainer.getVisibility() == 0 ? 0 : 8);
    }

    @Override // com.amazon.geospatial.ui.cards.ColorBarCardView
    public boolean isEmpty() {
        return !(this.chipContainer.getVisibility() == 0);
    }

    public final void updateCues(List<? extends DestinationCue> cues) {
        Intrinsics.checkNotNullParameter(cues, "cues");
        this.chipContainer.removeAllViews();
        boolean zIsEmpty = cues.isEmpty();
        if (!zIsEmpty) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            for (DestinationCue destinationCue : cues) {
                GridLayout gridLayout = this.chipContainer;
                Intrinsics.checkNotNull(layoutInflaterFrom);
                gridLayout.addView(buildChip(layoutInflaterFrom, destinationCue));
            }
        }
        this.chipContainer.setVisibility(!zIsEmpty ? 0 : 8);
        updateCardVisibility();
    }
}
