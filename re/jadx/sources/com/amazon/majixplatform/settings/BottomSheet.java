package com.amazon.majixplatform.settings;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.amazon.majixplatform.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheet.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0013H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/majixplatform/settings/BottomSheet;", "Landroid/widget/PopupWindow;", "contentView", "Landroid/view/View;", "width", "", "height", "<init>", "(Landroid/view/View;II)V", "animationOccurring", "", "scrimLight", "scrimDark", "drawerView", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "show", "", "enterAnimation", "", "dismiss", "exitAnimation", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheet extends PopupWindow {
    private static final long ANIMATION_DURATION = 100;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean animationOccurring;
    private final FrameLayout drawerView;
    private final int scrimDark;
    private final int scrimLight;

    /* JADX INFO: compiled from: BottomSheet.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/majixplatform/settings/BottomSheet$Companion;", "", "<init>", "()V", "ANIMATION_DURATION", "", "getBottomSheet", "Lcom/amazon/majixplatform/settings/BottomSheet;", "context", "Landroid/content/Context;", "drawerContents", "Landroid/view/View;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BottomSheet getBottomSheet(Context context, View drawerContents) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(drawerContents, "drawerContents");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.bottom_sheet, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
            relativeLayout.setVisibility(4);
            ((FrameLayout) relativeLayout.findViewById(R.id.bottom_sheet_drawer)).addView(drawerContents);
            return new BottomSheet(relativeLayout, -1, -2, null);
        }
    }

    private BottomSheet(View view, int i2, int i3) {
        super(view, i2, i3, true);
        this.scrimLight = Color.argb(0, 0, 0, 0);
        this.scrimDark = Color.argb(150, 0, 0, 0);
        this.drawerView = (FrameLayout) view.findViewById(R.id.bottom_sheet_drawer);
    }

    public /* synthetic */ BottomSheet(View view, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, i2, i3);
    }

    private final void enterAnimation(float height) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new BottomSheet$$ExternalSyntheticLambda4(this, 0));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.scrimLight), Integer.valueOf(this.scrimDark));
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.majixplatform.settings.BottomSheet$$ExternalSyntheticLambda5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomSheet.enterAnimation$lambda$1(this.f$0, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.amazon.majixplatform.settings.BottomSheet$enterAnimation$2$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.animationOccurring = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.animationOccurring = true;
                this.this$0.getContentView().setVisibility(0);
            }
        });
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfObject);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enterAnimation$lambda$0$0(BottomSheet bottomSheet, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        FrameLayout frameLayout = bottomSheet.drawerView;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        frameLayout.setTranslationY(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enterAnimation$lambda$1(BottomSheet bottomSheet, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View contentView = bottomSheet.getContentView();
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        contentView.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    private final void exitAnimation(float height) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, height);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.majixplatform.settings.BottomSheet$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomSheet.exitAnimation$lambda$0$0(this.f$0, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.scrimDark), Integer.valueOf(this.scrimLight));
        valueAnimatorOfObject.addUpdateListener(new BottomSheet$$ExternalSyntheticLambda3(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.amazon.majixplatform.settings.BottomSheet$exitAnimation$2$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.animationOccurring = false;
                super/*android.widget.PopupWindow*/.dismiss();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.animationOccurring = true;
            }
        });
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfObject);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exitAnimation$lambda$0$0(BottomSheet bottomSheet, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        FrameLayout frameLayout = bottomSheet.drawerView;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        frameLayout.setTranslationY(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exitAnimation$lambda$1(BottomSheet bottomSheet, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View contentView = bottomSheet.getContentView();
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        contentView.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(BottomSheet bottomSheet) {
        bottomSheet.enterAnimation(bottomSheet.drawerView.getHeight());
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.animationOccurring) {
            return;
        }
        exitAnimation(this.drawerView.getHeight());
    }

    public final void show() {
        if (this.animationOccurring) {
            return;
        }
        int i2 = 0;
        this.drawerView.post(new BottomSheet$$ExternalSyntheticLambda0(this, i2));
        getContentView().findViewById(R.id.background_view).setOnClickListener(new BottomSheet$$ExternalSyntheticLambda1(this, i2));
        showAtLocation(getContentView(), 80, 0, 0);
    }
}
