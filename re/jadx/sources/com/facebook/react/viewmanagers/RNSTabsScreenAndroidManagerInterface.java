package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSTabsScreenAndroidManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBadgeValue(T t2, @Nullable String str);

    void setDrawableIconResourceName(T t2, @Nullable String str);

    void setImageIconResource(T t2, @Nullable ReadableMap readableMap);

    void setPreventNativeSelection(T t2, boolean z2);

    void setScreenKey(T t2, @Nullable String str);

    void setSelectedDrawableIconResourceName(T t2, @Nullable String str);

    void setSelectedImageIconResource(T t2, @Nullable ReadableMap readableMap);

    void setSpecialEffects(T t2, @Nullable ReadableMap readableMap);

    void setStandardAppearance(T t2, @Nullable ReadableMap readableMap);

    void setTabBarItemAccessibilityLabel(T t2, @Nullable String str);

    void setTabBarItemTestID(T t2, @Nullable String str);

    void setTitle(T t2, @Nullable String str);
}
