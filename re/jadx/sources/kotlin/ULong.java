package kotlin;

import androidx.collection.MutableFloatFloatMap$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;
import kotlin.ranges.ULongRange;
import kotlin.ranges.URangesKt___URangesKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ULong.kt */
/* JADX INFO: loaded from: classes20.dex */
@JvmInline
public final class ULong implements Comparable<ULong> {
    public static final Companion Companion = new Companion(0);
    public static final long MAX_VALUE = -1;
    public static final long MIN_VALUE = 0;
    public static final int SIZE_BITS = 64;
    public static final int SIZE_BYTES = 8;
    public final long data;

    /* JADX INFO: compiled from: ULong.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\b\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/ULong$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/ULong;", "J", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ ULong(long j2) {
        this.data = j2;
    }

    /* JADX INFO: renamed from: and-VKZWuLQ, reason: not valid java name */
    private static final long m21690andVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 & j3);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m21691boximpl(long j2) {
        return new ULong(j2);
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m21692compareTo7apg3OU(long j2, byte b2) {
        return Long.compareUnsigned(j2, m21696constructorimpl(((long) b2) & 255));
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static int m21693compareToVKZWuLQ(long j2, long j3) {
        return UnsignedKt.ulongCompare(j2, j3);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m21694compareToWZ4Q5Ns(long j2, int i2) {
        return Long.compareUnsigned(j2, m21696constructorimpl(((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m21695compareToxj2QHRw(long j2, short s2) {
        return Long.compareUnsigned(j2, m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m21696constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: dec-s-VKNKU, reason: not valid java name */
    private static final long m21697decsVKNKU(long j2) {
        return m21696constructorimpl(j2 - 1);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final long m21698div7apg3OU(long j2, byte b2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) b2) & 255));
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m21699divVKZWuLQ(long j2, long j3) {
        return UnsignedKt.m21834ulongDivideeb3DHEI(j2, j3);
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final long m21700divWZ4Q5Ns(long j2, int i2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final long m21701divxj2QHRw(long j2, short s2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21702equalsimpl(long j2, Object obj) {
        return (obj instanceof ULong) && j2 == ((ULong) obj).data;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21703equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final long m21704floorDiv7apg3OU(long j2, byte b2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) b2) & 255));
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m21705floorDivVKZWuLQ(long j2, long j3) {
        return Long.divideUnsigned(j2, j3);
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final long m21706floorDivWZ4Q5Ns(long j2, int i2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final long m21707floorDivxj2QHRw(long j2, short s2) {
        return Long.divideUnsigned(j2, m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21708hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: inc-s-VKNKU, reason: not valid java name */
    private static final long m21709incsVKNKU(long j2) {
        return m21696constructorimpl(j2 + 1);
    }

    /* JADX INFO: renamed from: inv-s-VKNKU, reason: not valid java name */
    private static final long m21710invsVKNKU(long j2) {
        return m21696constructorimpl(~j2);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final long m21711minus7apg3OU(long j2, byte b2) {
        return m21696constructorimpl(j2 - m21696constructorimpl(((long) b2) & 255));
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m21712minusVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 - j3);
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final long m21713minusWZ4Q5Ns(long j2, int i2) {
        return m21696constructorimpl(j2 - m21696constructorimpl(((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final long m21714minusxj2QHRw(long j2, short s2) {
        return m21696constructorimpl(j2 - m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m21715mod7apg3OU(long j2, byte b2) {
        return UByte.m21554constructorimpl((byte) Long.remainderUnsigned(j2, m21696constructorimpl(((long) b2) & 255)));
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m21716modVKZWuLQ(long j2, long j3) {
        return Long.remainderUnsigned(j2, j3);
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m21717modWZ4Q5Ns(long j2, int i2) {
        return UInt.m21624constructorimpl((int) Long.remainderUnsigned(j2, m21696constructorimpl(((long) i2) & 4294967295L)));
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m21718modxj2QHRw(long j2, short s2) {
        return UShort.m21768constructorimpl((short) Long.remainderUnsigned(j2, m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    /* JADX INFO: renamed from: or-VKZWuLQ, reason: not valid java name */
    private static final long m21719orVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 | j3);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final long m21720plus7apg3OU(long j2, byte b2) {
        return m21696constructorimpl(m21696constructorimpl(((long) b2) & 255) + j2);
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m21721plusVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 + j3);
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final long m21722plusWZ4Q5Ns(long j2, int i2) {
        return m21696constructorimpl(m21696constructorimpl(((long) i2) & 4294967295L) + j2);
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final long m21723plusxj2QHRw(long j2, short s2) {
        return m21696constructorimpl(m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) + j2);
    }

    /* JADX INFO: renamed from: rangeTo-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m21724rangeToVKZWuLQ(long j2, long j3) {
        return new ULongRange(j2, j3);
    }

    /* JADX INFO: renamed from: rangeUntil-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m21725rangeUntilVKZWuLQ(long j2, long j3) {
        return URangesKt___URangesKt.m22705untileb3DHEI(j2, j3);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final long m21726rem7apg3OU(long j2, byte b2) {
        return Long.remainderUnsigned(j2, m21696constructorimpl(((long) b2) & 255));
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m21727remVKZWuLQ(long j2, long j3) {
        return UnsignedKt.m21835ulongRemaindereb3DHEI(j2, j3);
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final long m21728remWZ4Q5Ns(long j2, int i2) {
        return Long.remainderUnsigned(j2, m21696constructorimpl(((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final long m21729remxj2QHRw(long j2, short s2) {
        return Long.remainderUnsigned(j2, m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* JADX INFO: renamed from: shl-s-VKNKU, reason: not valid java name */
    private static final long m21730shlsVKNKU(long j2, int i2) {
        return m21696constructorimpl(j2 << i2);
    }

    /* JADX INFO: renamed from: shr-s-VKNKU, reason: not valid java name */
    private static final long m21731shrsVKNKU(long j2, int i2) {
        return m21696constructorimpl(j2 >>> i2);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final long m21732times7apg3OU(long j2, byte b2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) b2) & 255, j2);
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m21733timesVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 * j3);
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final long m21734timesWZ4Q5Ns(long j2, int i2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) i2) & 4294967295L, j2);
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final long m21735timesxj2QHRw(long j2, short s2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX, j2);
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m21736toByteimpl(long j2) {
        return (byte) j2;
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m21737toDoubleimpl(long j2) {
        return UnsignedKt.ulongToDouble(j2);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m21738toFloatimpl(long j2) {
        return (float) UnsignedKt.ulongToDouble(j2);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m21739toIntimpl(long j2) {
        return (int) j2;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m21740toLongimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m21741toShortimpl(long j2) {
        return (short) j2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21742toStringimpl(long j2) {
        return UnsignedKt.ulongToString(j2, 10);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m21743toUBytew2LRezQ(long j2) {
        return UByte.m21554constructorimpl((byte) j2);
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m21744toUIntpVg5ArA(long j2) {
        return UInt.m21624constructorimpl((int) j2);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m21745toULongsVKNKU(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m21746toUShortMh2AYeg(long j2) {
        return UShort.m21768constructorimpl((short) j2);
    }

    /* JADX INFO: renamed from: xor-VKZWuLQ, reason: not valid java name */
    private static final long m21747xorVKZWuLQ(long j2, long j3) {
        return m21696constructorimpl(j2 ^ j3);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.ulongCompare(this.data, uLong.data);
    }

    public final boolean equals(Object obj) {
        return m21702equalsimpl(this.data, obj);
    }

    public final int hashCode() {
        return m21708hashCodeimpl(this.data);
    }

    public final String toString() {
        return m21742toStringimpl(this.data);
    }
}
