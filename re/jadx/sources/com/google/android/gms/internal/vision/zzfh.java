package com.google.android.gms.internal.vision;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfh extends zzef<Double> implements zzhr, RandomAccess {
    private static final zzfh zztc;
    public int size;
    public double[] zztd;

    static {
        zzfh zzfhVar = new zzfh();
        zztc = zzfhVar;
        zzfhVar.zzrl = false;
    }

    public zzfh() {
        this(new double[10], 0);
    }

    public zzfh(double[] dArr, int i2) {
        this.zztd = dArr;
        this.size = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        zzc(i2, ((Double) obj).doubleValue());
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        zzcj();
        zzga.checkNotNull(collection);
        if (!(collection instanceof zzfh)) {
            return super.addAll(collection);
        }
        zzfh zzfhVar = (zzfh) collection;
        int i2 = zzfhVar.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        double[] dArr = this.zztd;
        if (i4 > dArr.length) {
            this.zztd = Arrays.copyOf(dArr, i4);
        }
        System.arraycopy(zzfhVar.zztd, 0, this.zztd, this.size, zzfhVar.size);
        this.size = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfh)) {
            return super.equals(obj);
        }
        zzfh zzfhVar = (zzfh) obj;
        if (this.size != zzfhVar.size) {
            return false;
        }
        double[] dArr = zzfhVar.zztd;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (Double.doubleToLongBits(this.zztd[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzaf$1(i2);
        return Double.valueOf(this.zztd[i2]);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzo = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            iZzo = (iZzo * 31) + zzga.zzo(Double.doubleToLongBits(this.zztd[i2]));
        }
        return iZzo;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zzcj();
        zzaf$1(i2);
        double[] dArr = this.zztd;
        double d2 = dArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, i3 - i2);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzcj();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Double.valueOf(this.zztd[i2]))) {
                double[] dArr = this.zztd;
                System.arraycopy(dArr, i2 + 1, dArr, i2, this.size - i2);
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
        double[] dArr = this.zztd;
        System.arraycopy(dArr, i3, dArr, i2, this.size - i3);
        this.size -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        zzcj();
        zzaf$1(i2);
        double[] dArr = this.zztd;
        double d2 = dArr[i2];
        dArr[i2] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zzaf$1(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new IndexOutOfBoundsException(zzag$1(i2));
        }
    }

    public final String zzag$1(int i2) {
        return zzaz$$ExternalSyntheticOutline0.m("Index:", 35, i2, this.size, ", Size:");
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final /* synthetic */ zzge zzah(int i2) {
        if (i2 >= this.size) {
            return new zzfh(Arrays.copyOf(this.zztd, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    public final void zzc(double d2) {
        zzc(this.size, d2);
    }

    public final void zzc(int i2, double d2) {
        int i3;
        zzcj();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzag$1(i2));
        }
        double[] dArr = this.zztd;
        if (i3 < dArr.length) {
            System.arraycopy(dArr, i2, dArr, i2 + 1, i3 - i2);
        } else {
            double[] dArr2 = new double[Exif$$ExternalSyntheticOutline0.m(i3, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            System.arraycopy(this.zztd, i2, dArr2, i2 + 1, this.size - i2);
            this.zztd = dArr2;
        }
        this.zztd[i2] = d2;
        this.size++;
        ((AbstractList) this).modCount++;
    }
}
