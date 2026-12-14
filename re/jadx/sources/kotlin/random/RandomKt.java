package kotlin.random;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RandomKt {
    public static final Random Random(int i2) {
        return new XorWowRandom(i2, i2 >> 31);
    }

    public static final Random Random(long j2) {
        return new XorWowRandom((int) j2, (int) (j2 >> 32));
    }

    public static final String boundsErrorMessage(Object from, Object until) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static final void checkRangeBounds(double d2, double d3) {
        if (d3 <= d2) {
            throw new IllegalArgumentException(boundsErrorMessage(Double.valueOf(d2), Double.valueOf(d3)).toString());
        }
    }

    public static final void checkRangeBounds(int i2, int i3) {
        if (i3 <= i2) {
            throw new IllegalArgumentException(boundsErrorMessage(Integer.valueOf(i2), Integer.valueOf(i3)).toString());
        }
    }

    public static final void checkRangeBounds(long j2, long j3) {
        if (j3 <= j2) {
            throw new IllegalArgumentException(boundsErrorMessage(Long.valueOf(j2), Long.valueOf(j3)).toString());
        }
    }

    public static final int fastLog2(int i2) {
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static final int nextInt(Random random, IntRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        boolean zIsEmpty = range.isEmpty();
        int i2 = range.first;
        if (zIsEmpty) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        int i3 = range.last;
        if (i3 < Integer.MAX_VALUE) {
            return random.nextInt(i2, i3 + 1);
        }
        return i2 > Integer.MIN_VALUE ? random.nextInt(i2 - 1, i3) + 1 : random.nextInt();
    }

    public static final long nextLong(Random random, LongRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        boolean zIsEmpty = range.isEmpty();
        long j2 = range.first;
        if (zIsEmpty) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        long j3 = range.last;
        if (j3 < Long.MAX_VALUE) {
            return random.nextLong(j2, j3 + 1);
        }
        return j2 > Long.MIN_VALUE ? random.nextLong(j2 - 1, j3) + 1 : random.nextLong();
    }

    public static final int takeUpperBits(int i2, int i3) {
        return (i2 >>> (32 - i3)) & ((-i3) >> 31);
    }
}
