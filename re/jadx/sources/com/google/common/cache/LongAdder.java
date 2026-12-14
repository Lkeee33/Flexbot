package com.google.common.cache;

import java.io.Serializable;

/* JADX INFO: loaded from: classes12.dex */
public final class LongAdder extends Striped64 implements Serializable, LongAddable {
    private static final long serialVersionUID = 7249069246863182397L;

    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    @Override // com.google.common.cache.LongAddable
    public final void add(long j2) {
        boolean zCas;
        int iNextInt;
        Striped64.Cell[] cellArr;
        boolean z2;
        int length;
        boolean z3;
        int length2;
        int length3;
        Striped64.Cell cell;
        Striped64.Cell[] cellArr2 = this.cells;
        if (cellArr2 == null) {
            long j3 = this.base;
            if (casBase(j3, j3 + j2)) {
                return;
            }
        }
        ThreadLocal<int[]> threadLocal = Striped64.threadHashCode;
        int[] iArr = threadLocal.get();
        if (iArr == null || cellArr2 == null || (length3 = cellArr2.length) < 1 || (cell = cellArr2[(length3 - 1) & iArr[0]]) == null) {
            zCas = true;
        } else {
            long j4 = cell.value;
            zCas = cell.cas(j4, j4 + j2);
            if (zCas) {
                return;
            }
        }
        if (iArr == null) {
            iArr = new int[1];
            threadLocal.set(iArr);
            iNextInt = Striped64.rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
        }
        while (true) {
            boolean z4 = false;
            while (true) {
                cellArr = this.cells;
                if (cellArr != null && (length = cellArr.length) > 0) {
                    Striped64.Cell cell2 = cellArr[(length - 1) & iNextInt];
                    if (cell2 != null) {
                        if (zCas) {
                            long j5 = cell2.value;
                            if (cell2.cas(j5, j5 + j2)) {
                                return;
                            }
                            if (length < Striped64.NCPU && this.cells == cellArr) {
                                if (z4) {
                                    if (this.busy == 0 && casBusy()) {
                                        break;
                                    }
                                } else {
                                    z4 = true;
                                }
                            }
                        } else {
                            zCas = true;
                        }
                        int i2 = iNextInt ^ (iNextInt << 13);
                        int i3 = i2 ^ (i2 >>> 17);
                        iNextInt = i3 ^ (i3 << 5);
                        iArr[0] = iNextInt;
                    } else if (this.busy == 0) {
                        Striped64.Cell cell3 = new Striped64.Cell(j2);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                Striped64.Cell[] cellArr3 = this.cells;
                                if (cellArr3 == null || (length2 = cellArr3.length) <= 0) {
                                    z3 = false;
                                } else {
                                    int i4 = (length2 - 1) & iNextInt;
                                    if (cellArr3[i4] == null) {
                                        cellArr3[i4] = cell3;
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                                this.busy = 0;
                                if (z3) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.busy = 0;
                                throw th;
                            }
                        }
                    }
                    z4 = false;
                    int i5 = iNextInt ^ (iNextInt << 13);
                    int i6 = i5 ^ (i5 >>> 17);
                    iNextInt = i6 ^ (i6 << 5);
                    iArr[0] = iNextInt;
                } else if (this.busy == 0 && this.cells == cellArr && casBusy()) {
                    try {
                        if (this.cells == cellArr) {
                            Striped64.Cell[] cellArr4 = new Striped64.Cell[2];
                            cellArr4[iNextInt & 1] = new Striped64.Cell(j2);
                            this.cells = cellArr4;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.busy = 0;
                        if (z2) {
                            return;
                        }
                    } catch (Throwable th2) {
                        this.busy = 0;
                        throw th2;
                    }
                } else {
                    long j6 = this.base;
                    if (casBase(j6, j6 + j2)) {
                        return;
                    }
                }
            }
            try {
                if (this.cells == cellArr) {
                    Striped64.Cell[] cellArr5 = new Striped64.Cell[length << 1];
                    for (int i7 = 0; i7 < length; i7++) {
                        cellArr5[i7] = cellArr[i7];
                    }
                    this.cells = cellArr5;
                }
                this.busy = 0;
            } catch (Throwable th3) {
                this.busy = 0;
                throw th3;
            }
        }
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return sum();
    }

    @Override // com.google.common.cache.LongAddable
    public final void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return sum();
    }

    public final long sum() {
        long j2 = this.base;
        Striped64.Cell[] cellArr = this.cells;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j2 += cell.value;
                }
            }
        }
        return j2;
    }

    public final String toString() {
        return Long.toString(sum());
    }
}
