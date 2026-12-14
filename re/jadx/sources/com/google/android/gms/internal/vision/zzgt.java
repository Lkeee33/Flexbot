package com.google.android.gms.internal.vision;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgt extends zzef<Long> implements zzhr, RandomAccess {
    private static final zzgt zzyq;
    public int size;
    public long[] zzyr;

    static {
        zzgt zzgtVar = new zzgt();
        zzyq = zzgtVar;
        zzgtVar.zzrl = false;
    }

    public zzgt() {
        this(new long[10], 0);
    }

    public zzgt(long[] jArr, int i2) {
        this.zzyr = jArr;
        this.size = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        zzk(i2, ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        zzcj();
        zzga.checkNotNull(collection);
        if (!(collection instanceof zzgt)) {
            return super.addAll(collection);
        }
        zzgt zzgtVar = (zzgt) collection;
        int i2 = zzgtVar.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        long[] jArr = this.zzyr;
        if (i4 > jArr.length) {
            this.zzyr = Arrays.copyOf(jArr, i4);
        }
        System.arraycopy(zzgtVar.zzyr, 0, this.zzyr, this.size, zzgtVar.size);
        this.size = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgt)) {
            return super.equals(obj);
        }
        zzgt zzgtVar = (zzgt) obj;
        if (this.size != zzgtVar.size) {
            return false;
        }
        long[] jArr = zzgtVar.zzyr;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zzyr[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        zzaf$4(i2);
        return Long.valueOf(this.zzyr[i2]);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzo = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            iZzo = (iZzo * 31) + zzga.zzo(this.zzyr[i2]);
        }
        return iZzo;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zzcj();
        zzaf$4(i2);
        long[] jArr = this.zzyr;
        long j2 = jArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, i3 - i2);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzcj();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Long.valueOf(this.zzyr[i2]))) {
                long[] jArr = this.zzyr;
                System.arraycopy(jArr, i2 + 1, jArr, i2, this.size - i2);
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
        long[] jArr = this.zzyr;
        System.arraycopy(jArr, i3, jArr, i2, this.size - i3);
        this.size -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zzcj();
        zzaf$4(i2);
        long[] jArr = this.zzyr;
        long j2 = jArr[i2];
        jArr[i2] = jLongValue;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zzaf$4(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new IndexOutOfBoundsException(zzag$4(i2));
        }
    }

    public final String zzag$4(int i2) {
        return zzaz$$ExternalSyntheticOutline0.m("Index:", 35, i2, this.size, ", Size:");
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final /* synthetic */ zzge zzah(int i2) {
        if (i2 >= this.size) {
            return new zzgt(Arrays.copyOf(this.zzyr, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    public final void zzk(int i2, long j2) {
        int i3;
        zzcj();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzag$4(i2));
        }
        long[] jArr = this.zzyr;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[Exif$$ExternalSyntheticOutline0.m(i3, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.zzyr, i2, jArr2, i2 + 1, this.size - i2);
            this.zzyr = jArr2;
        }
        this.zzyr[i2] = j2;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    public final void zzp(long j2) {
        zzk(this.size, j2);
    }
}
