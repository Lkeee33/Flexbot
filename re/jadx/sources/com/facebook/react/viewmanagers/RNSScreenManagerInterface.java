package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSScreenManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setActivityState(T t2, float f2);

    void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(T t2, boolean z2);

    void setBottomScrollEdgeEffect(T t2, @Nullable String str);

    void setCustomAnimationOnSwipe(T t2, boolean z2);

    void setFullScreenSwipeEnabled(T t2, @Nullable String str);

    void setFullScreenSwipeShadowEnabled(T t2, boolean z2);

    void setGestureEnabled(T t2, boolean z2);

    void setGestureResponseDistance(T t2, @Nullable ReadableMap readableMap);

    void setHideKeyboardOnSwipe(T t2, boolean z2);

    void setHomeIndicatorHidden(T t2, boolean z2);

    void setIos26AllowInteractionsDuringTransition(T t2, boolean z2);

    void setLeftScrollEdgeEffect(T t2, @Nullable String str);

    void setNativeBackButtonDismissalEnabled(T t2, boolean z2);

    void setNavigationBarColor(T t2, @Nullable Integer num);

    void setNavigationBarHidden(T t2, boolean z2);

    void setNavigationBarTranslucent(T t2, boolean z2);

    void setPreventNativeDismiss(T t2, boolean z2);

    void setReplaceAnimation(T t2, @Nullable String str);

    void setRightScrollEdgeEffect(T t2, @Nullable String str);

    void setScreenId(T t2, @Nullable String str);

    void setScreenOrientation(T t2, @Nullable String str);

    void setSheetAllowedDetents(T t2, @Nullable ReadableArray readableArray);

    void setSheetCornerRadius(T t2, float f2);

    void setSheetDefaultResizeAnimationEnabled(T t2, boolean z2);

    void setSheetElevation(T t2, int i2);

    void setSheetExpandsWhenScrolledToEdge(T t2, boolean z2);

    void setSheetGrabberVisible(T t2, boolean z2);

    void setSheetInitialDetent(T t2, int i2);

    void setSheetLargestUndimmedDetent(T t2, int i2);

    void setSheetShouldOverflowTopInset(T t2, boolean z2);

    void setStackAnimation(T t2, @Nullable String str);

    void setStackPresentation(T t2, @Nullable String str);

    void setStatusBarAnimation(T t2, @Nullable String str);

    void setStatusBarColor(T t2, @Nullable Integer num);

    void setStatusBarHidden(T t2, boolean z2);

    void setStatusBarStyle(T t2, @Nullable String str);

    void setStatusBarTranslucent(T t2, boolean z2);

    void setSwipeDirection(T t2, @Nullable String str);

    void setSynchronousShadowStateUpdatesEnabled(T t2, boolean z2);

    void setTopScrollEdgeEffect(T t2, @Nullable String str);

    void setTransitionDuration(T t2, int i2);
}
