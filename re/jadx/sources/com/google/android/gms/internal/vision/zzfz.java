package com.google.android.gms.internal.vision;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfz extends zzef<Integer> implements zzhr, RandomAccess {
    private static final zzfz zzxl;
    public int size;
    public int[] zzxm;

    static {
        zzfz zzfzVar = new zzfz();
        zzxl = zzfzVar;
        zzfzVar.zzrl = false;
    }

    public zzfz() {
        this(new int[10], 0);
    }

    public zzfz(int[] iArr, int i2) {
        this.zzxm = iArr;
        this.size = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        zzq(i2, ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        zzcj();
        zzga.checkNotNull(collection);
        if (!(collection instanceof zzfz)) {
            return super.addAll(collection);
        }
        zzfz zzfzVar = (zzfz) collection;
        int i2 = zzfzVar.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        int[] iArr = this.zzxm;
        if (i4 > iArr.length) {
            this.zzxm = Arrays.copyOf(iArr, i4);
        }
        System.arraycopy(zzfzVar.zzxm, 0, this.zzxm, this.size, zzfzVar.size);
        this.size = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfz)) {
            return super.equals(obj);
        }
        zzfz zzfzVar = (zzfz) obj;
        if (this.size != zzfzVar.size) {
            return false;
        }
        int[] iArr = zzfzVar.zzxm;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zzxm[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        zzaf$3(i2);
        return Integer.valueOf(this.zzxm[i2]);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + this.zzxm[i3];
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zzcj();
        zzaf$3(i2);
        int[] iArr = this.zzxm;
        int i3 = iArr[i2];
        int i4 = this.size;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, i4 - i2);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzcj();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Integer.valueOf(this.zzxm[i2]))) {
                int[] iArr = this.zzxm;
                System.arraycopy(iArr, i2 + 1, iArr, i2, this.size - i2);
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
        int[] iArr = this.zzxm;
        System.arraycopy(iArr, i3, iArr, i2, this.size - i3);
        this.size -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        zzcj();
        zzaf$3(i2);
        int[] iArr = this.zzxm;
        int i3 = iArr[i2];
        iArr[i2] = iIntValue;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zzaf$3(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new IndexOutOfBoundsException(zzag$3(i2));
        }
    }

    public final String zzag$3(int i2) {
        return zzaz$$ExternalSyntheticOutline0.m("Index:", 35, i2, this.size, ", Size:");
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final /* synthetic */ zzge zzah(int i2) {
        if (i2 >= this.size) {
            return new zzfz(Arrays.copyOf(this.zzxm, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    public final void zzbg(int i2) {
        zzq(this.size, i2);
    }

    public final void zzq(int i2, int i3) {
        int i4;
        zzcj();
        if (i2 < 0 || i2 > (i4 = this.size)) {
            throw new IndexOutOfBoundsException(zzag$3(i2));
        }
        int[] iArr = this.zzxm;
        if (i4 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i4 - i2);
        } else {
            int[] iArr2 = new int[Exif$$ExternalSyntheticOutline0.m(i4, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.zzxm, i2, iArr2, i2 + 1, this.size - i2);
            this.zzxm = iArr2;
        }
        this.zzxm[i2] = i3;
        this.size++;
        ((AbstractList) this).modCount++;
    }
}
