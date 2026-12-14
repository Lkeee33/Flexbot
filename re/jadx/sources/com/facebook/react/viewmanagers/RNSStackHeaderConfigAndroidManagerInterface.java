package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSStackHeaderConfigAndroidManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBackButtonDrawableIconResourceName(T t2, @Nullable String str);

    void setBackButtonHidden(T t2, boolean z2);

    void setBackButtonImageIconResource(T t2, @Nullable ReadableMap readableMap);

    void setBackButtonTintColor(T t2, @Nullable Integer num);

    void setHidden(T t2, boolean z2);

    void setScrollFlagEnterAlways(T t2, boolean z2);

    void setScrollFlagEnterAlwaysCollapsed(T t2, boolean z2);

    void setScrollFlagExitUntilCollapsed(T t2, boolean z2);

    void setScrollFlagScroll(T t2, boolean z2);

    void setScrollFlagSnap(T t2, boolean z2);

    void setTitle(T t2, @Nullable String str);

    void setTransparent(T t2, boolean z2);

    void setType(T t2, @Nullable String str);
}
