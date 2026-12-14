package com.amazon.rds.buttongroup;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSButtonGroupItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rds/buttongroup/RDSButtonGroupItem;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setRadioItemBackground", "", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSButtonGroupItem extends AppCompatRadioButton {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSButtonGroupItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSButtonGroupItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianRadioButtonStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.meridianSpacing400);
        setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        setBackgroundResource(R.drawable.button_states_multi_toggle);
        setSingleLine();
        setButtonDrawable((Drawable) null);
        setGravity(17);
        setLayoutParams(new RadioGroup.LayoutParams(0, -1, 1.0f));
        setEllipsize(TextUtils.TruncateAt.MIDDLE);
        setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}}, new int[]{RDSExtensionsKt.themeColor(context, R.attr.meridianThemeBackgroundPrimaryDefault), RDSExtensionsKt.themeColor(context, R.attr.meridianThemeBackgroundPrimaryDefault), RDSExtensionsKt.themeColor(context, R.attr.meridianThemeForegroundAccentDefault)}));
    }

    public /* synthetic */ RDSButtonGroupItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final void setRadioItemBackground(int drawable) {
        setBackgroundResource(drawable);
    }
}
