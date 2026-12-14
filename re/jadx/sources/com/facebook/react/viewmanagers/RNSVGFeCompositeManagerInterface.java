package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSVGFeCompositeManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setHeight(T t2, Dynamic dynamic);

    void setIn1(T t2, @Nullable String str);

    void setIn2(T t2, @Nullable String str);

    void setK1(T t2, float f2);

    void setK2(T t2, float f2);

    void setK3(T t2, float f2);

    void setK4(T t2, float f2);

    void setOperator1(T t2, @Nullable String str);

    void setResult(T t2, @Nullable String str);

    void setWidth(T t2, Dynamic dynamic);

    void setX(T t2, Dynamic dynamic);

    void setY(T t2, Dynamic dynamic);
}
