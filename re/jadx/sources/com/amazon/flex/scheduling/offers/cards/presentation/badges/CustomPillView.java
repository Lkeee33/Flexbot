package com.amazon.flex.scheduling.offers.cards.presentation.badges;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.databinding.CustomPillViewBinding;
import com.amazon.flex.scheduling.offers.common.model.PillContentModel;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.reactcommunity.rndatetimepicker.Common;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: CustomPillView.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\fB\u001d\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000eJM\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010 J\u0015\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001aH\u0000¢\u0006\u0002\b#J\u0015\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0007H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0007H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0018H\u0000¢\u0006\u0002\b+J\u0013\u0010,\u001a\u0004\u0018\u00010\u0007*\u00020\u0007H\u0002¢\u0006\u0002\u0010-R\u001c\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006."}, d2 = {"Lcom/amazon/flex/scheduling/offers/cards/presentation/badges/CustomPillView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "pillContent", "Lcom/amazon/flex/scheduling/offers/common/model/PillContentModel;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/amazon/flex/scheduling/offers/common/model/PillContentModel;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;Lcom/amazon/flex/scheduling/offers/common/model/PillContentModel;)V", "viewBinding", "Lcom/amazon/flex/scheduling/databinding/CustomPillViewBinding;", "getViewBinding$annotations", "()V", "getViewBinding", "()Lcom/amazon/flex/scheduling/databinding/CustomPillViewBinding;", "configurePillContent", "", "label", "", "textStyle", "Lcom/amazon/meridian/text/MeridianText$Type;", Common.TEXT_COLOR, "pillBackground", ExtendedNewsfeedRow.ICON, "iconTint", "lineCount", "(Ljava/lang/String;Lcom/amazon/meridian/text/MeridianText$Type;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "setTextType", "type", "setTextType$FlexScheduling_Kotlin_release", "setLabelColor", "color", "setLabelColor$FlexScheduling_Kotlin_release", "setPillBackgroundColor", "setPillBackgroundColor$FlexScheduling_Kotlin_release", "setLabel", "text", "setLabel$FlexScheduling_Kotlin_release", "nullIfZero", "(I)Ljava/lang/Integer;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomPillView extends ConstraintLayout {
    public static final int $stable = 8;
    private final CustomPillViewBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPillView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPillView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, (PillContentModel) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomPillView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.amazon.meridian.text.MeridianText$Type] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.amazon.meridian.text.MeridianText$Type] */
    public CustomPillView(Context context, AttributeSet attributeSet, int i2, PillContentModel pillContentModel) {
        Integer pillIconTint;
        Integer pillIcon;
        Integer textColorRes;
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        CustomPillViewBinding customPillViewBindingInflate = CustomPillViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(customPillViewBindingInflate, "inflate(...)");
        this.viewBinding = customPillViewBindingInflate;
        if (pillContentModel != null) {
            pillContentModel.getLabel();
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = MeridianText.Type.B100;
        int iIntValue = 0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CustomPillView, 0, context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CustomPillView, 0, 0).getResourceId(R.styleable.CustomPillView_customStyle, 0));
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.CustomPillView_label);
            String label = string == null ? pillContentModel != null ? pillContentModel.getLabel() : null : string;
            for (?? r5 : MeridianText.Type.values()) {
                if (r5.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.CustomPillView_textType, MeridianText.Type.B100.getValue())) {
                    ref$ObjectRef.element = r5;
                    Integer numNullIfZero = nullIfZero(typedArrayObtainStyledAttributes.getResourceId(R.styleable.CustomPillView_textColor, (pillContentModel == null || (textColorRes = pillContentModel.getTextColorRes()) == null) ? 0 : textColorRes.intValue()));
                    Integer numNullIfZero2 = nullIfZero(typedArrayObtainStyledAttributes.getResourceId(R.styleable.CustomPillView_backgroundColor, pillContentModel != null ? pillContentModel.getBackgroundColorRes() : 0));
                    Integer numNullIfZero3 = nullIfZero(typedArrayObtainStyledAttributes.getResourceId(R.styleable.CustomPillView_pillIcon, (pillContentModel == null || (pillIcon = pillContentModel.getPillIcon()) == null) ? 0 : pillIcon.intValue()));
                    int i3 = R.styleable.CustomPillView_pillIconTint;
                    if (pillContentModel != null && (pillIconTint = pillContentModel.getPillIconTint()) != null) {
                        iIntValue = pillIconTint.intValue();
                    }
                    Integer numNullIfZero4 = nullIfZero(typedArrayObtainStyledAttributes.getResourceId(i3, iIntValue));
                    int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.CustomPillView_maxLines, 1);
                    typedArrayObtainStyledAttributes.recycle();
                    Intrinsics.checkNotNull(label);
                    configurePillContent(label, (MeridianText.Type) ref$ObjectRef.element, numNullIfZero, numNullIfZero2, numNullIfZero3, numNullIfZero4, i4);
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ CustomPillView(Context context, AttributeSet attributeSet, int i2, PillContentModel pillContentModel, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : pillContentModel);
    }

    public /* synthetic */ CustomPillView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPillView(Context context, PillContentModel pillContent) {
        this(context, (AttributeSet) null, 0, pillContent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pillContent, "pillContent");
    }

    private final void configurePillContent(String label, MeridianText.Type textStyle, Integer textColor, Integer pillBackground, Integer icon, Integer iconTint, int lineCount) {
        if (pillBackground != null) {
            setPillBackgroundColor$FlexScheduling_Kotlin_release(pillBackground.intValue());
        }
        MeridianText meridianText = this.viewBinding.offerPillText;
        meridianText.setText(label);
        meridianText.setVisibility(0);
        if (textColor != null) {
            meridianText.setTextColor(meridianText.getContext().getColor(textColor.intValue()));
        }
        meridianText.setType(textStyle);
        meridianText.setMaxLines(lineCount);
        AppCompatImageView appCompatImageView = this.viewBinding.offerPillIcon;
        Intrinsics.checkNotNull(appCompatImageView);
        appCompatImageView.setVisibility(icon != null ? 0 : 8);
        if (icon != null) {
            appCompatImageView.setImageDrawable(appCompatImageView.getContext().getDrawable(icon.intValue()));
            if (iconTint != null) {
                appCompatImageView.getDrawable().setColorFilter(appCompatImageView.getContext().getColor(iconTint.intValue()), PorterDuff.Mode.SRC_IN);
            }
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getViewBinding$annotations() {
    }

    private final Integer nullIfZero(int i2) {
        if (i2 == 0) {
            return null;
        }
        return Integer.valueOf(i2);
    }

    public final CustomPillViewBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void setLabel$FlexScheduling_Kotlin_release(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.offerPillText.setText(text);
    }

    public final void setLabelColor$FlexScheduling_Kotlin_release(int color) {
        this.viewBinding.offerPillText.setTextColor(getContext().getColor(color));
    }

    public final void setPillBackgroundColor$FlexScheduling_Kotlin_release(int color) {
        Drawable background = this.viewBinding.offerPillLayout.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) background).findDrawableByLayerId(R.id.background);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
        gradientDrawable.setColor(getContext().getColor(color));
        gradientDrawable.setStroke(0, getContext().getColor(color));
    }

    public final void setTextType$FlexScheduling_Kotlin_release(MeridianText.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.viewBinding.offerPillText.setType(type);
    }
}
