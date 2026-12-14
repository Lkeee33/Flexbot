package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNGestureHandlerDetectorManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setHandlerTags(T t2, @Nullable ReadableArray readableArray);

    void setModuleId(T t2, int i2);

    void setPointerEvents(T t2, @Nullable String str);

    void setVirtualChildren(T t2, @Nullable ReadableArray readableArray);
}
