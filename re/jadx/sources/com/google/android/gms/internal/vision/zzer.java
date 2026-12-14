package com.google.android.gms.internal.vision;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class zzer implements zzet {
    private zzer() {
    }

    public /* synthetic */ zzer(int i2) {
        this();
    }

    @Override // com.google.android.gms.internal.vision.zzet
    public final byte[] zzd(int i2, int i3, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }
}
