package com.amazon.rabbitjj.jackjack.rabbit;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.geospatial.ui.MapViewExpandableWidget$$ExternalSyntheticOutline0;
import com.amazon.jackjack.jackjack.R;
import com.facebook.react.devsupport.StackTraceHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: ExpandablePanel.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u00010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0017\u001a\u00020\u00162\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\u000e\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020!J\u0010\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0011J\u0010\u0010-\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0011J\u0006\u0010.\u001a\u00020\u0016J\b\u0010/\u001a\u00020\u0016H\u0002R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "listener", "Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel$Listener;", "getListener", "()Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel$Listener;", "setListener", "(Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel$Listener;)V", "isExpanded", "", "()Z", "_isExpanded", "onExpandListener", "Lkotlin/Function0;", "", "setOnExpandListener", "titleTextView", "Landroid/widget/TextView;", "arrowImageView", "Landroid/widget/ImageView;", "contentContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "titleBar", "Landroid/view/ViewGroup;", "bottomDivider", "Landroid/view/View;", "contentHeight", "collapseRotation", "", "expandRotation", "setTitle", "title", "", "setContentView", "view", "expand", "animate", StackTraceHelper.COLLAPSE_KEY, "toggle", "ensureMeasuredContentHeight", "Listener", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandablePanel extends LinearLayout {
    public static final int $stable = 8;
    private boolean _isExpanded;
    private final ImageView arrowImageView;
    private View bottomDivider;
    private float collapseRotation;
    private final ConstraintLayout contentContainer;
    private int contentHeight;
    private float expandRotation;
    private Listener listener;
    private Function0<Unit> onExpandListener;
    private ViewGroup titleBar;
    private final TextView titleTextView;

    /* JADX INFO: compiled from: ExpandablePanel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel$Listener;", "", "onExpanded", "", "panel", "Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel;", "onCollapsed", "onToggleRequested", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {

        /* JADX INFO: compiled from: ExpandablePanel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onToggleRequested(Listener listener, ExpandablePanel panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Listener.super.onToggleRequested(panel);
            }
        }

        void onCollapsed(ExpandablePanel panel);

        void onExpanded(ExpandablePanel panel);

        default void onToggleRequested(ExpandablePanel panel) {
            Intrinsics.checkNotNullParameter(panel, "panel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandablePanel(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandablePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandablePanel(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.expandRotation = 180.0f;
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.view_expandable_panel, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.titleTextView = textView;
        View viewFindViewById2 = findViewById(R.id.ivArrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.arrowImageView = imageView;
        View viewFindViewById3 = findViewById(R.id.contentContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById3;
        this.contentContainer = constraintLayout;
        View viewFindViewById4 = findViewById(R.id.titleBar);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.view.ViewGroup");
        this.titleBar = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.bottomDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        constraintLayout.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ExpandablePanel, i2, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ExpandablePanel_titleTextColor)) {
                textView.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandablePanel_titleTextColor, textView.getCurrentTextColor()));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ExpandablePanel_iconTint)) {
                imageView.setColorFilter(typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandablePanel_iconTint, textView.getCurrentTextColor()), PorterDuff.Mode.SRC_IN);
            }
            if (typedArrayObtainStyledAttributes.getInt(R.styleable.ExpandablePanel_iconPosition, 0) == 1) {
                this.titleBar.removeView(imageView);
                this.titleBar.addView(imageView, 0);
                this.collapseRotation = -90.0f;
                this.expandRotation = 0.0f;
                imageView.setRotation(-90.0f);
            }
            this.bottomDivider.setVisibility(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandablePanel_showBottomDivider, true) ? 0 : 8);
            typedArrayObtainStyledAttributes.recycle();
            findViewById(R.id.titleBar).setOnClickListener(new ExpandablePanel$$ExternalSyntheticLambda0(this, 0));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ ExpandablePanel(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(ExpandablePanel expandablePanel, View view) {
        Listener listener = expandablePanel.listener;
        if (listener == null) {
            expandablePanel.toggle();
        } else if (listener != null) {
            listener.onToggleRequested(expandablePanel);
        }
    }

    public static /* synthetic */ void collapse$default(ExpandablePanel expandablePanel, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        expandablePanel.collapse(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collapse$lambda$0$0(ExpandablePanel expandablePanel, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) MapViewExpandableWidget$$ExternalSyntheticOutline0.m(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
        expandablePanel.contentContainer.getLayoutParams().height = iIntValue;
        ConstraintLayout constraintLayout = expandablePanel.contentContainer;
        int i2 = expandablePanel.contentHeight;
        constraintLayout.setAlpha(i2 == 0 ? 0.0f : iIntValue / i2);
        expandablePanel.contentContainer.requestLayout();
        if (iIntValue == 0) {
            expandablePanel.contentContainer.setVisibility(8);
        }
    }

    private final void ensureMeasuredContentHeight() {
        if (this.contentHeight == 0) {
            this.contentContainer.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.contentHeight = RangesKt___RangesKt.coerceAtLeast(this.contentContainer.getMeasuredHeight(), 1);
        }
    }

    public static /* synthetic */ void expand$default(ExpandablePanel expandablePanel, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        expandablePanel.expand(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void expand$lambda$0$0(ExpandablePanel expandablePanel, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) MapViewExpandableWidget$$ExternalSyntheticOutline0.m(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
        expandablePanel.contentContainer.getLayoutParams().height = iIntValue;
        expandablePanel.contentContainer.setAlpha(iIntValue / expandablePanel.contentHeight);
        expandablePanel.contentContainer.requestLayout();
    }

    public final void collapse(boolean animate) {
        if (this._isExpanded) {
            this._isExpanded = false;
            ensureMeasuredContentHeight();
            if (!animate) {
                this.contentContainer.setVisibility(8);
                this.contentContainer.setAlpha(0.0f);
                this.arrowImageView.setRotation(this.collapseRotation);
                Listener listener = this.listener;
                if (listener != null) {
                    listener.onCollapsed(this);
                    return;
                }
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.contentHeight, 0);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.rabbitjj.jackjack.rabbit.ExpandablePanel$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ExpandablePanel.collapse$lambda$0$0(this.f$0, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
            this.arrowImageView.animate().rotation(this.collapseRotation).setDuration(300L).start();
            Listener listener2 = this.listener;
            if (listener2 != null) {
                listener2.onCollapsed(this);
            }
        }
    }

    public final void expand(boolean animate) {
        if (this._isExpanded) {
            return;
        }
        this._isExpanded = true;
        ensureMeasuredContentHeight();
        this.contentContainer.setVisibility(0);
        if (!animate) {
            this.contentContainer.setAlpha(1.0f);
            this.contentContainer.getLayoutParams().height = -2;
            this.contentContainer.requestLayout();
            this.arrowImageView.setRotation(this.expandRotation);
            Listener listener = this.listener;
            if (listener != null) {
                listener.onExpanded(this);
                return;
            }
            return;
        }
        this.contentContainer.setAlpha(0.0f);
        this.contentContainer.getLayoutParams().height = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.contentHeight);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.rabbitjj.jackjack.rabbit.ExpandablePanel$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ExpandablePanel.expand$lambda$0$0(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        this.arrowImageView.animate().rotation(this.expandRotation).setDuration(300L).start();
        Listener listener2 = this.listener;
        if (listener2 != null) {
            listener2.onExpanded(this);
        }
        Function0<Unit> function0 = this.onExpandListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Listener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean get_isExpanded() {
        return this._isExpanded;
    }

    public final void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.contentContainer.removeAllViews();
        this.contentContainer.addView(view);
        this.contentHeight = 0;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final void setOnExpandListener(Function0<Unit> listener) {
        this.onExpandListener = listener;
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.titleTextView.setText(title);
    }

    public final void toggle() {
        if (this._isExpanded) {
            collapse$default(this, false, 1, null);
        } else {
            expand$default(this, false, 1, null);
        }
    }
}
