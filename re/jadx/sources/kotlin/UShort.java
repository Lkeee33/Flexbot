package kotlin;

import androidx.collection.MutableFloatFloatMap$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: UShort.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087@\u0018\u0000 p2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001pB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0014\u0010\nJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0016\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u0017\u0010\u0010J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001a\u0010\nJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001c\u0010\rJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u001d\u0010\u0010J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u001e\u0010\u0019J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001f\u0010\nJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\rJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\"\u0010\u0010J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b#\u0010\u0019J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b$\u0010\nJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b&\u0010\rJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b'\u0010\u0010J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b(\u0010\u0019J\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b)\u0010\nJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b+\u0010\rJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b,\u0010\u0010J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b-\u0010\u0019J\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b.\u0010\nJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b0\u0010\rJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b1\u0010\u0010J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b2\u0010\u0019J\u0018\u00105\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b6\u00107J\u0018\u00105\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b8\u0010\u0010J\u0018\u00105\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b9\u0010\u0019J\u0010\u0010;\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b:\u0010\u0005J\u0010\u0010=\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b<\u0010\u0005J\u0018\u0010A\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b?\u0010@J\u0018\u0010C\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bB\u0010@J\u0018\u0010E\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bD\u00107J\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bF\u00107J\u0018\u0010I\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bH\u00107J\u0010\u0010K\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bJ\u0010\u0005J\u0010\u0010O\u001a\u00020LH\u0087\b¢\u0006\u0004\bM\u0010NJ\u0010\u0010Q\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bP\u0010\u0005J\u0010\u0010T\u001a\u00020\bH\u0087\b¢\u0006\u0004\bR\u0010SJ\u0010\u0010X\u001a\u00020UH\u0087\b¢\u0006\u0004\bV\u0010WJ\u0010\u0010Z\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bY\u0010NJ\u0010\u0010\\\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b[\u0010\u0005J\u0010\u0010^\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b]\u0010SJ\u0010\u0010`\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b_\u0010WJ\u0010\u0010d\u001a\u00020aH\u0087\b¢\u0006\u0004\bb\u0010cJ\u0010\u0010h\u001a\u00020eH\u0087\b¢\u0006\u0004\bf\u0010gJ\u000f\u0010l\u001a\u00020iH\u0017¢\u0006\u0004\bj\u0010kR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010m\u0012\u0004\bn\u0010o\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006q"}, d2 = {"Lkotlin/UShort;", "", "", "data", "constructor-impl", "(S)S", "Lkotlin/UByte;", "other", "", "compareTo-7apg3OU", "(SB)I", "compareTo", "compareTo-xj2QHRw", "(SS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(SI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(SJ)I", "plus-7apg3OU", "plus", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(SJ)J", "minus-7apg3OU", "minus", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times-7apg3OU", "times", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div-7apg3OU", "div", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem-7apg3OU", "rem", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv-7apg3OU", "floorDiv", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod-7apg3OU", "(SB)B", "mod", "mod-xj2QHRw", "(SS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc-Mh2AYeg", "inc", "dec-Mh2AYeg", "dec", "Lkotlin/ranges/UIntRange;", "rangeTo-xj2QHRw", "(SS)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-xj2QHRw", "rangeUntil", "and-xj2QHRw", "and", "or-xj2QHRw", "or", "xor-xj2QHRw", "xor", "inv-Mh2AYeg", "inv", "", "toByte-impl", "(S)B", "toByte", "toShort-impl", "toShort", "toInt-impl", "(S)I", "toInt", "", "toLong-impl", "(S)J", "toLong", "toUByte-w2LRezQ", "toUByte", "toUShort-Mh2AYeg", "toUShort", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "", "toFloat-impl", "(S)F", "toFloat", "", "toDouble-impl", "(S)D", "toDouble", "", "toString-impl", "(S)Ljava/lang/String;", "toString", "S", "getData$annotations", "()V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
@JvmInline
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final short MAX_VALUE = -1;
    public static final short MIN_VALUE = 0;
    public static final int SIZE_BITS = 16;
    public static final int SIZE_BYTES = 2;
    public final short data;

    /* JADX INFO: compiled from: UShort.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\b\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UShort$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UShort;", "S", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ UShort(short s2) {
        this.data = s2;
    }

    /* JADX INFO: renamed from: and-xj2QHRw, reason: not valid java name */
    private static final short m21762andxj2QHRw(short s2, short s3) {
        return m21768constructorimpl((short) (s2 & s3));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m21763boximpl(short s2) {
        return new UShort(s2);
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m21764compareTo7apg3OU(short s2, byte b2) {
        return Intrinsics.compare(s2 & 65535, b2 & 255);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m21765compareToVKZWuLQ(short s2, long j2) {
        return Long.compareUnsigned(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j2);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m21766compareToWZ4Q5Ns(short s2, int i2) {
        return Integer.compareUnsigned(UInt.m21624constructorimpl(s2 & 65535), i2);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static int m21767compareToxj2QHRw(short s2, short s3) {
        return Intrinsics.compare(s2 & 65535, s3 & 65535);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m21768constructorimpl(short s2) {
        return s2;
    }

    /* JADX INFO: renamed from: dec-Mh2AYeg, reason: not valid java name */
    private static final short m21769decMh2AYeg(short s2) {
        return m21768constructorimpl((short) (s2 - 1));
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m21770div7apg3OU(short s2, byte b2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m21771divVKZWuLQ(short s2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j2);
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m21772divWZ4Q5Ns(short s2, int i2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), i2);
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m21773divxj2QHRw(short s2, short s3) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21774equalsimpl(short s2, Object obj) {
        return (obj instanceof UShort) && s2 == ((UShort) obj).data;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21775equalsimpl0(short s2, short s3) {
        return s2 == s3;
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m21776floorDiv7apg3OU(short s2, byte b2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m21777floorDivVKZWuLQ(short s2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j2);
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m21778floorDivWZ4Q5Ns(short s2, int i2) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), i2);
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m21779floorDivxj2QHRw(short s2, short s3) {
        return Integer.divideUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535));
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21780hashCodeimpl(short s2) {
        return Short.hashCode(s2);
    }

    /* JADX INFO: renamed from: inc-Mh2AYeg, reason: not valid java name */
    private static final short m21781incMh2AYeg(short s2) {
        return m21768constructorimpl((short) (s2 + 1));
    }

    /* JADX INFO: renamed from: inv-Mh2AYeg, reason: not valid java name */
    private static final short m21782invMh2AYeg(short s2) {
        return m21768constructorimpl((short) (~s2));
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m21783minus7apg3OU(short s2, byte b2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) - UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m21784minusVKZWuLQ(short s2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) - j2);
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21785minusWZ4Q5Ns(short s2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) - i2);
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m21786minusxj2QHRw(short s2, short s3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) - UInt.m21624constructorimpl(s3 & 65535));
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m21787mod7apg3OU(short s2, byte b2) {
        return UByte.m21554constructorimpl((byte) Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(b2 & 255)));
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m21788modVKZWuLQ(short s2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j2);
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m21789modWZ4Q5Ns(short s2, int i2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), i2);
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m21790modxj2QHRw(short s2, short s3) {
        return m21768constructorimpl((short) Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535)));
    }

    /* JADX INFO: renamed from: or-xj2QHRw, reason: not valid java name */
    private static final short m21791orxj2QHRw(short s2, short s3) {
        return m21768constructorimpl((short) (s2 | s3));
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m21792plus7apg3OU(short s2, byte b2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) + UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m21793plusVKZWuLQ(short s2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) + j2);
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21794plusWZ4Q5Ns(short s2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) + i2);
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m21795plusxj2QHRw(short s2, short s3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s3 & 65535) + UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: rangeTo-xj2QHRw, reason: not valid java name */
    private static final UIntRange m21796rangeToxj2QHRw(short s2, short s3) {
        return new UIntRange(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535), 1);
    }

    /* JADX INFO: renamed from: rangeUntil-xj2QHRw, reason: not valid java name */
    private static final UIntRange m21797rangeUntilxj2QHRw(short s2, short s3) {
        return URangesKt___URangesKt.m22703untilJ1ME1BU(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535));
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m21798rem7apg3OU(short s2, byte b2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m21799remVKZWuLQ(short s2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j2);
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m21800remWZ4Q5Ns(short s2, int i2) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), i2);
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m21801remxj2QHRw(short s2, short s3) {
        return Integer.remainderUnsigned(UInt.m21624constructorimpl(s2 & 65535), UInt.m21624constructorimpl(s3 & 65535));
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m21802times7apg3OU(short s2, byte b2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(b2 & 255) * UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m21803timesVKZWuLQ(short s2, long j2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX, j2);
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m21804timesWZ4Q5Ns(short s2, int i2) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s2 & 65535) * i2);
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m21805timesxj2QHRw(short s2, short s3) {
        return UInt.m21624constructorimpl(UInt.m21624constructorimpl(s3 & 65535) * UInt.m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m21806toByteimpl(short s2) {
        return (byte) s2;
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m21807toDoubleimpl(short s2) {
        return UnsignedKt.uintToDouble(s2 & 65535);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m21808toFloatimpl(short s2) {
        return (float) UnsignedKt.uintToDouble(s2 & 65535);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m21809toIntimpl(short s2) {
        return s2 & 65535;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m21810toLongimpl(short s2) {
        return ((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m21811toShortimpl(short s2) {
        return s2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21812toStringimpl(short s2) {
        return String.valueOf(s2 & 65535);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m21813toUBytew2LRezQ(short s2) {
        return UByte.m21554constructorimpl((byte) s2);
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m21814toUIntpVg5ArA(short s2) {
        return UInt.m21624constructorimpl(s2 & 65535);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m21815toULongsVKNKU(short s2) {
        return ULong.m21696constructorimpl(((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m21816toUShortMh2AYeg(short s2) {
        return s2;
    }

    /* JADX INFO: renamed from: xor-xj2QHRw, reason: not valid java name */
    private static final short m21817xorxj2QHRw(short s2, short s3) {
        return m21768constructorimpl((short) (s2 ^ s3));
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.compare(this.data & 65535, uShort.data & 65535);
    }

    public final boolean equals(Object obj) {
        return m21774equalsimpl(this.data, obj);
    }

    public final int hashCode() {
        return m21780hashCodeimpl(this.data);
    }

    public final String toString() {
        return m21812toStringimpl(this.data);
    }
}
