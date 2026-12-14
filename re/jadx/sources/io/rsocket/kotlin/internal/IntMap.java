package io.rsocket.kotlin.internal;

import androidx.exifinterface.media.ExifInterface;
import io.rsocket.kotlin.internal.handler.FrameHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntMap.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001R$\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/rsocket/kotlin/internal/IntMap;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "values", "[Ljava/lang/Object;", "getValues$annotations", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class IntMap<V> {
    public int capacity;
    public int[] keys;
    public final float loadFactor;
    public int mask;
    public int maxSize;
    public int size;
    public V[] values;

    public IntMap() {
        this(0);
    }

    public IntMap(int i2) {
        this.loadFactor = 0.5f;
        int iSafeFindNextPositivePowerOfTwo = IntMapKt.safeFindNextPositivePowerOfTwo(8);
        this.capacity = iSafeFindNextPositivePowerOfTwo;
        int i3 = iSafeFindNextPositivePowerOfTwo - 1;
        this.mask = i3;
        this.maxSize = Math.min(i3, (int) (iSafeFindNextPositivePowerOfTwo * 0.5f));
        int i4 = this.capacity;
        this.keys = new int[i4];
        this.values = (V[]) new Object[i4];
    }

    private static /* synthetic */ void getValues$annotations() {
    }

    public final int indexOf(int i2) {
        int i3 = this.mask & i2;
        int i4 = i3;
        while (this.values[i4] != null) {
            if (this.keys[i4] == i2) {
                return i4;
            }
            i4 = (i4 + 1) & this.mask;
            if (i4 == i3) {
                return -1;
            }
        }
        return -1;
    }

    public final V remove(int i2) {
        int iIndexOf = indexOf(i2);
        if (iIndexOf == -1) {
            return null;
        }
        V[] vArr = this.values;
        V v2 = vArr[iIndexOf];
        this.size--;
        this.keys[iIndexOf] = 0;
        vArr[iIndexOf] = null;
        int i3 = (iIndexOf + 1) & this.mask;
        V v3 = vArr[i3];
        while (v3 != null) {
            int[] iArr = this.keys;
            int i4 = iArr[i3];
            int i5 = this.mask;
            int i6 = i4 & i5;
            if ((i3 < i6 && (i6 <= iIndexOf || iIndexOf <= i3)) || (i6 <= iIndexOf && iIndexOf <= i3)) {
                iArr[iIndexOf] = i4;
                V[] vArr2 = this.values;
                vArr2[iIndexOf] = v3;
                iArr[i3] = 0;
                vArr2[i3] = null;
                iIndexOf = i3;
            }
            i3 = (i3 + 1) & i5;
            v3 = this.values[i3];
        }
        return v2;
    }

    public final void set(int i2, FrameHandler value) {
        V[] vArr;
        Intrinsics.checkNotNullParameter(value, "value");
        int i3 = this.mask & i2;
        int i4 = i3;
        do {
            V[] vArr2 = this.values;
            if (vArr2[i4] == null) {
                int[] iArr = this.keys;
                iArr[i4] = i2;
                vArr2[i4] = value;
                int i5 = this.size + 1;
                this.size = i5;
                if (i5 <= this.maxSize) {
                    return;
                }
                int i6 = this.capacity;
                if (i6 == Integer.MAX_VALUE) {
                    throw new IllegalStateException(("Max capacity reached at size=" + this.size).toString());
                }
                int i7 = i6 << 1;
                this.capacity = i7;
                int i8 = i7 - 1;
                this.mask = i8;
                this.maxSize = Math.min(i8, (int) (i7 * this.loadFactor));
                int i9 = this.capacity;
                this.keys = new int[i9];
                this.values = (V[]) new Object[i9];
                for (int i10 = 0; i10 < i6; i10++) {
                    Object obj = vArr2[i10];
                    if (obj != null) {
                        int i11 = iArr[i10];
                        int i12 = this.mask & i11;
                        while (true) {
                            vArr = this.values;
                            if (vArr[i12] == null) {
                                break;
                            } else {
                                i12 = (i12 + 1) & this.mask;
                            }
                        }
                        this.keys[i12] = i11;
                        vArr[i12] = obj;
                    }
                }
                return;
            }
            if (this.keys[i4] == i2) {
                vArr2[i4] = value;
                return;
            }
            i4 = (i4 + 1) & this.mask;
        } while (i4 != i3);
        throw new IllegalStateException("Unable to insert");
    }
}
