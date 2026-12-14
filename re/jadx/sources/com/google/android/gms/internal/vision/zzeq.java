package com.google.android.gms.internal.vision;

import java.util.Comparator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzeq implements Comparator<zzeo> {
    @Override // java.util.Comparator
    public final int compare(zzeo zzeoVar, zzeo zzeoVar2) {
        zzeo zzeoVar3 = zzeoVar;
        zzeo zzeoVar4 = zzeoVar2;
        zzeoVar3.getClass();
        int size = zzeoVar3.size();
        zzeoVar4.getClass();
        int size2 = zzeoVar4.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!(i2 < size)) {
                break;
            }
            if (!(i3 < size2)) {
                break;
            }
            int i4 = i2 + 1;
            try {
                int i5 = i3 + 1;
                try {
                    int iCompare = Integer.compare(zzeo.zza(zzeoVar3.zzai(i2)), zzeo.zza(zzeoVar4.zzai(i3)));
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    i2 = i4;
                    i3 = i5;
                } catch (IndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            } catch (IndexOutOfBoundsException e3) {
                throw new NoSuchElementException(e3.getMessage());
            }
        }
        return Integer.compare(zzeoVar3.size(), zzeoVar4.size());
    }
}
