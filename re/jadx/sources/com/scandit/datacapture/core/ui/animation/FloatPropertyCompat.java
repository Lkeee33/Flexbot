package com.scandit.datacapture.core.ui.animation;

import android.annotation.TargetApi;
import android.util.FloatProperty;

/* JADX INFO: loaded from: classes19.dex */
public abstract class FloatPropertyCompat<T> {
    @TargetApi(24)
    public static <T> FloatPropertyCompat<T> createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        floatProperty.getName();
        return new u(floatProperty);
    }

    public abstract float getValue(T t2);

    public abstract void setValue(T t2, float f2);
}
