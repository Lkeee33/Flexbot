package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSVGFeMergeManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setHeight(T t2, Dynamic dynamic);

    void setNodes(T t2, @Nullable ReadableArray readableArray);

    void setResult(T t2, @Nullable String str);

    void setWidth(T t2, Dynamic dynamic);

    void setX(T t2, Dynamic dynamic);

    void setY(T t2, Dynamic dynamic);
}
