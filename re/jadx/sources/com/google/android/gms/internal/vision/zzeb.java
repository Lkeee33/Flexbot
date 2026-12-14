package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzeb {
    public static int zzx(int i2) {
        if (i2 > 0 && i2 <= 14) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(45);
        sb.append(i2);
        sb.append(" is not a valid enum BarcodeFormat");
        throw new IllegalArgumentException(sb.toString());
    }
}
