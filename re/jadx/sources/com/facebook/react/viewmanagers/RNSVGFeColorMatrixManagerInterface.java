package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSVGFeColorMatrixManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setHeight(T t2, Dynamic dynamic);

    void setIn1(T t2, @Nullable String str);

    void setResult(T t2, @Nullable String str);

    void setType(T t2, @Nullable String str);

    void setValues(T t2, @Nullable ReadableArray readableArray);

    void setWidth(T t2, Dynamic dynamic);

    void setX(T t2, Dynamic dynamic);

    void setY(T t2, Dynamic dynamic);
}
