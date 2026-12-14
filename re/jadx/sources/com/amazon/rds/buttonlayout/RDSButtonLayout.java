package com.amazon.rds.buttonlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rds.R;
import com.amazon.rds.swipebutton.RDSSwipeButton;
import e.w0$$ExternalSyntheticLambda10;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSButtonLayout.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010$\u001a\u00020%H\u0002J\u0012\u0010&\u001a\u00020%2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\nH\u0016J\b\u0010)\u001a\u00020\u0014H\u0002J\u000e\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\rJ\u0010\u0010,\u001a\u00020%2\b\b\u0002\u0010-\u001a\u00020\nJ\u000e\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020%2\u0006\u0010/\u001a\u000202J\u0010\u00103\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020\nJ\u000e\u00104\u001a\u00020%2\u0006\u0010+\u001a\u00020\rJ\b\u00105\u001a\u00020%H\u0002J\b\u00106\u001a\u00020%H\u0002J\u000e\u00107\u001a\u00020%2\u0006\u0010+\u001a\u00020\rJ\u000e\u00108\u001a\u00020%2\u0006\u0010(\u001a\u00020\nJ\u000e\u00109\u001a\u00020%2\u0006\u0010/\u001a\u000202J\u0006\u0010:\u001a\u00020%J\u0018\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020\r2\b\b\u0002\u0010=\u001a\u00020\nJ\u000e\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020\nJ\u000e\u0010@\u001a\u00020%2\u0006\u0010/\u001a\u00020\u0002J\u0018\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020 2\u0006\u0010?\u001a\u00020\nH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u001f\u001a\n \u001b*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b!\u0010\"¨\u0006C"}, d2 = {"Lcom/amazon/rds/buttonlayout/RDSButtonLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/amazon/meridian/checkbox/MeridianCheckbox$OnCheckedChangeListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "isHorizontal", "", "isPrimaryButtonSwipeButton", "primaryButtonText", "", "acknowledgementText", "isAcknowledgementSelectedByDefault", "secondaryButtonText", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "primaryButtonView", "Landroid/view/View;", "getPrimaryButtonView", "()Landroid/view/View;", "primaryButtonView$delegate", "Lkotlin/Lazy;", "secondaryButtonView", "Lcom/amazon/meridian/button/MeridianButton;", "kotlin.jvm.PlatformType", "getSecondaryButtonView", "()Lcom/amazon/meridian/button/MeridianButton;", "secondaryButtonView$delegate", "acknowledgmentCheckboxView", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "getAcknowledgmentCheckboxView", "()Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "acknowledgmentCheckboxView$delegate", "showHorizontalLayout", "", "showVerticalLayout", "setEnabled", "isEnabled", "getPrimaryButton", "setPrimaryButtonText", "buttonText", "resetSwipeButton", "shouldAnimate", "setSwipeablePrimaryButtonOnSwipeListener", "listener", "Lcom/amazon/rds/swipebutton/RDSSwipeButton$OnSwipeListener;", "setPrimaryButtonOnClickListener", "Landroid/view/View$OnClickListener;", "enablePrimaryButton", "showSecondaryButton", "hideGuideline", "showGuideline", "setSecondaryButtonsText", "enableSecondaryButton", "setSecondaryButtonOnClickListener", "hideAcknowledgementSection", "showAcknowledgement", "ackText", "isAckSelectedByDefault", "setAcknowledgementChecked", "isChecked", "setAcknowledgementCheckedListener", "onCheckedChanged", "view", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSButtonLayout extends ConstraintLayout implements MeridianCheckbox.OnCheckedChangeListener {
    private String acknowledgementText;

    /* JADX INFO: renamed from: acknowledgmentCheckboxView$delegate, reason: from kotlin metadata */
    private final Lazy acknowledgmentCheckboxView;
    private boolean isAcknowledgementSelectedByDefault;
    private boolean isHorizontal;
    private boolean isPrimaryButtonSwipeButton;
    private String primaryButtonText;

    /* JADX INFO: renamed from: primaryButtonView$delegate, reason: from kotlin metadata */
    private final Lazy primaryButtonView;
    private String secondaryButtonText;

    /* JADX INFO: renamed from: secondaryButtonView$delegate, reason: from kotlin metadata */
    private final Lazy secondaryButtonView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context) {
        this(context, null, 0, false, false, null, null, false, null, 510, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, false, null, null, false, null, 508, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, false, false, null, null, false, null, 504, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2) {
        this(context, attributeSet, i2, z2, false, null, null, false, null, 496, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3) {
        this(context, attributeSet, i2, z2, z3, null, null, false, null, 480, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3, String primaryButtonText) {
        this(context, attributeSet, i2, z2, z3, primaryButtonText, null, false, null, 448, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3, String primaryButtonText, String acknowledgementText) {
        this(context, attributeSet, i2, z2, z3, primaryButtonText, acknowledgementText, false, null, 384, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(acknowledgementText, "acknowledgementText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3, String primaryButtonText, String acknowledgementText, boolean z4) {
        this(context, attributeSet, i2, z2, z3, primaryButtonText, acknowledgementText, z4, null, 256, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(acknowledgementText, "acknowledgementText");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3, String primaryButtonText, String acknowledgementText, boolean z4, String secondaryButtonText) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(acknowledgementText, "acknowledgementText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        this.isHorizontal = z2;
        this.isPrimaryButtonSwipeButton = z3;
        this.primaryButtonText = primaryButtonText;
        this.acknowledgementText = acknowledgementText;
        this.isAcknowledgementSelectedByDefault = z4;
        this.secondaryButtonText = secondaryButtonText;
        this.primaryButtonView = LazyKt.lazy(new w0$$ExternalSyntheticLambda10(this, 13));
        int i3 = 0;
        this.secondaryButtonView = LazyKt.lazy(new RDSButtonLayout$$ExternalSyntheticLambda1(this, i3));
        this.acknowledgmentCheckboxView = LazyKt.lazy(new RDSButtonLayout$$ExternalSyntheticLambda2(this, i3));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RDSButtonLayout, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSButtonLayout_isHorizontal, false)) {
                this.isHorizontal = true;
            } else if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSButtonLayout_isPrimaryButtonSwipeButton, false)) {
                this.isPrimaryButtonSwipeButton = true;
            } else if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSButtonLayout_isAcknowledgementSelectedByDefault, false)) {
                this.isAcknowledgementSelectedByDefault = true;
            }
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.RDSButtonLayout_acknowledgementText);
            this.acknowledgementText = string == null ? this.acknowledgementText : string;
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.RDSButtonLayout_secondaryButtonText);
            this.secondaryButtonText = string2 == null ? this.secondaryButtonText : string2;
            String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.RDSButtonLayout_primaryButtonText);
            this.primaryButtonText = string3 == null ? this.primaryButtonText : string3;
            typedArrayObtainStyledAttributes.recycle();
            if (this.isHorizontal) {
                showHorizontalLayout();
            } else {
                showVerticalLayout(this.isPrimaryButtonSwipeButton);
            }
            setPrimaryButtonText(this.primaryButtonText);
            if (this.secondaryButtonText.length() > 0) {
                showSecondaryButton(this.secondaryButtonText);
            }
            if (this.acknowledgementText.length() > 0) {
                showAcknowledgement(this.acknowledgementText, this.isAcknowledgementSelectedByDefault);
            }
            getAcknowledgmentCheckboxView().setOnCheckedChangeListener(this);
            hideGuideline();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ RDSButtonLayout(Context context, AttributeSet attributeSet, int i2, boolean z2, boolean z3, String str, String str2, boolean z4, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? "" : str, (i3 & 64) != 0 ? "" : str2, (i3 & 128) != 0 ? false : z4, (i3 & 256) != 0 ? "" : str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianCheckbox acknowledgmentCheckboxView_delegate$lambda$0(RDSButtonLayout rDSButtonLayout) {
        return (MeridianCheckbox) rDSButtonLayout.findViewById(R.id.checkbox);
    }

    public static /* synthetic */ void enablePrimaryButton$default(RDSButtonLayout rDSButtonLayout, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        rDSButtonLayout.enablePrimaryButton(z2);
    }

    private final MeridianCheckbox getAcknowledgmentCheckboxView() {
        return (MeridianCheckbox) this.acknowledgmentCheckboxView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getPrimaryButton() {
        if (this.isHorizontal || !this.isPrimaryButtonSwipeButton) {
            View viewFindViewById = findViewById(R.id.primaryButton);
            Intrinsics.checkNotNull(viewFindViewById);
            return viewFindViewById;
        }
        View viewFindViewById2 = findViewById(R.id.primaryButton);
        Intrinsics.checkNotNull(viewFindViewById2);
        return viewFindViewById2;
    }

    private final View getPrimaryButtonView() {
        return (View) this.primaryButtonView.getValue();
    }

    private final MeridianButton getSecondaryButtonView() {
        return (MeridianButton) this.secondaryButtonView.getValue();
    }

    private final void hideGuideline() {
        if (!this.isHorizontal || getSecondaryButtonView().getVisibility() == 0) {
            return;
        }
        Guideline guideline = (Guideline) findViewById(R.id.guideline);
        ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.guidePercent = getResources().getDimension(R.dimen.rds_layout_constraint_guide_hide_percent);
        guideline.setLayoutParams(layoutParams2);
    }

    public static /* synthetic */ void resetSwipeButton$default(RDSButtonLayout rDSButtonLayout, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        rDSButtonLayout.resetSwipeButton(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianButton secondaryButtonView_delegate$lambda$0(RDSButtonLayout rDSButtonLayout) {
        return (MeridianButton) rDSButtonLayout.findViewById(R.id.secondaryButton);
    }

    public static /* synthetic */ void showAcknowledgement$default(RDSButtonLayout rDSButtonLayout, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        rDSButtonLayout.showAcknowledgement(str, z2);
    }

    private final void showGuideline() {
        if (this.isHorizontal && getSecondaryButtonView().getVisibility() == 0) {
            Guideline guideline = (Guideline) findViewById(R.id.guideline);
            ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            TypedValue typedValue = new TypedValue();
            getResources().getValue(R.dimen.rds_layout_constraint_guide_show_percent, typedValue, true);
            layoutParams2.guidePercent = typedValue.getFloat();
            guideline.setLayoutParams(layoutParams2);
        }
    }

    private final void showHorizontalLayout() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_button_layout_horizontal, (ViewGroup) this, true);
    }

    private final void showVerticalLayout(boolean isPrimaryButtonSwipeButton) {
        if (isPrimaryButtonSwipeButton) {
            LayoutInflater.from(getContext()).inflate(R.layout.view_button_layout_swipebutton, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.view_button_layout, (ViewGroup) this, true);
        }
    }

    public static /* synthetic */ void showVerticalLayout$default(RDSButtonLayout rDSButtonLayout, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        rDSButtonLayout.showVerticalLayout(z2);
    }

    public final void enablePrimaryButton(boolean isEnabled) {
        getPrimaryButtonView().setEnabled(isEnabled);
    }

    public final void enableSecondaryButton(boolean isEnabled) {
        getSecondaryButtonView().setEnabled(isEnabled);
    }

    public final void hideAcknowledgementSection() {
        View viewFindViewById = findViewById(R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((MeridianCheckbox) viewFindViewById).setVisibility(8);
    }

    @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
    public void onCheckedChanged(MeridianCheckbox view, boolean isChecked) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getAcknowledgmentCheckboxView().getVisibility() == 0) {
            enablePrimaryButton(isChecked);
        }
    }

    public final void resetSwipeButton(boolean shouldAnimate) {
        if (this.isPrimaryButtonSwipeButton) {
            View primaryButtonView = getPrimaryButtonView();
            Intrinsics.checkNotNull(primaryButtonView, "null cannot be cast to non-null type com.amazon.rds.swipebutton.RDSSwipeButton");
            ((RDSSwipeButton) primaryButtonView).resetButton(shouldAnimate);
        }
    }

    public final void setAcknowledgementChecked(boolean isChecked) {
        getAcknowledgmentCheckboxView().setChecked(isChecked);
    }

    public final void setAcknowledgementCheckedListener(MeridianCheckbox.OnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getAcknowledgmentCheckboxView().setOnCheckedChangeListener(listener);
    }

    @Override // android.view.View
    public void setEnabled(boolean isEnabled) {
        getAcknowledgmentCheckboxView().setEnabled(isEnabled);
        enableSecondaryButton(isEnabled);
        if (isEnabled && getAcknowledgmentCheckboxView().getVisibility() == 0) {
            enablePrimaryButton(getAcknowledgmentCheckboxView().isChecked());
        } else {
            enablePrimaryButton(isEnabled);
        }
    }

    public final void setPrimaryButtonOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View primaryButtonView = getPrimaryButtonView();
        Intrinsics.checkNotNull(primaryButtonView, "null cannot be cast to non-null type com.amazon.meridian.button.MeridianButton");
        ((MeridianButton) primaryButtonView).setOnClickListener(listener);
    }

    public final void setPrimaryButtonText(String buttonText) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        if (this.isPrimaryButtonSwipeButton) {
            View primaryButtonView = getPrimaryButtonView();
            Intrinsics.checkNotNull(primaryButtonView, "null cannot be cast to non-null type com.amazon.rds.swipebutton.RDSSwipeButton");
            ((RDSSwipeButton) primaryButtonView).setLabel(buttonText);
        } else {
            View primaryButtonView2 = getPrimaryButtonView();
            Intrinsics.checkNotNull(primaryButtonView2, "null cannot be cast to non-null type com.amazon.meridian.button.MeridianButton");
            ((MeridianButton) primaryButtonView2).setText(buttonText);
        }
    }

    public final void setSecondaryButtonOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getSecondaryButtonView().setOnClickListener(listener);
    }

    public final void setSecondaryButtonsText(String buttonText) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        getSecondaryButtonView().setText(buttonText);
    }

    public final void setSwipeablePrimaryButtonOnSwipeListener(RDSSwipeButton.OnSwipeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View primaryButtonView = getPrimaryButtonView();
        Intrinsics.checkNotNull(primaryButtonView, "null cannot be cast to non-null type com.amazon.rds.swipebutton.RDSSwipeButton");
        ((RDSSwipeButton) primaryButtonView).setOnSwipedChangeListener(listener);
    }

    public final void showAcknowledgement(String ackText, boolean isAckSelectedByDefault) {
        Intrinsics.checkNotNullParameter(ackText, "ackText");
        View viewFindViewById = findViewById(R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MeridianCheckbox meridianCheckbox = (MeridianCheckbox) viewFindViewById;
        meridianCheckbox.setVisibility(0);
        meridianCheckbox.setText(ackText);
        meridianCheckbox.setChecked(isAckSelectedByDefault);
        onCheckedChanged(meridianCheckbox, isAckSelectedByDefault);
    }

    public final void showSecondaryButton(String buttonText) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        MeridianButton secondaryButtonView = getSecondaryButtonView();
        secondaryButtonView.setVisibility(0);
        secondaryButtonView.setText(buttonText);
        showGuideline();
    }
}
