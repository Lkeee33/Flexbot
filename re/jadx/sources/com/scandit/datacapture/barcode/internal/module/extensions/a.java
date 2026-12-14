package com.scandit.datacapture.barcode.internal.module.extensions;

import android.graphics.Color;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: loaded from: classes19.dex */
public abstract class a {
    public static final int a(int i2, int i3) {
        return (i2 & 16777215) | (RangesKt___RangesKt.coerceIn(i3, 0, 255) << 24);
    }

    public static final String a(int i2) {
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("#%06X%02X", "format(...)", 2, new Object[]{Integer.valueOf(i2 & 16777215), Integer.valueOf(Color.alpha(i2))});
    }
}
