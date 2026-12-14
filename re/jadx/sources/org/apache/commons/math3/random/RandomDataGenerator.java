package org.apache.commons.math3.random;

import java.io.Serializable;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;

/* JADX INFO: loaded from: classes20.dex */
public class RandomDataGenerator implements Serializable {
    private static final long serialVersionUID = -626730818244969716L;

    private static long nextLong(RandomGenerator randomGenerator, long j2) throws IllegalArgumentException {
        long j3;
        long j4;
        if (j2 <= 0) {
            throw new NotStrictlyPositiveException(Long.valueOf(j2));
        }
        byte[] bArr = new byte[8];
        do {
            BitsStreamGenerator bitsStreamGenerator = (BitsStreamGenerator) randomGenerator;
            bitsStreamGenerator.getClass();
            int i2 = 0;
            while (i2 < 5) {
                int next = bitsStreamGenerator.next(32);
                bArr[i2] = (byte) (next & 255);
                bArr[i2 + 1] = (byte) ((next >> 8) & 255);
                bArr[i2 + 2] = (byte) ((next >> 16) & 255);
                bArr[i2 + 3] = (byte) ((next >> 24) & 255);
                i2 += 4;
            }
            int next2 = bitsStreamGenerator.next(32);
            while (i2 < 8) {
                bArr[i2] = (byte) (next2 & 255);
                next2 >>= 8;
                i2++;
            }
            long j5 = 0;
            for (int i3 = 0; i3 < 8; i3++) {
                j5 = (j5 << 8) | (((long) bArr[i3]) & 255);
            }
            j3 = Long.MAX_VALUE & j5;
            j4 = j3 % j2;
        } while ((j2 - 1) + (j3 - j4) < 0);
        return j4;
    }
}
