package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface VirtualViewExperimentalManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setInitialHidden(T t2, boolean z2);

    void setRemoveClippedSubviews(T t2, boolean z2);

    void setRenderState(T t2, int i2);
}
