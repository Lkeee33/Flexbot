package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNGestureHandlerButtonManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setActiveOpacity(T t2, float f2);

    void setActiveScale(T t2, float f2);

    void setActiveUnderlayOpacity(T t2, float f2);

    void setBorderBlockColor(T t2, @Nullable Integer num);

    void setBorderBlockEndColor(T t2, @Nullable Integer num);

    void setBorderBlockStartColor(T t2, @Nullable Integer num);

    void setBorderBottomColor(T t2, @Nullable Integer num);

    void setBorderBottomEndRadius(T t2, Dynamic dynamic);

    void setBorderBottomLeftRadius(T t2, Dynamic dynamic);

    void setBorderBottomRightRadius(T t2, Dynamic dynamic);

    void setBorderBottomStartRadius(T t2, Dynamic dynamic);

    void setBorderBottomWidth(T t2, float f2);

    void setBorderColor(T t2, @Nullable Integer num);

    void setBorderEndColor(T t2, @Nullable Integer num);

    void setBorderEndEndRadius(T t2, Dynamic dynamic);

    void setBorderEndStartRadius(T t2, Dynamic dynamic);

    void setBorderEndWidth(T t2, float f2);

    void setBorderLeftColor(T t2, @Nullable Integer num);

    void setBorderLeftWidth(T t2, float f2);

    void setBorderRadius(T t2, Dynamic dynamic);

    void setBorderRightColor(T t2, @Nullable Integer num);

    void setBorderRightWidth(T t2, float f2);

    void setBorderStartColor(T t2, @Nullable Integer num);

    void setBorderStartEndRadius(T t2, Dynamic dynamic);

    void setBorderStartStartRadius(T t2, Dynamic dynamic);

    void setBorderStartWidth(T t2, float f2);

    void setBorderStyle(T t2, @Nullable String str);

    void setBorderTopColor(T t2, @Nullable Integer num);

    void setBorderTopEndRadius(T t2, Dynamic dynamic);

    void setBorderTopLeftRadius(T t2, Dynamic dynamic);

    void setBorderTopRightRadius(T t2, Dynamic dynamic);

    void setBorderTopStartRadius(T t2, Dynamic dynamic);

    void setBorderTopWidth(T t2, float f2);

    void setBorderWidth(T t2, float f2);

    void setBorderless(T t2, boolean z2);

    void setDefaultOpacity(T t2, float f2);

    void setDefaultScale(T t2, float f2);

    void setDefaultUnderlayOpacity(T t2, float f2);

    void setEnabled(T t2, boolean z2);

    void setExclusive(T t2, boolean z2);

    void setForeground(T t2, boolean z2);

    void setLongPressAnimationOutDuration(T t2, int i2);

    void setLongPressDuration(T t2, int i2);

    void setNeedsOffscreenAlphaCompositing(T t2, boolean z2);

    void setOverflow(T t2, @Nullable String str);

    void setPointerEvents(T t2, @Nullable String str);

    void setRippleColor(T t2, @Nullable Integer num);

    void setRippleRadius(T t2, int i2);

    void setTapAnimationInDuration(T t2, int i2);

    void setTapAnimationOutDuration(T t2, int i2);

    void setTouchSoundDisabled(T t2, boolean z2);

    void setUnderlayColor(T t2, @Nullable Integer num);
}
