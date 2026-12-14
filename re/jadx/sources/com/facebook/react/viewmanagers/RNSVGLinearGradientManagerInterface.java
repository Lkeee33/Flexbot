package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSVGLinearGradientManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setClipPath(T t2, @Nullable String str);

    void setClipRule(T t2, int i2);

    void setDisplay(T t2, @Nullable String str);

    void setGradient(T t2, @Nullable ReadableArray readableArray);

    void setGradientTransform(T t2, @Nullable ReadableArray readableArray);

    void setGradientUnits(T t2, int i2);

    void setMarkerEnd(T t2, @Nullable String str);

    void setMarkerMid(T t2, @Nullable String str);

    void setMarkerStart(T t2, @Nullable String str);

    void setMask(T t2, @Nullable String str);

    void setMatrix(T t2, @Nullable ReadableArray readableArray);

    void setName(T t2, @Nullable String str);

    void setOpacity(T t2, float f2);

    void setPointerEvents(T t2, @Nullable String str);

    void setResponsible(T t2, boolean z2);

    void setX1(T t2, Dynamic dynamic);

    void setX2(T t2, Dynamic dynamic);

    void setY1(T t2, Dynamic dynamic);

    void setY2(T t2, Dynamic dynamic);
}
