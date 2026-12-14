package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.BitsStreamGenerator;
import org.apache.commons.math3.random.RandomGenerator;

/* JADX INFO: loaded from: classes20.dex */
public final class UniformIntegerDistribution extends AbstractIntegerDistribution {
    private static final long serialVersionUID = 20120109;
    public final int lower;
    public final int upper;

    public UniformIntegerDistribution(RandomGenerator randomGenerator, int i2, int i3) throws NumberIsTooLargeException {
        super(randomGenerator);
        if (i2 > i3) {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        this.lower = i2;
        this.upper = i3;
    }

    public final int sample() {
        int next;
        int i2;
        int next2;
        int i3 = this.upper;
        int i4 = this.lower;
        int i5 = i3 - i4;
        int i6 = i5 + 1;
        RandomGenerator randomGenerator = this.random;
        if (i6 > 0) {
            BitsStreamGenerator bitsStreamGenerator = (BitsStreamGenerator) randomGenerator;
            if (i6 <= 0) {
                bitsStreamGenerator.getClass();
                throw new NotStrictlyPositiveException(Integer.valueOf(i6));
            }
            if (((-i6) & i6) == i6) {
                next2 = (int) ((((long) i6) * ((long) bitsStreamGenerator.next(31))) >> 31);
            } else {
                do {
                    next = bitsStreamGenerator.next(31);
                    i2 = next % i6;
                } while ((next - i2) + i5 < 0);
                next2 = i2;
            }
            return i4 + next2;
        }
        while (true) {
            int next3 = ((BitsStreamGenerator) randomGenerator).next(32);
            if (next3 >= i4 && next3 <= i3) {
                return next3;
            }
        }
    }
}
