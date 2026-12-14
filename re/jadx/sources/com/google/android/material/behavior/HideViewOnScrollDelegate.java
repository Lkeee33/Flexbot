package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public abstract class HideViewOnScrollDelegate {
    public abstract <V extends View> int getSize(@NonNull V v2, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int getViewEdge();

    public abstract ViewPropertyAnimator getViewTranslationAnimator(int i2, @NonNull View view);
}
