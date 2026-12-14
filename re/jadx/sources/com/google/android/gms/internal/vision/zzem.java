package com.google.android.gms.internal.vision;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzem extends zzef<Boolean> implements zzhr, RandomAccess {
    private static final zzem zzrv;
    public int size;
    public boolean[] zzrw;

    static {
        zzem zzemVar = new zzem();
        zzrv = zzemVar;
        zzemVar.zzrl = false;
    }

    public zzem() {
        this(new boolean[10], 0);
    }

    public zzem(boolean[] zArr, int i2) {
        this.zzrw = zArr;
        this.size = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        zza(i2, ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zzcj();
        zzga.checkNotNull(collection);
        if (!(collection instanceof zzem)) {
            return super.addAll(collection);
        }
        zzem zzemVar = (zzem) collection;
        int i2 = zzemVar.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        boolean[] zArr = this.zzrw;
        if (i4 > zArr.length) {
            this.zzrw = Arrays.copyOf(zArr, i4);
        }
        System.arraycopy(zzemVar.zzrw, 0, this.zzrw, this.size, zzemVar.size);
        this.size = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addBoolean(boolean z2) {
        zza(this.size, z2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzem)) {
            return super.equals(obj);
        }
        zzem zzemVar = (zzem) obj;
        if (this.size != zzemVar.size) {
            return false;
        }
        boolean[] zArr = zzemVar.zzrw;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zzrw[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzaf(i2);
        return Boolean.valueOf(this.zzrw[i2]);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzj = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            iZzj = (iZzj * 31) + zzga.zzj(this.zzrw[i2]);
        }
        return iZzj;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zzcj();
        zzaf(i2);
        boolean[] zArr = this.zzrw;
        boolean z2 = zArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, i3 - i2);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzcj();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Boolean.valueOf(this.zzrw[i2]))) {
                boolean[] zArr = this.zzrw;
                System.arraycopy(zArr, i2 + 1, zArr, i2, this.size - i2);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zzcj();
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.zzrw;
        System.arraycopy(zArr, i3, zArr, i2, this.size - i3);
        this.size -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzcj();
        zzaf(i2);
        boolean[] zArr = this.zzrw;
        boolean z2 = zArr[i2];
        zArr[i2] = zBooleanValue;
        return Boolean.valueOf(z2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zza(int i2, boolean z2) {
        int i3;
        zzcj();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzag(i2));
        }
        boolean[] zArr = this.zzrw;
        if (i3 < zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[Exif$$ExternalSyntheticOutline0.m(i3, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            System.arraycopy(this.zzrw, i2, zArr2, i2 + 1, this.size - i2);
            this.zzrw = zArr2;
        }
        this.zzrw[i2] = z2;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    public final void zzaf(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new IndexOutOfBoundsException(zzag(i2));
        }
    }

    public final String zzag(int i2) {
        return zzaz$$ExternalSyntheticOutline0.m("Index:", 35, i2, this.size, ", Size:");
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final /* synthetic */ zzge zzah(int i2) {
        if (i2 >= this.size) {
            return new zzem(Arrays.copyOf(this.zzrw, i2), this.size);
        }
        throw new IllegalArgumentException();
    }
}
