package org.apache.commons.math3.random;

import org.apache.commons.math3.util.FastMath;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractWell extends BitsStreamGenerator {
    private static final long serialVersionUID = -817701723016583596L;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f9041v = new int[624];
    public int index = 0;
    public final int[] iRm1 = new int[624];
    public final int[] iRm2 = new int[624];
    public final int[] i1 = new int[624];
    public final int[] i2 = new int[624];
    public final int[] i3 = new int[624];

    public AbstractWell() {
        for (int i2 = 0; i2 < 624; i2++) {
            this.iRm1[i2] = (i2 + 623) % 624;
            this.iRm2[i2] = (i2 + 622) % 624;
            this.i1[i2] = (i2 + 70) % 624;
            this.i2[i2] = (i2 + 179) % 624;
            this.i3[i2] = (i2 + 449) % 624;
        }
        setSeed(null);
    }

    public final void setSeed(int[] iArr) {
        if (iArr == null) {
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) System.identityHashCode(this));
            setSeed(new int[]{(int) (jCurrentTimeMillis >>> 32), (int) (4294967295L & jCurrentTimeMillis)});
            return;
        }
        int length = iArr.length;
        int[] iArr2 = this.f9041v;
        System.arraycopy(iArr, 0, iArr2, 0, FastMath.min(length, iArr2.length));
        if (iArr.length < iArr2.length) {
            for (int length2 = iArr.length; length2 < iArr2.length; length2++) {
                long j2 = iArr2[length2 - iArr.length];
                iArr2[length2] = (int) ((((j2 ^ (j2 >> 30)) * 1812433253) + ((long) length2)) & 4294967295L);
            }
        }
        this.index = 0;
    }
}
