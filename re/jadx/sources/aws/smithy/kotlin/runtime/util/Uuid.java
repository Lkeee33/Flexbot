package aws.smithy.kotlin.runtime.util;

import androidx.collection.SieveCacheKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: Uuid.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Uuid {
    public static final Companion Companion = new Companion(0);
    private static final char[] nibbleChars;
    private static final Random.Companion random;
    private static final long type2Mask;
    private static final long type2Set;
    private static final long v4Mask;
    private static final long v4Set;
    public final long high;
    public final long low;
    public final String stringRep;

    /* JADX INFO: compiled from: Uuid.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Laws/smithy/kotlin/runtime/util/Uuid$Companion;", "", "<init>", "()V", "", "nibbleChars", "[C", "Lkotlin/random/Random$Default;", "random", "Lkotlin/random/Random$Default;", "", "v4Mask", "J", "v4Set", "type2Mask", "type2Set", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final String access$toString(Companion companion, long j2, long j3) {
            char[] cArr = new char[36];
            companion.getClass();
            writeDigits(j2, 0, cArr, 0, 4);
            cArr[8] = '-';
            writeDigits(j2, 4, cArr, 9, 2);
            cArr[13] = '-';
            writeDigits(j2, 6, cArr, 14, 2);
            cArr[18] = '-';
            writeDigits(j3, 0, cArr, 19, 2);
            cArr[23] = '-';
            writeDigits(j3, 2, cArr, 24, 6);
            return StringsKt__StringsJVMKt.concatToString(cArr);
        }

        public static void writeDigits(long j2, int i2, char[] cArr, int i3, int i4) {
            int i5 = 64 - (i2 * 8);
            int i6 = i4 * 2;
            int i7 = 0;
            while (i7 < i6) {
                i5 -= 4;
                cArr[i3] = Uuid.nibbleChars[(int) ((j2 >> i5) & 15)];
                i7++;
                i3++;
            }
        }
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        nibbleChars = charArray;
        random = Random.INSTANCE;
        v4Mask = ((long) 61440) & 4294967295L;
        v4Set = ((long) 16384) & 4294967295L;
        type2Mask = SieveCacheKt.NodeMetaMask;
        type2Set = Long.MIN_VALUE;
    }

    public Uuid(long j2, long j3) {
        this.high = j2;
        this.low = j3;
        this.stringRep = Companion.access$toString(Companion, j2, j3);
    }

    public static Uuid copy$default(Uuid uuid, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = uuid.high;
        }
        if ((i2 & 2) != 0) {
            j3 = uuid.low;
        }
        uuid.getClass();
        return new Uuid(j2, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.high == uuid.high && this.low == uuid.low;
    }

    public final int hashCode() {
        return Long.hashCode(this.low) + (Long.hashCode(this.high) * 31);
    }

    public final String toString() {
        return this.stringRep;
    }
}
