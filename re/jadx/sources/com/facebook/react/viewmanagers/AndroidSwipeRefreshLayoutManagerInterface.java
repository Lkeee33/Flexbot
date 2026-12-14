package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface AndroidSwipeRefreshLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColors(T t2, @Nullable ReadableArray readableArray);

    void setEnabled(T t2, boolean z2);

    void setNativeRefreshing(T t2, boolean z2);

    void setProgressBackgroundColor(T t2, @Nullable Integer num);

    void setProgressViewOffset(T t2, float f2);

    void setRefreshing(T t2, boolean z2);

    void setSize(T t2, @Nullable String str);
}
