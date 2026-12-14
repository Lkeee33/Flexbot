package kotlin;

import androidx.collection.MutableFloatFloatMap$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;

/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: classes20.dex */
@JvmInline
public final class UByte implements Comparable<UByte> {
    public static final Companion Companion = new Companion(0);
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    public final byte data;

    /* JADX INFO: compiled from: UByte.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\b\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UByte$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UByte;", "B", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ UByte(byte b2) {
        this.data = b2;
    }

    /* JADX INFO: renamed from: and-7apg3OU, reason: not valid java name */
    private static final byte m21548and7apg3OU(byte b2, byte b3) {
        return m21554constructorimpl((byte) (b2 & b3));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m21549boximpl(byte b2) {
        return new UByte(b2);
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static int m21550compareTo7apg3OU(byte b2, byte b3) {
        return Intrinsics.compare(b2 & 255, b3 & 255);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m21551compareToVKZWuLQ(byte b2, long j2) {
        return Long.compareUnsigned(ULong.m21696constructorimpl(((long) b2) & 255), j2);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m21552compareToWZ4Q5Ns(byte b2, int i2) {
        return Integer.compareUnsigned(UInt.m21624constructorimpl(b2 & 255), i2);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m21553compareToxj2QHRw(byte b2, short s2) {
        return Intrinsics.compare(b2 & 255, s2 & 65535);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m21554constructorimpl(byte b2) {
        return b2;
    }

    /* JADX INFO: renamed from: dec-w2LRezQ, reason: not valid java name */
    private static final byte m21555decw2LRezQ(byte b2) {
        return m21554constructorimpl((byte) (b2 - 1));
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m21556div7apg3OU(byte b2, byte b3) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255));
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m21557divVKZWuLQ(byte b2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) b2) & 255), j2);
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m21558divWZ4Q5Ns(byte b2, int i2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), i2);
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m21559divxj2QHRw(byte b2, short s2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21560equalsimpl(byte b2, Object obj) {
        return (obj instanceof UByte) && b2 == ((UByte) obj).data;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21561equalsimpl0(byte b2, byte b3) {
        return b2 == b3;
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m21562floorDiv7apg3OU(byte b2, byte b3) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255));
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m21563floorDivVKZWuLQ(byte b2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) b2) & 255), j2);
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m21564floorDivWZ4Q5Ns(byte b2, int i2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), i2);
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m21565floorDivxj2QHRw(byte b2, short s2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(s2 & 65535));
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21566hashCodeimpl(byte b2) {
        return Byte.hashCode(b2);
    }

    /* JADX INFO: renamed from: inc-w2LRezQ, reason: not valid java name */
    private static final byte m21567incw2LRezQ(byte b2) {
        return m21554constructorimpl((byte) (b2 + 1));
    }

    /* JADX INFO: renamed from: inv-w2LRezQ, reason: not valid java name */
    private static final byte m21568invw2LRezQ(byte b2) {
        return m21554constructorimpl((byte) (~b2));
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m21569minus7apg3OU(byte b2, byte b3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) - UInt.m21624constructorimpl(b3 & 255));
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m21570minusVKZWuLQ(byte b2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) b2) & 255) - j2);
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21571minusWZ4Q5Ns(byte b2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) - i2);
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m21572minusxj2QHRw(byte b2, short s2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) - UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m21573mod7apg3OU(byte b2, byte b3) {
        return m21554constructorimpl((byte) Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255)));
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m21574modVKZWuLQ(byte b2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) b2) & 255), j2);
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m21575modWZ4Q5Ns(byte b2, int i2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), i2);
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m21576modxj2QHRw(byte b2, short s2) {
        return UShort.m21768constructorimpl((short) Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(s2 & 65535)));
    }

    /* JADX INFO: renamed from: or-7apg3OU, reason: not valid java name */
    private static final byte m21577or7apg3OU(byte b2, byte b3) {
        return m21554constructorimpl((byte) (b2 | b3));
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m21578plus7apg3OU(byte b2, byte b3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b3 & 255) + UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m21579plusVKZWuLQ(byte b2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) b2) & 255) + j2);
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21580plusWZ4Q5Ns(byte b2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) + i2);
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m21581plusxj2QHRw(byte b2, short s2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) + UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: rangeTo-7apg3OU, reason: not valid java name */
    private static final UIntRange m21582rangeTo7apg3OU(byte b2, byte b3) {
        return new UIntRange(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255), 1);
    }

    /* JADX INFO: renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    private static final UIntRange m21583rangeUntil7apg3OU(byte b2, byte b3) {
        return URangesKt___URangesKt.m22703untilJ1ME1BU(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255));
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m21584rem7apg3OU(byte b2, byte b3) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(b3 & 255));
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m21585remVKZWuLQ(byte b2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) b2) & 255), j2);
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m21586remWZ4Q5Ns(byte b2, int i2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), i2);
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m21587remxj2QHRw(byte b2, short s2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(b2 & 255), UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m21588times7apg3OU(byte b2, byte b3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b3 & 255) * UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m21589timesVKZWuLQ(byte b2, long j2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) b2) & 255, j2);
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m21590timesWZ4Q5Ns(byte b2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) * i2);
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m21591timesxj2QHRw(byte b2, short s2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) * UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m21592toByteimpl(byte b2) {
        return b2;
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m21593toDoubleimpl(byte b2) {
        return UnsignedKt.uintToDouble(b2 & 255);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m21594toFloatimpl(byte b2) {
        return (float) UnsignedKt.uintToDouble(b2 & 255);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m21595toIntimpl(byte b2) {
        return b2 & 255;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m21596toLongimpl(byte b2) {
        return ((long) b2) & 255;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m21597toShortimpl(byte b2) {
        return (short) (b2 & 255);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21598toStringimpl(byte b2) {
        return String.valueOf(b2 & 255);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m21599toUBytew2LRezQ(byte b2) {
        return b2;
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m21600toUIntpVg5ArA(byte b2) {
        return UInt.m21624constructorimpl(b2 & 255);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m21601toULongsVKNKU(byte b2) {
        return ULong.m21696constructorimpl(((long) b2) & 255);
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m21602toUShortMh2AYeg(byte b2) {
        return UShort.m21768constructorimpl((short) (b2 & 255));
    }

    /* JADX INFO: renamed from: xor-7apg3OU, reason: not valid java name */
    private static final byte m21603xor7apg3OU(byte b2, byte b3) {
        return m21554constructorimpl((byte) (b2 ^ b3));
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(this.data & 255, uByte.data & 255);
    }

    public final boolean equals(Object obj) {
        return m21560equalsimpl(this.data, obj);
    }

    public final int hashCode() {
        return m21566hashCodeimpl(this.data);
    }

    public final String toString() {
        return m21598toStringimpl(this.data);
    }
}
