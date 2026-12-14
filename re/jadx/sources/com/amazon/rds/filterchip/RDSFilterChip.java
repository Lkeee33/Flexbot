package com.amazon.rds.filterchip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda6;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda7;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda8;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import com.amazon.rds.icon.MeridianIconExtensionKt;
import com.amazon.rds.icon.RDSIcon;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSFilterChip.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001-B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0014J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010(\u001a\u00020\u001eJ\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001cJ\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0016\u001a\n \f*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/amazon/rds/filterchip/RDSFilterChip;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "filterChipType", "Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;)V", "filterChipLayout", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "getFilterChipLayout", "()Landroid/widget/LinearLayout;", "filterChipLayout$delegate", "Lkotlin/Lazy;", "meridianText", "Lcom/amazon/meridian/text/MeridianText;", "getMeridianText", "()Lcom/amazon/meridian/text/MeridianText;", "meridianText$delegate", "meridianIcon", "Lcom/amazon/meridian/icon/MeridianIcon;", "getMeridianIcon", "()Lcom/amazon/meridian/icon/MeridianIcon;", "meridianIcon$delegate", "filterChipListener", "Lcom/amazon/rds/filterchip/RDSFilterChipClickListener;", "onSizeChanged", "", "w", "", "h", "oldw", "oldh", "setLabel", "label", "", "setFilterChipType", "resetFilterChip", "setOnFilterChipClickListener", "listener", "updateFilterChipIcon", "updateFilterChipAction", "FilterChipType", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSFilterChip extends FrameLayout {

    /* JADX INFO: renamed from: filterChipLayout$delegate, reason: from kotlin metadata */
    private final Lazy filterChipLayout;
    private RDSFilterChipClickListener filterChipListener;
    private FilterChipType filterChipType;

    /* JADX INFO: renamed from: meridianIcon$delegate, reason: from kotlin metadata */
    private final Lazy meridianIcon;

    /* JADX INFO: renamed from: meridianText$delegate, reason: from kotlin metadata */
    private final Lazy meridianText;

    /* JADX INFO: compiled from: RDSFilterChip.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", TripSafetyMetricConstants.DISMISS_SOURCE_CLOSE, "SELECT", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FilterChipType {
        CLOSE(0),
        SELECT(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        FilterChipType(int i2) {
            this.value = i2;
        }

        public static EnumEntries<FilterChipType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RDSFilterChip.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilterChipType.values().length];
            try {
                iArr[FilterChipType.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterChipType.SELECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSFilterChip(Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSFilterChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSFilterChip(Context context, AttributeSet attributeSet, FilterChipType filterChipType) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterChipType, "filterChipType");
        this.filterChipType = filterChipType;
        this.filterChipLayout = LazyKt.lazy(new MeridianAlert$$ExternalSyntheticLambda6(this, 9));
        this.meridianText = LazyKt.lazy(new MeridianAlert$$ExternalSyntheticLambda7(this, 10));
        this.meridianIcon = LazyKt.lazy(new MeridianAlert$$ExternalSyntheticLambda8(this, 12));
        LayoutInflater.from(context).inflate(R.layout.view_rds_filterchip, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSFilterChip);
        float dimension = typedArrayObtainStyledAttributes.getResources().getDimension(R.dimen.rds_filter_chip_padding_left);
        float dimension2 = typedArrayObtainStyledAttributes.getResources().getDimension(R.dimen.rds_filter_chip_padding_top);
        float dimension3 = typedArrayObtainStyledAttributes.getResources().getDimension(R.dimen.rds_filter_chip_padding_right);
        float dimension4 = typedArrayObtainStyledAttributes.getResources().getDimension(R.dimen.rds_filter_chip_padding_bottom);
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            getFilterChipLayout().setPadding((int) dimension3, (int) dimension2, (int) dimension, (int) dimension4);
        } else {
            getFilterChipLayout().setPadding((int) dimension, (int) dimension2, (int) dimension3, (int) dimension4);
        }
        for (FilterChipType filterChipType2 : FilterChipType.values()) {
            if (filterChipType2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSFilterChip_rdsFilterChipType, 0)) {
                this.filterChipType = filterChipType2;
                updateFilterChipIcon(filterChipType2);
                updateFilterChipAction(this.filterChipType);
                String string = typedArrayObtainStyledAttributes.getString(R.styleable.RDSFilterChip_rdsFilterChipLabel);
                if (string != null) {
                    setLabel(string);
                }
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSFilterChip(Context context, AttributeSet attributeSet, FilterChipType filterChipType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? FilterChipType.CLOSE : filterChipType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout filterChipLayout_delegate$lambda$0(RDSFilterChip rDSFilterChip) {
        return (LinearLayout) rDSFilterChip.findViewById(R.id.rds_filter_chip_layout);
    }

    private final LinearLayout getFilterChipLayout() {
        return (LinearLayout) this.filterChipLayout.getValue();
    }

    private final MeridianIcon getMeridianIcon() {
        return (MeridianIcon) this.meridianIcon.getValue();
    }

    private final MeridianText getMeridianText() {
        return (MeridianText) this.meridianText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon meridianIcon_delegate$lambda$0(RDSFilterChip rDSFilterChip) {
        return (MeridianIcon) rDSFilterChip.findViewById(R.id.rds_filter_chip_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText meridianText_delegate$lambda$0(RDSFilterChip rDSFilterChip) {
        return (MeridianText) rDSFilterChip.findViewById(R.id.rds_filter_chip_text);
    }

    private final void updateFilterChipAction(final FilterChipType filterChipType) {
        getFilterChipLayout().setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rds.filterchip.RDSFilterChip$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RDSFilterChip.updateFilterChipAction$lambda$0(filterChipType, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFilterChipAction$lambda$0(FilterChipType filterChipType, RDSFilterChip rDSFilterChip, View view) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[filterChipType.ordinal()];
        if (i2 == 1) {
            RDSFilterChipClickListener rDSFilterChipClickListener = rDSFilterChip.filterChipListener;
            if (rDSFilterChipClickListener != null) {
                rDSFilterChipClickListener.onCloseFilterChipClicked();
                return;
            }
            return;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        RDSFilterChipClickListener rDSFilterChipClickListener2 = rDSFilterChip.filterChipListener;
        if (rDSFilterChipClickListener2 != null) {
            rDSFilterChipClickListener2.onSelectFilterChipClicked();
        }
    }

    private final void updateFilterChipIcon(FilterChipType filterChipType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[filterChipType.ordinal()];
        if (i2 == 1) {
            MeridianIcon meridianIcon = getMeridianIcon();
            Intrinsics.checkNotNullExpressionValue(meridianIcon, "<get-meridianIcon>(...)");
            MeridianIconExtensionKt.setRdsIcon(meridianIcon, RDSIcon.CLOSE);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            boolean zIsRTLModeEnabled = RDSExtensionsKt.isRTLModeEnabled(context);
            MeridianIcon meridianIcon2 = getMeridianIcon();
            Intrinsics.checkNotNullExpressionValue(meridianIcon2, "<get-meridianIcon>(...)");
            if (zIsRTLModeEnabled) {
                MeridianIconExtensionKt.setRdsIcon(meridianIcon2, RDSIcon.CHEVRON_LEFT);
            } else {
                MeridianIconExtensionKt.setRdsIcon(meridianIcon2, RDSIcon.CHEVRON_RIGHT);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w2, int h2, int oldw, int oldh) {
        super.onSizeChanged(w2, h2, oldw, oldh);
        Drawable background = getFilterChipLayout().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) background).findDrawableByLayerId(R.id.background);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawableFindDrawableByLayerId).setCornerRadius(h2 / 2.0f);
    }

    public final void resetFilterChip() {
        setVisibility(0);
    }

    public final void setFilterChipType(FilterChipType filterChipType) {
        Intrinsics.checkNotNullParameter(filterChipType, "filterChipType");
        this.filterChipType = filterChipType;
        updateFilterChipIcon(filterChipType);
        updateFilterChipAction(filterChipType);
    }

    public final void setLabel(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        getMeridianText().setText(label);
    }

    public final void setOnFilterChipClickListener(RDSFilterChipClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.filterChipListener = listener;
    }
}
