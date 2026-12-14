package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.FadeThroughUpdateListener;
import com.google.android.material.internal.MultiViewUpdateListener;
import com.google.android.material.internal.RectEvaluator;
import com.google.android.material.internal.ReversableAnimatedValueInterpolator;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate$$ExternalSyntheticLambda2;

/* JADX INFO: loaded from: classes12.dex */
public final class SearchViewAnimationHelper {
    private static final float CONTENT_FROM_SCALE = 0.95f;
    private static final long HIDE_CLEAR_BUTTON_ALPHA_DURATION_MS = 42;
    private static final long HIDE_CLEAR_BUTTON_ALPHA_START_DELAY_MS = 0;
    private static final long HIDE_CONTENT_ALPHA_DURATION_MS = 83;
    private static final long HIDE_CONTENT_ALPHA_START_DELAY_MS = 0;
    private static final long HIDE_CONTENT_SCALE_DURATION_MS = 250;
    private static final long HIDE_DURATION_MS = 250;
    private static final long HIDE_TRANSLATE_DURATION_MS = 300;
    private static final long SHOW_CLEAR_BUTTON_ALPHA_DURATION_MS = 50;
    private static final long SHOW_CLEAR_BUTTON_ALPHA_START_DELAY_MS = 250;
    private static final long SHOW_CONTENT_ALPHA_DURATION_MS = 150;
    private static final long SHOW_CONTENT_ALPHA_START_DELAY_MS = 75;
    private static final long SHOW_CONTENT_SCALE_DURATION_MS = 300;
    private static final long SHOW_DURATION_MS = 300;
    private static final long SHOW_SCRIM_ALPHA_DURATION_MS = 100;
    private static final long SHOW_TRANSLATE_DURATION_MS = 350;
    private static final long SHOW_TRANSLATE_KEYBOARD_START_DELAY_MS = 150;
    public final MaterialMainContainerBackHelper backHelper;

    @Nullable
    public AnimatorSet backProgressAnimatorSet;
    public final ImageButton clearButton;
    public final TouchObserverFrameLayout contentContainer;
    public final View divider;
    public final Toolbar dummyToolbar;
    public final EditText editText;
    public final FrameLayout headerContainer;
    public final ClippableRoundedCornerLayout rootView;
    public final View scrim;
    public SearchBar searchBar;
    public final TextView searchPrefix;
    public final SearchView searchView;
    public final LinearLayout textContainer;
    public final MaterialToolbar toolbar;
    public final FrameLayout toolbarContainer;

    public static void $r8$lambda$vLKXwFLXxRHmsCNvQJriam5y7fU(SearchViewAnimationHelper searchViewAnimationHelper, float f2, float[] fArr, Rect rect, ValueAnimator valueAnimator) {
        float[] fArrLerpCornerRadii = lerpCornerRadii(f2, fArr, valueAnimator.getAnimatedFraction());
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchViewAnimationHelper.rootView;
        clippableRoundedCornerLayout.getClass();
        clippableRoundedCornerLayout.updateClipBoundsAndCornerRadii(fArrLerpCornerRadii, rect.left, rect.top, rect.right, rect.bottom);
    }

    public SearchViewAnimationHelper(SearchView searchView) {
        this.searchView = searchView;
        this.scrim = searchView.scrim;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.rootView;
        this.rootView = clippableRoundedCornerLayout;
        this.headerContainer = searchView.headerContainer;
        this.toolbarContainer = searchView.toolbarContainer;
        this.toolbar = searchView.toolbar;
        this.dummyToolbar = searchView.dummyToolbar;
        this.searchPrefix = searchView.searchPrefix;
        this.editText = searchView.editText;
        this.clearButton = searchView.clearButton;
        this.divider = searchView.divider;
        this.contentContainer = searchView.contentContainer;
        this.textContainer = searchView.textContainer;
        this.backHelper = new MaterialMainContainerBackHelper(clippableRoundedCornerLayout);
    }

