package com.amazon.rabbit.android.geofence.geofencemap;

import android.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: ColorUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"getRGBColor", "", "fillColor", "getAlpha", "", "RabbitAndroidStandardDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ColorUtilKt {
    public static final double getAlpha(int i2) {
        return ((double) Color.alpha(i2)) / 255.0d;
    }

    public static final int getRGBColor(int i2) {
        return Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
    }
}
