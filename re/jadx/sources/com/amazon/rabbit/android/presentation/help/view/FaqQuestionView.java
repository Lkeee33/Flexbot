package com.amazon.rabbit.android.presentation.help.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.databinding.FaqQuestionBinding;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaqQuestionView.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0016\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0013R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/help/view/FaqQuestionView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mQuestionText", "Lcom/amazon/meridian/text/MeridianText;", "mChevronImage", "Landroid/widget/ImageView;", "mDivider", "Landroid/view/View;", "mExpanded", "", "initialize", "", "setQuestionText", "question", "", "setExpanded", "expanded", "animate", "setDividerVisible", ViewProps.VISIBLE, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FaqQuestionView extends LinearLayout {
    private static final int ANIMATION_DURATION_MILLIS = 300;
    private static final int HUNDRED_EIGHTY = 180;
    private static final float POINT_FIVE_FLOATING = 0.5f;
    private static final int ZERO = 0;
    private static final float ZERO_FLOATING = 0.0f;
    private ImageView mChevronImage;
    private View mDivider;
    private boolean mExpanded;
    private MeridianText mQuestionText;
    public static final int $stable = 8;

    public FaqQuestionView(Context context) {
        super(context);
        initialize();
    }

    public FaqQuestionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize();
    }

    public FaqQuestionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initialize();
    }

    public final void initialize() {
        FaqQuestionBinding faqQuestionBindingInflate = FaqQuestionBinding.inflate(LayoutInflater.from(getContext()), this);
        MeridianText faqQuestionText = faqQuestionBindingInflate.faqQuestionText;
        Intrinsics.checkNotNullExpressionValue(faqQuestionText, "faqQuestionText");
        this.mQuestionText = faqQuestionText;
        ImageView faqQuestionChevron = faqQuestionBindingInflate.faqQuestionChevron;
        Intrinsics.checkNotNullExpressionValue(faqQuestionChevron, "faqQuestionChevron");
        this.mChevronImage = faqQuestionChevron;
        LinearLayout faqDivider = faqQuestionBindingInflate.faqDivider;
        Intrinsics.checkNotNullExpressionValue(faqDivider, "faqDivider");
        this.mDivider = faqDivider;
        setOrientation(1);
    }

    public final void setDividerVisible(boolean visible) {
        View view = this.mDivider;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDivider");
            view = null;
        }
        view.setVisibility(visible ? 0 : 8);
    }

    public final void setExpanded(boolean expanded, boolean animate) {
        if (expanded == this.mExpanded) {
            return;
        }
        this.mExpanded = expanded;
        float f2 = expanded ? 0 : 180;
        float f3 = f2 + 180;
        ImageView imageView = null;
        if (!animate) {
            ImageView imageView2 = this.mChevronImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChevronImage");
                imageView2 = null;
            }
            imageView2.clearAnimation();
            ImageView imageView3 = this.mChevronImage;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChevronImage");
            } else {
                imageView = imageView3;
            }
            imageView.setRotation(f3);
            return;
        }
        ImageView imageView4 = this.mChevronImage;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChevronImage");
            imageView4 = null;
        }
        imageView4.setRotation(0.0f);
        RotateAnimation rotateAnimation = new RotateAnimation(f2, f3, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        rotateAnimation.setDuration(300L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setFillEnabled(true);
        ImageView imageView5 = this.mChevronImage;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChevronImage");
        } else {
            imageView = imageView5;
        }
        imageView.startAnimation(rotateAnimation);
    }

    public final void setQuestionText(CharSequence question) {
        MeridianText meridianText = this.mQuestionText;
        if (meridianText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQuestionText");
            meridianText = null;
        }
        meridianText.setText(question);
    }
}
