package com.amazon.rds.bagid;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import com.eze.api.EzeAPIConstants;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSBagId.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tJ \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rds/bagid/RDSBagId;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bagIdSize", "Lcom/amazon/rds/bagid/RDSBagId$Size;", "bagIdColor", "Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "rdsBagIdImage", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getRdsBagIdImage", "()Landroid/widget/ImageView;", "rdsBagIdImage$delegate", "Lkotlin/Lazy;", "setColor", "", "setSize", MetricsConfigurationConstants.SIZE_KEY, "updateBackground", "backgroundDrawable", "Landroid/graphics/drawable/Drawable;", "Size", "BagIdColor", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSBagId extends ConstraintLayout {
    private BagIdColor bagIdColor;
    private Size bagIdSize;

    /* JADX INFO: renamed from: rdsBagIdImage$delegate, reason: from kotlin metadata */
    private final Lazy rdsBagIdImage;

    /* JADX INFO: compiled from: RDSBagId.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "", "value", "", "color", "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getColor", "BLACK", "NAVY", "RED", "YELLOW", "GRAY", "WHITE", "BROWN", "ORANGE", "PURPLE", EzeAPIConstants.KEY_APP_MODE_GREEN, "PINK", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BagIdColor {
        BLACK(0, R.color.meridianGray800),
        NAVY(1, R.color.meridianBlue500),
        RED(2, R.color.meridianRed400),
        YELLOW(3, R.color.meridianYellow400),
        GRAY(4, R.color.meridianGray300),
        WHITE(5, R.color.meridianGray0),
        BROWN(6, R.color.meridianOrange700),
        ORANGE(7, R.color.meridianOrange400),
        PURPLE(8, R.color.meridianPurple600),
        GREEN(9, R.color.meridianForest500),
        PINK(10, R.color.meridianPink400);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int color;
        private final int value;

        BagIdColor(int i2, int i3) {
            this.value = i2;
            this.color = i3;
        }

        public static EnumEntries<BagIdColor> getEntries() {
            return $ENTRIES;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RDSBagId.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rds/bagid/RDSBagId$Size;", "", "value", "", "dimen", "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getDimen", "SMALL", "LARGE", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Size {
        SMALL(0, R.dimen.rds_bag_id_small),
        LARGE(1, R.dimen.rds_bag_id_large);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int dimen;
        private final int value;

        Size(int i2, int i3) {
            this.value = i2;
            this.dimen = i3;
        }

        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public final int getDimen() {
            return this.dimen;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSBagId(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSBagId(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.rdsBagIdStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bagIdSize = Size.LARGE;
        this.rdsBagIdImage = LazyKt.lazy(new RDSBagId$$ExternalSyntheticLambda0(this, 0));
        LayoutInflater.from(context).inflate(R.layout.view_bag_id, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSBagId);
        for (Size size : Size.values()) {
            if (size.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSBagId_rdsBagIdSize, 0)) {
                this.bagIdSize = size;
                for (BagIdColor bagIdColor : BagIdColor.values()) {
                    if (bagIdColor.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSBagId_rdsBagIdColor, 0)) {
                        this.bagIdColor = bagIdColor;
                        updateBackground(context, this.bagIdSize, bagIdColor);
                        return;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSBagId(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final Drawable backgroundDrawable(Context context, Size size, BagIdColor bagIdColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(context.getResources().getDimensionPixelSize(size.getDimen()));
        gradientDrawable.setColor(getResources().getColor(bagIdColor.getColor()));
        gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(com.amazon.meridian.R.dimen.meridianAlertBorderWidthLarge), RDSExtensionsKt.themeColor(context, com.amazon.meridian.R.attr.meridianThemeBackgroundInvertedDefault));
        return gradientDrawable;
    }

    private final ImageView getRdsBagIdImage() {
        return (ImageView) this.rdsBagIdImage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView rdsBagIdImage_delegate$lambda$0(RDSBagId rDSBagId) {
        return (ImageView) rDSBagId.findViewById(R.id.rds_bag_id_image);
    }

    private final void updateBackground(Context context, Size size, BagIdColor bagIdColor) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((int) getResources().getDimension(size.getDimen()), (int) getResources().getDimension(size.getDimen()));
        layoutParams.bottomToBottom = 0;
        layoutParams.endToEnd = 0;
        layoutParams.startToStart = 0;
        layoutParams.topToTop = 0;
        getRdsBagIdImage().setLayoutParams(layoutParams);
        getRdsBagIdImage().setBackground(backgroundDrawable(context, this.bagIdSize, bagIdColor));
        requestLayout();
        invalidate();
    }

    public final void setColor(BagIdColor bagIdColor) {
        Intrinsics.checkNotNullParameter(bagIdColor, "bagIdColor");
        this.bagIdColor = bagIdColor;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        updateBackground(context, this.bagIdSize, bagIdColor);
    }

    public final void setSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.bagIdSize = size;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        updateBackground(context, this.bagIdSize, this.bagIdColor);
    }
}
