package com.withpersona.sdk2.markwon.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes19.dex */
public final class Dip {
    public final float density;

    public Dip(float f2) {
        this.density = f2;
    }

    @NonNull
    public static Dip create(float f2) {
        return new Dip(f2);
    }

    @NonNull
    public static Dip create(@NonNull Context context) {
        return new Dip(context.getResources().getDisplayMetrics().density);
    }

    public final int toPx(int i2) {
        return (int) ((i2 * this.density) + 0.5f);
    }
}
