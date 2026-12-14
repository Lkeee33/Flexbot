package com.amazon.rds.pillbadge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.icon.MeridianIcon$$ExternalSyntheticLambda0;
import com.amazon.meridian.icon.MeridianIcon$$ExternalSyntheticLambda1;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.R;
import com.amazon.rds.icon.MeridianIconExtensionKt;
import com.amazon.rds.icon.RDSIcon;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSPillBadge.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00014B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0014J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u000201J\u0010\u00102\u001a\u00020\u001a2\b\b\u0001\u00103\u001a\u00020\u001cR#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0014\u001a\n \n*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017¨\u00065"}, d2 = {"Lcom/amazon/rds/pillbadge/RDSPillBadge;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "pillBadgeLayout", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "getPillBadgeLayout", "()Landroid/widget/LinearLayout;", "pillBadgeLayout$delegate", "Lkotlin/Lazy;", "meridianIcon", "Lcom/amazon/meridian/icon/MeridianIcon;", "getMeridianIcon", "()Lcom/amazon/meridian/icon/MeridianIcon;", "meridianIcon$delegate", "meridianText", "Lcom/amazon/meridian/text/MeridianText;", "getMeridianText", "()Lcom/amazon/meridian/text/MeridianText;", "meridianText$delegate", "onSizeChanged", "", "w", "", "h", "oldw", "oldh", "setLabel", "label", "", "setLabelColor", "labelColor", "Lcom/amazon/rds/pillbadge/RDSPillBadge$LabelColor;", "setIcon", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "setRDSIcon", "rdsIcon", "Lcom/amazon/rds/icon/RDSIcon;", "setCustomIcon", "customIcon", "Landroid/graphics/drawable/Drawable;", "setIconVisibility", "visibility", "", "setColor", "argb", "LabelColor", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSPillBadge extends FrameLayout {

    /* JADX INFO: renamed from: meridianIcon$delegate, reason: from kotlin metadata */
    private final Lazy meridianIcon;

    /* JADX INFO: renamed from: meridianText$delegate, reason: from kotlin metadata */
    private final Lazy meridianText;

    /* JADX INFO: renamed from: pillBadgeLayout$delegate, reason: from kotlin metadata */
    private final Lazy pillBadgeLayout;

    /* JADX INFO: compiled from: RDSPillBadge.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rds/pillbadge/RDSPillBadge$LabelColor;", "", "value", "", "color", "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getColor", "SQUID_INK", "GRAY_O", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LabelColor {
        SQUID_INK(0, R.color.meridianSquidInk),
        GRAY_O(1, R.color.meridianGray0);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int color;
        private final int value;

        LabelColor(int i2, int i3) {
            this.value = i2;
            this.color = i3;
        }

        public static EnumEntries<LabelColor> getEntries() {
            return $ENTRIES;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RDSPillBadge.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LabelColor.values().length];
            try {
                iArr[LabelColor.SQUID_INK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LabelColor.GRAY_O.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSPillBadge(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSPillBadge(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.rdsPillBadgeStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pillBadgeLayout = LazyKt.lazy(new MeridianIcon$$ExternalSyntheticLambda0(this, 7));
        this.meridianIcon = LazyKt.lazy(new MeridianIcon$$ExternalSyntheticLambda1(this, 8));
        this.meridianText = LazyKt.lazy(new RDSPillBadge$$ExternalSyntheticLambda2(this, 0));
        LayoutInflater.from(context).inflate(R.layout.view_rds_pillbadge, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSPillBadge);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.RDSPillBadge_rdsPillBadgeLabel);
        if (string != null) {
            setLabel(string);
        }
        for (LabelColor labelColor : LabelColor.values()) {
            if (labelColor.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSPillBadge_rdsPillBadgeLabelColor, 0)) {
                setLabelColor(labelColor);
                setIconVisibility(typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSPillBadge_rdsPillBadgeIconVisible, true));
                setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.RDSPillBadge_rdsPillBadgeColor, context.getColor(R.color.meridianGreen400)));
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSPillBadge(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final MeridianIcon getMeridianIcon() {
        return (MeridianIcon) this.meridianIcon.getValue();
    }

    private final MeridianText getMeridianText() {
        return (MeridianText) this.meridianText.getValue();
    }

    private final LinearLayout getPillBadgeLayout() {
        return (LinearLayout) this.pillBadgeLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon meridianIcon_delegate$lambda$0(RDSPillBadge rDSPillBadge) {
        return (MeridianIcon) rDSPillBadge.findViewById(R.id.rds_pill_badge_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText meridianText_delegate$lambda$0(RDSPillBadge rDSPillBadge) {
        return (MeridianText) rDSPillBadge.findViewById(R.id.rds_pill_badge_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout pillBadgeLayout_delegate$lambda$0(RDSPillBadge rDSPillBadge) {
        return (LinearLayout) rDSPillBadge.findViewById(R.id.rds_pill_badge_layout);
    }

    @Override // android.view.View
    public void onSizeChanged(int w2, int h2, int oldw, int oldh) {
        super.onSizeChanged(w2, h2, oldw, oldh);
        Drawable background = getPillBadgeLayout().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) background).findDrawableByLayerId(R.id.background);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawableFindDrawableByLayerId).setCornerRadius(h2 / 2.0f);
    }

    public final void setColor(@ColorInt int argb) {
        Drawable background = getPillBadgeLayout().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) background).findDrawableByLayerId(R.id.background);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawableFindDrawableByLayerId).setColor(argb);
    }

    public final void setCustomIcon(Drawable customIcon) {
        Intrinsics.checkNotNullParameter(customIcon, "customIcon");
        getMeridianIcon().setCustomIcon(customIcon);
    }

    public final void setIcon(MeridianIcon.Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        getMeridianIcon().setIcon(icon);
    }

    public final void setIconVisibility(boolean visibility) {
        if (visibility) {
            getMeridianIcon().setVisibility(0);
            getMeridianText().setPaddingRelative(0, 0, 0, 0);
        } else {
            getMeridianIcon().setVisibility(8);
            getMeridianText().setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.rds_pill_badge_text_margin), 0, 0, 0);
        }
    }

    public final void setLabel(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        getMeridianText().setText(label);
    }

    public final void setLabelColor(LabelColor labelColor) {
        Intrinsics.checkNotNullParameter(labelColor, "labelColor");
        int i2 = WhenMappings.$EnumSwitchMapping$0[labelColor.ordinal()];
        if (i2 == 1) {
            getMeridianIcon().setTint(getContext().getColor(R.color.meridianSquidInk));
            getMeridianText().setTextColor(getContext().getColor(R.color.meridianSquidInk));
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getMeridianIcon().setTint(getContext().getColor(R.color.meridianGray0));
            getMeridianText().setTextColor(getContext().getColor(R.color.meridianGray0));
        }
    }

    public final void setRDSIcon(RDSIcon rdsIcon) {
        Intrinsics.checkNotNullParameter(rdsIcon, "rdsIcon");
        MeridianIcon meridianIcon = getMeridianIcon();
        Intrinsics.checkNotNullExpressionValue(meridianIcon, "<get-meridianIcon>(...)");
        MeridianIconExtensionKt.setRdsIcon(meridianIcon, rdsIcon);
    }
}