    public static void access$200(SearchViewAnimationHelper searchViewAnimationHelper, float f2) {
        ActionMenuView actionMenuView;
        searchViewAnimationHelper.clearButton.setAlpha(f2);
        searchViewAnimationHelper.divider.setAlpha(f2);
        searchViewAnimationHelper.contentContainer.setAlpha(f2);
        if (!searchViewAnimationHelper.searchView.animatedMenuItems || (actionMenuView = ToolbarUtils.getActionMenuView(searchViewAnimationHelper.toolbar)) == null) {
            return;
        }
        actionMenuView.setAlpha(f2);
    }

    public static AnimatorSet getTranslationAnimator(View view, int i2, int i3, boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i2, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationXListener(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i3, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.translationYListener(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z2 ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addBackButtonAnimatorIfNeeded$3(ImageButton imageButton, ValueAnimator valueAnimator) {
        imageButton.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addDrawerArrowDrawableAnimatorIfNeeded$4(DrawerArrowDrawable drawerArrowDrawable, ValueAnimator valueAnimator) {
        drawerArrowDrawable.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addFadeThroughDrawableAnimatorIfNeeded$5(FadeThroughDrawable fadeThroughDrawable, ValueAnimator valueAnimator) {
        fadeThroughDrawable.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private static float[] lerpCornerRadii(float f2, float[] fArr, float f3) {
        return new float[]{AnimationUtils.lerp(f2, fArr[0], f3), AnimationUtils.lerp(f2, fArr[1], f3), AnimationUtils.lerp(f2, fArr[2], f3), AnimationUtils.lerp(f2, fArr[3], f3), AnimationUtils.lerp(f2, fArr[4], f3), AnimationUtils.lerp(f2, fArr[5], f3), AnimationUtils.lerp(f2, fArr[6], f3), AnimationUtils.lerp(f2, fArr[7], f3)};
    }

    private static float[] maxCornerRadii(float[] fArr, float[] fArr2) {
        return new float[]{Math.max(fArr[0], fArr2[0]), Math.max(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3]), Math.max(fArr[4], fArr2[4]), Math.max(fArr[5], fArr2[5]), Math.max(fArr[6], fArr2[6]), Math.max(fArr[7], fArr2[7])};
    }

    public final void addBackButtonProgressAnimatorIfNeeded(AnimatorSet animatorSet) {
        ImageButton navigationIconButton = ToolbarUtils.getNavigationIconButton(this.toolbar);
        if (navigationIconButton == null) {
            return;
        }
        Drawable drawableUnwrap = DrawableCompat.unwrap(navigationIconButton.getDrawable());
        if (!this.searchView.animatedNavigationIcon) {
            if (drawableUnwrap instanceof DrawerArrowDrawable) {
                ((DrawerArrowDrawable) drawableUnwrap).setProgress(1.0f);
            }
            if (drawableUnwrap instanceof FadeThroughDrawable) {
                ((FadeThroughDrawable) drawableUnwrap).setProgress(1.0f);
                return;
            }
            return;
        }
        int i2 = 0;
        int i3 = 1;
        if (drawableUnwrap instanceof DrawerArrowDrawable) {
            final DrawerArrowDrawable drawerArrowDrawable = (DrawerArrowDrawable) drawableUnwrap;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.SearchViewAnimationHelper$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SearchViewAnimationHelper.lambda$addDrawerArrowDrawableAnimatorIfNeeded$4(drawerArrowDrawable, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableUnwrap instanceof FadeThroughDrawable) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new SearchViewAnimationHelper$$ExternalSyntheticLambda3((FadeThroughDrawable) drawableUnwrap, i2));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
        SearchBar searchBar = this.searchBar;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new SheetDelegate$$ExternalSyntheticLambda2(navigationIconButton, i3));
        animatorSet.playTogether(valueAnimatorOfFloat3);
    }

    public final AnimatorSet getButtonsTranslationAnimator(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.toolbar;
        ImageButton navigationIconButton = ToolbarUtils.getNavigationIconButton(materialToolbar);
        if (navigationIconButton != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getTranslationXBetweenViews(ToolbarUtils.getNavigationIconButton(this.searchBar), navigationIconButton), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationXListener(navigationIconButton));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(getFromTranslationY(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.translationYListener(navigationIconButton));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuView = ToolbarUtils.getActionMenuView(materialToolbar);
        if (actionMenuView != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(getTranslationXBetweenViews(ToolbarUtils.getActionMenuView(this.searchBar), actionMenuView), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(MultiViewUpdateListener.translationXListener(actionMenuView));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(getFromTranslationY(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(MultiViewUpdateListener.translationYListener(actionMenuView));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z2 ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x025f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:80:0x029c  */
    public final AnimatorSet getExpandCollapseAnimatorSet(final boolean z2) {
        EditText editText;
        long j2;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.backProgressAnimatorSet == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            addBackButtonProgressAnimatorIfNeeded(animatorSet2);
            animatorSet2.setDuration(z2 ? 300L : 250L);
            animatorSet2.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
            animatorSet.playTogether(animatorSet2, getButtonsTranslationAnimator(z2));
        }
        TimeInterpolator timeInterpolator = z2 ? AnimationUtils.LINEAR_INTERPOLATOR : AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z2 ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.alphaListener(this.scrim));
        MaterialMainContainerBackHelper materialMainContainerBackHelper = this.backHelper;
        Rect rectCalculateRectFromBounds = materialMainContainerBackHelper.initialHideToClipBounds;
        Rect rectCalculateOffsetRectFromBounds = materialMainContainerBackHelper.initialHideFromClipBounds;
        SearchView searchView = this.searchView;
        if (rectCalculateRectFromBounds == null) {
            rectCalculateRectFromBounds = ViewUtils.calculateRectFromBounds(searchView);
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.rootView;
        if (rectCalculateOffsetRectFromBounds == null) {
            rectCalculateOffsetRectFromBounds = ViewUtils.calculateOffsetRectFromBounds(clippableRoundedCornerLayout, this.searchBar);
        }
        final Rect rect = new Rect(rectCalculateOffsetRectFromBounds);
        final float topLeftCornerResolvedSize = this.searchBar.backgroundShape.getTopLeftCornerResolvedSize();
        final float[] fArrMaxCornerRadii = maxCornerRadii(clippableRoundedCornerLayout.cornerRadii, materialMainContainerBackHelper.getExpandedCornerRadii());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(rect), rectCalculateOffsetRectFromBounds, rectCalculateRectFromBounds);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.SearchViewAnimationHelper$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SearchViewAnimationHelper.$r8$lambda$vLKXwFLXxRHmsCNvQJriam5y7fU(this.f$0, topLeftCornerResolvedSize, fArrMaxCornerRadii, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z2 ? 300L : 250L);
        TimeInterpolator timeInterpolator2 = AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        valueAnimatorOfObject.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z2 ? 50L : HIDE_CLEAR_BUTTON_ALPHA_DURATION_MS);
        valueAnimatorOfFloat2.setStartDelay(z2 ? 250L : 0L);
        TimeInterpolator timeInterpolator3 = AnimationUtils.LINEAR_INTERPOLATOR;
        valueAnimatorOfFloat2.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator3));
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.alphaListener(this.clearButton));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z2 ? 150L : HIDE_CONTENT_ALPHA_DURATION_MS);
        valueAnimatorOfFloat3.setStartDelay(z2 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator3));
        View view = this.divider;
        TouchObserverFrameLayout touchObserverFrameLayout = this.contentContainer;
        valueAnimatorOfFloat3.addUpdateListener(MultiViewUpdateListener.alphaListener(view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator2));
        valueAnimatorOfFloat4.addUpdateListener(MultiViewUpdateListener.translationYListener(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator2));
        valueAnimatorOfFloat5.addUpdateListener(MultiViewUpdateListener.scaleListener(touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        View view2 = this.headerContainer;
        AnimatorSet translationAnimator = getTranslationAnimator(view2, getFromTranslationXEnd(view2), getFromTranslationY(), z2);
        Toolbar toolbar = this.dummyToolbar;
        Animator translationAnimator2 = getTranslationAnimator(toolbar, getFromTranslationXEnd(toolbar), getFromTranslationY(), z2);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator2));
        if (searchView.animatedMenuItems) {
            valueAnimatorOfFloat6.addUpdateListener(new FadeThroughUpdateListener(ToolbarUtils.getActionMenuView(toolbar), ToolbarUtils.getActionMenuView(this.toolbar)));
        }
        EditText editText2 = this.editText;
        AnimatorSet translationAnimatorForText = getTranslationAnimatorForText(editText2, z2);
        Animator translationAnimatorForText2 = getTranslationAnimatorForText(this.searchPrefix, z2);
        AnimatorSet animatorSet4 = new AnimatorSet();
        if (this.searchBar != null) {
            editText = editText2;
            if (!TextUtils.equals(editText2.getText(), this.searchBar.textView.getText())) {
                ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.SearchViewAnimationHelper$$ExternalSyntheticLambda4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SearchViewAnimationHelper searchViewAnimationHelper = this.f$0;
                        searchViewAnimationHelper.editText.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        searchViewAnimationHelper.searchBar.textView.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
                animatorSet4.playTogether(valueAnimatorOfFloat7);
            }
            if (this.searchBar == null && TextUtils.equals(editText.getText(), this.searchBar.textView.getText())) {
                final Rect rect2 = new Rect(0, 0, editText.getWidth(), editText.getHeight());
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.searchBar.textView.getWidth(), editText.getWidth());
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.SearchViewAnimationHelper$$ExternalSyntheticLambda0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SearchViewAnimationHelper searchViewAnimationHelper = this.f$0;
                        searchViewAnimationHelper.getClass();
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        Rect rect3 = rect2;
                        rect3.right = iIntValue;
                        searchViewAnimationHelper.editText.setClipBounds(rect3);
                    }
                });
                animatorSet4.playTogether(valueAnimatorOfInt);
            }
            if (z2) {
                j2 = 300;
            } else {
                j2 = 250;
            }
            animatorSet4.setDuration(j2);
            animatorSet4.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator3));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, translationAnimator, translationAnimator2, valueAnimatorOfFloat6, translationAnimatorForText, translationAnimatorForText2, animatorSet4);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    boolean z3 = z2;
                    float f2 = z3 ? 1.0f : 0.0f;
                    SearchViewAnimationHelper searchViewAnimationHelper = SearchViewAnimationHelper.this;
                    SearchViewAnimationHelper.access$200(searchViewAnimationHelper, f2);
                    searchViewAnimationHelper.editText.setAlpha(1.0f);
                    if (searchViewAnimationHelper.searchBar != null) {
                        searchViewAnimationHelper.searchBar.textView.setAlpha(1.0f);
                    }
                    searchViewAnimationHelper.editText.setClipBounds(null);
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = searchViewAnimationHelper.rootView;
                    clippableRoundedCornerLayout2.path = null;
                    clippableRoundedCornerLayout2.cornerRadii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    clippableRoundedCornerLayout2.invalidate();
                    if (z3) {
                        return;
                    }
                    searchViewAnimationHelper.backHelper.expandedCornerRadii = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    SearchViewAnimationHelper.access$200(SearchViewAnimationHelper.this, z2 ? 0.0f : 1.0f);
                }
            });
            return animatorSet;
        }
        editText = editText2;
        if (this.searchBar == null) {
        }
        if (z2) {
            j2 = 300;
        } else {
            j2 = 250;
        }
        animatorSet4.setDuration(j2);
        animatorSet4.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, timeInterpolator3));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, translationAnimator, translationAnimator2, valueAnimatorOfFloat6, translationAnimatorForText, translationAnimatorForText2, animatorSet4);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                boolean z3 = z2;
                float f2 = z3 ? 1.0f : 0.0f;
                SearchViewAnimationHelper searchViewAnimationHelper = SearchViewAnimationHelper.this;
                SearchViewAnimationHelper.access$200(searchViewAnimationHelper, f2);
                searchViewAnimationHelper.editText.setAlpha(1.0f);
                if (searchViewAnimationHelper.searchBar != null) {
                    searchViewAnimationHelper.searchBar.textView.setAlpha(1.0f);
                }
                searchViewAnimationHelper.editText.setClipBounds(null);
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = searchViewAnimationHelper.rootView;
                clippableRoundedCornerLayout2.path = null;
                clippableRoundedCornerLayout2.cornerRadii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                clippableRoundedCornerLayout2.invalidate();
                if (z3) {
                    return;
                }
                searchViewAnimationHelper.backHelper.expandedCornerRadii = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.access$200(SearchViewAnimationHelper.this, z2 ? 0.0f : 1.0f);
            }
        });
        return animatorSet;
    }

    public final int getFromTranslationXEnd(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int viewLeftFromSearchViewParent = getViewLeftFromSearchViewParent(this.searchBar);
        return ViewUtils.isLayoutRtl(this.searchBar) ? viewLeftFromSearchViewParent - marginEnd : ((this.searchBar.getWidth() + viewLeftFromSearchViewParent) + marginEnd) - this.searchView.getWidth();
    }

    public final int getFromTranslationY() {
        FrameLayout frameLayout = this.toolbarContainer;
        int height = (frameLayout.getHeight() / 2) + frameLayout.getTop();
        SearchBar searchBar = this.searchBar;
        int top = searchBar.getTop();
        for (ViewParent parent = searchBar.getParent(); (parent instanceof View) && parent != this.searchView.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return ((this.searchBar.getHeight() / 2) + top) - height;
    }

    public final AnimatorSet getTranslateAnimatorSet(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.rootView;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationYListener(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        addBackButtonProgressAnimatorIfNeeded(animatorSet);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        animatorSet.setDuration(z2 ? SHOW_TRANSLATE_DURATION_MS : 300L);
        return animatorSet;
    }

    public final AnimatorSet getTranslationAnimatorForText(View view, boolean z2) {
        TextView textView = this.searchBar.placeholderTextView;
        if (TextUtils.isEmpty(textView.getText()) || z2) {
            textView = this.searchBar.textView;
        }
        return getTranslationAnimator(view, getViewLeftFromSearchViewParent(textView) - (this.textContainer.getLeft() + view.getLeft()), getFromTranslationY(), z2);
    }

    public final int getTranslationXBetweenViews(@Nullable View view, @NonNull View view2) {
        if (view != null) {
            return getViewLeftFromSearchViewParent(view) - getViewLeftFromSearchViewParent(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.searchBar.getPaddingStart();
        int viewLeftFromSearchViewParent = getViewLeftFromSearchViewParent(this.searchBar);
        return ViewUtils.isLayoutRtl(this.searchBar) ? (((this.searchBar.getWidth() + viewLeftFromSearchViewParent) + marginStart) - paddingStart) - this.searchView.getRight() : (viewLeftFromSearchViewParent - marginStart) + paddingStart;
    }

    public final int getViewLeftFromSearchViewParent(@NonNull View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.searchView.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    public final AnimatorSet hide() {
        SearchBar searchBar = this.searchBar;
        SearchView searchView = this.searchView;
        if (searchBar != null) {
            if (searchView.isAdjustNothingSoftInputMode()) {
                searchView.clearFocusAndHideKeyboard();
            }
            AnimatorSet expandCollapseAnimatorSet = getExpandCollapseAnimatorSet(false);
            expandCollapseAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    SearchViewAnimationHelper searchViewAnimationHelper = SearchViewAnimationHelper.this;
                    searchViewAnimationHelper.rootView.setVisibility(8);
                    if (!searchViewAnimationHelper.searchView.isAdjustNothingSoftInputMode()) {
                        searchViewAnimationHelper.searchView.clearFocusAndHideKeyboard();
                    }
                    searchViewAnimationHelper.searchView.setTransitionState(SearchView.TransitionState.HIDDEN, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    SearchViewAnimationHelper.this.searchView.setTransitionState(SearchView.TransitionState.HIDING, true);
                }
            });
            expandCollapseAnimatorSet.start();
            return expandCollapseAnimatorSet;
        }
        if (searchView.isAdjustNothingSoftInputMode()) {
            searchView.clearFocusAndHideKeyboard();
        }
        AnimatorSet translateAnimatorSet = getTranslateAnimatorSet(false);
        translateAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SearchViewAnimationHelper searchViewAnimationHelper = SearchViewAnimationHelper.this;
                searchViewAnimationHelper.rootView.setVisibility(8);
                if (!searchViewAnimationHelper.searchView.isAdjustNothingSoftInputMode()) {
                    searchViewAnimationHelper.searchView.clearFocusAndHideKeyboard();
                }
                searchViewAnimationHelper.searchView.setTransitionState(SearchView.TransitionState.HIDDEN, true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.searchView.setTransitionState(SearchView.TransitionState.HIDING, true);
            }
        });
        translateAnimatorSet.start();
        return translateAnimatorSet;
    }
}
