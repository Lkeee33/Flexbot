package com.amazon.rds.buttongroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rds.R;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSButtonGroup.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0010R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rds/buttongroup/RDSButtonGroup;", "Landroid/widget/RadioGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rdsButtonGroupSelectedListener", "Lcom/amazon/rds/buttongroup/RDSButtonGroupSelectedListener;", "setLabels", "", "labelList", "", "", "selectedPosition", "", "backgroundDrawable", "(Ljava/util/List;ILjava/lang/Integer;)V", "setOnButtonSelectedListener", "listener", "setButtonBackground", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "setDefaultButtonSelection", ViewProps.POSITION, "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSButtonGroup extends RadioGroup {
    private RDSButtonGroupSelectedListener rdsButtonGroupSelectedListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSButtonGroup(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSButtonGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new RadioGroup.LayoutParams(-2, getResources().getDimensionPixelSize(R.dimen.rds_radio_button_height)));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.rds_radio_group_padding);
        setPaddingRelative(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setOrientation(0);
        setGravity(1);
        setBackground(getResources().getDrawable(R.drawable.button_group_border, context.getTheme()));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSButtonGroup);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(R.styleable.RDSButtonGroup_android_entries);
        Intrinsics.checkNotNullExpressionValue(textArray, "getTextArray(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RDSButtonGroup_radioButtonItemBackground, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.RDSButtonGroup_entrySelected, 0);
        int length = textArray.length;
        ArrayList arrayList = new ArrayList(textArray.length);
        for (CharSequence charSequence : textArray) {
            arrayList.add(charSequence.toString());
        }
        setLabels(arrayList, integer, Integer.valueOf(resourceId));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ RDSButtonGroup(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setLabels$default(RDSButtonGroup rDSButtonGroup, List list, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            num = null;
        }
        rDSButtonGroup.setLabels(list, i2, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLabels$lambda$0$0(RDSButtonGroup rDSButtonGroup, int i2, View view) {
        RDSButtonGroupSelectedListener rDSButtonGroupSelectedListener = rDSButtonGroup.rdsButtonGroupSelectedListener;
        if (rDSButtonGroupSelectedListener != null) {
            rDSButtonGroupSelectedListener.onButtonSelected(i2);
        }
    }

    public final void setButtonBackground(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setBackground(drawable);
    }

    public final void setDefaultButtonSelection(int position) {
        if (position >= getChildCount()) {
            return;
        }
        View childAt = getChildAt(position);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.RadioButton");
        ((RadioButton) childAt).setChecked(true);
    }

    public final void setLabels(List<String> labelList, int selectedPosition, Integer backgroundDrawable) {
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        removeAllViews();
        int size = labelList.size();
        final int i2 = 0;
        while (i2 < size) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RDSButtonGroupItem rDSButtonGroupItem = new RDSButtonGroupItem(context, null, 2, null);
            rDSButtonGroupItem.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rds.buttongroup.RDSButtonGroup$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RDSButtonGroup.setLabels$lambda$0$0(this.f$0, i2, view);
                }
            });
            if (backgroundDrawable != null) {
                rDSButtonGroupItem.setRadioItemBackground(backgroundDrawable.intValue());
            }
            rDSButtonGroupItem.setText(labelList.get(i2));
            addView(rDSButtonGroupItem);
            rDSButtonGroupItem.setChecked(selectedPosition == i2);
            i2++;
        }
    }

    public final void setOnButtonSelectedListener(RDSButtonGroupSelectedListener listener) {
        this.rdsButtonGroupSelectedListener = listener;
    }
}
