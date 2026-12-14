package kotlin.time;

import androidx.media3.common.C;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Instant implements Comparable<Instant>, Serializable {
    public final long epochSeconds;
    public final int nanosecondsOfSecond;
    public static final Companion Companion = new Companion(0);
    private static final Instant MIN = new Instant(-31557014167219200L, 0);
    private static final Instant MAX = new Instant(31556889864403199L, 999999999);

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/Instant$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static Instant fromEpochMilliseconds(long j2) {
            long j3 = j2 / 1000;
            if ((j2 ^ 1000) < 0 && j3 * 1000 != j2) {
                j3--;
            }
            long j4 = j2 % 1000;
            int i2 = (int) ((j4 + (1000 & (((j4 ^ 1000) & ((-j4) | j4)) >> 63))) * ((long) 1000000));
            if (j3 < -31557014167219200L) {
                return Instant.MIN;
            }
            return j3 > 31556889864403199L ? Instant.MAX : fromEpochSeconds(j3, i2);
        }

        public static Instant fromEpochSeconds(long j2, long j3) {
            long j4 = j3 / C.NANOS_PER_SECOND;
            if ((j3 ^ C.NANOS_PER_SECOND) < 0 && j4 * C.NANOS_PER_SECOND != j3) {
                j4--;
            }
            long j5 = j2 + j4;
            if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                if (j2 > 0) {
                    Instant.Companion.getClass();
                    return Instant.MAX;
                }
                Instant.Companion.getClass();
                return Instant.MIN;
            }
            if (j5 < -31557014167219200L) {
                return Instant.MIN;
            }
            if (j5 > 31556889864403199L) {
                return Instant.MAX;
            }
            long j6 = j3 % C.NANOS_PER_SECOND;
            return new Instant(j5, (int) (j6 + ((((j6 ^ C.NANOS_PER_SECOND) & ((-j6) | j6)) >> 63) & C.NANOS_PER_SECOND)));
        }

        public static /* synthetic */ Instant fromEpochSeconds$default(Companion companion, long j2, long j3, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j3 = 0;
            }
            companion.getClass();
            return fromEpochSeconds(j2, j3);
        }
    }

    public Instant(long j2, int i2) {
        this.epochSeconds = j2;
        this.nanosecondsOfSecond = i2;
        if (-31557014167219200L > j2 || j2 >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompare = Intrinsics.compare(this.epochSeconds, other.epochSeconds);
        return iCompare != 0 ? iCompare : Intrinsics.compare(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.epochSeconds == instant.epochSeconds && this.nanosecondsOfSecond == instant.nanosecondsOfSecond;
    }

    public final int hashCode() {
        return (this.nanosecondsOfSecond * 51) + Long.hashCode(this.epochSeconds);
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m22849plusLRDsOJo(long j2) {
        long jM22791getInWholeSecondsimpl = Duration.m22791getInWholeSecondsimpl(j2);
        int iM22793getNanosecondsComponentimpl = Duration.m22793getNanosecondsComponentimpl(j2);
        if (jM22791getInWholeSecondsimpl == 0 && iM22793getNanosecondsComponentimpl == 0) {
            return this;
        }
        long j3 = this.epochSeconds;
        long j4 = j3 + jM22791getInWholeSecondsimpl;
        if ((j3 ^ j4) < 0 && (jM22791getInWholeSecondsimpl ^ j3) >= 0) {
            return Duration.m22804isPositiveimpl(j2) ? MAX : MIN;
        }
        int i2 = this.nanosecondsOfSecond + iM22793getNanosecondsComponentimpl;
        Companion.getClass();
        return Companion.fromEpochSeconds(j4, i2);
    }

    public final long toEpochMilliseconds() {
        long j2 = this.epochSeconds;
        int i2 = this.nanosecondsOfSecond;
        long j3 = 1000;
        if (j2 >= 0) {
            if (j2 != 1) {
                if (j2 != 0) {
                    long j4 = j2 * 1000;
                    if (j4 / 1000 != j2) {
                        return Long.MAX_VALUE;
                    }
                    j3 = j4;
                } else {
                    j3 = 0;
                }
            }
            long j5 = i2 / 1000000;
            long j6 = j3 + j5;
            if ((j3 ^ j6) >= 0 || (j5 ^ j3) < 0) {
                return j6;
            }
            return Long.MAX_VALUE;
        }
        long j7 = j2 + 1;
        if (j7 != 1) {
            if (j7 != 0) {
                long j8 = j7 * 1000;
                if (j8 / 1000 != j7) {
                    return Long.MIN_VALUE;
                }
                j3 = j8;
            } else {
                j3 = 0;
            }
        }
        long j9 = (i2 / 1000000) - 1000;
        long j10 = j3 + j9;
        if ((j3 ^ j10) >= 0 || (j9 ^ j3) < 0) {
            return j10;
        }
        return Long.MIN_VALUE;
    }

    public final String toString() {
        return InstantKt.formatIso(this);
    }
}
