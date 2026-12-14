package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSScrollViewMarkerManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBottomScrollEdgeEffect(T t2, @Nullable String str);

    void setLeftScrollEdgeEffect(T t2, @Nullable String str);

    void setRightScrollEdgeEffect(T t2, @Nullable String str);

    void setTopScrollEdgeEffect(T t2, @Nullable String str);
}
