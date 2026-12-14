package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface ModalHostViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAllowSwipeDismissal(T t2, boolean z2);

    void setAnimated(T t2, boolean z2);

    void setAnimationType(T t2, @Nullable String str);

    void setHardwareAccelerated(T t2, boolean z2);

    void setIdentifier(T t2, int i2);

    void setNavigationBarTranslucent(T t2, boolean z2);

    void setPresentationStyle(T t2, @Nullable String str);

    void setStatusBarTranslucent(T t2, boolean z2);

    void setSupportedOrientations(T t2, @Nullable ReadableArray readableArray);

    void setTransparent(T t2, boolean z2);

    void setVisible(T t2, boolean z2);
}
