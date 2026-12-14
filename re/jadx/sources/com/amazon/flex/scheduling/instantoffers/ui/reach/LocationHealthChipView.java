package com.amazon.flex.scheduling.instantoffers.ui.reach;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.instantoffers.reach.LocationHealthSummary;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationHealthViews.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthChipView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "copy", "Lcom/amazon/flex/scheduling/instantoffers/ui/reach/InstantOfferLocationHealthCopy;", "iconView", "Landroid/widget/ImageView;", "textView", "Lcom/amazon/meridian/text/MeridianText;", "value", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "summary", "getSummary", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "text", "", "getText", "()Ljava/lang/CharSequence;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthIcon;", "getIcon", "()Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthIcon;", "configure", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationHealthChipView extends LinearLayout {
    public static final int $stable = 8;
    private final InstantOfferLocationHealthCopy copy;
    private final ImageView iconView;
    private LocationHealthSummary summary;
    private final MeridianText textView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocationHealthChipView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationHealthChipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.copy = new InstantOfferLocationHealthCopy(context);
        setOrientation(0);
        setGravity(16);
        setBackgroundResource(R.drawable.location_health_chip_background);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.meridianSpacing300);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.meridianSpacing400);
        setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context).inflate(R.layout.location_health_chip, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.location_health_chip_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.location_health_chip_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.textView = (MeridianText) viewFindViewById2;
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.amazon.flex.scheduling.instantoffers.ui.reach.LocationHealthChipView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName("android.widget.Button");
                info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, LocationHealthChipView.this.copy.getChipAction()));
            }
        });
    }

    public /* synthetic */ LocationHealthChipView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final void configure(LocationHealthSummary summary) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        if (Intrinsics.areEqual(summary, this.summary)) {
            return;
        }
        this.summary = summary;
        String strChipText = this.copy.chipText(summary);
        this.textView.setText(strChipText);
        setContentDescription(strChipText);
        LocationHealthViewsKt.show(this.iconView, LocationHealthIcon.INSTANCE.forSummary(summary));
    }

    public final LocationHealthIcon getIcon() {
        Object tag = this.iconView.getTag();
        if (tag instanceof LocationHealthIcon) {
            return (LocationHealthIcon) tag;
        }
        return null;
    }

    public final LocationHealthSummary getSummary() {
        return this.summary;
    }

    public final CharSequence getText() {
        CharSequence text = this.textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
