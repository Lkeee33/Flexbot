package kotlin;

import androidx.collection.MutableFloatFloatMap$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;

/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087@\u0018\u0000 u2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001uB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0013\u0010\tJ\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u0015\u0010\rJ\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0016\u0010\u000fJ\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0019\u0010\tJ\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u001b\u0010\rJ\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001c\u0010\u000fJ\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001d\u0010\u0018J\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001e\u0010\tJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b \u0010\rJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\u000fJ\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\"\u0010\u0018J\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b#\u0010\tJ\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b%\u0010\rJ\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b&\u0010\u000fJ\u0018\u0010$\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b'\u0010\u0018J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b(\u0010\tJ\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b*\u0010\rJ\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b+\u0010\u000fJ\u0018\u0010)\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b,\u0010\u0018J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b-\u0010\tJ\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b/\u0010\rJ\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b0\u0010\u000fJ\u0018\u0010.\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b1\u0010\u0018J\u0018\u00104\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b5\u00106J\u0018\u00104\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b7\u0010\u000fJ\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b8\u0010\u0018J\u0010\u0010:\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b9\u0010\u0005J\u0010\u0010<\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b;\u0010\u0005J\u0018\u0010@\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b>\u0010?J\u0018\u0010B\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bA\u0010?J\u0018\u0010E\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0002H\u0087\f¢\u0006\u0004\bD\u0010\u000fJ\u0018\u0010G\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0002H\u0087\f¢\u0006\u0004\bF\u0010\u000fJ\u0018\u0010I\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bH\u0010\u000fJ\u0018\u0010K\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bJ\u0010\u000fJ\u0018\u0010M\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bL\u0010\u000fJ\u0010\u0010O\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bN\u0010\u0005J\u0010\u0010S\u001a\u00020PH\u0087\b¢\u0006\u0004\bQ\u0010RJ\u0010\u0010W\u001a\u00020TH\u0087\b¢\u0006\u0004\bU\u0010VJ\u0010\u0010Y\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bX\u0010\u0005J\u0010\u0010]\u001a\u00020ZH\u0087\b¢\u0006\u0004\b[\u0010\\J\u0010\u0010_\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b^\u0010RJ\u0010\u0010a\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b`\u0010VJ\u0010\u0010c\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bb\u0010\u0005J\u0010\u0010e\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\bd\u0010\\J\u0010\u0010i\u001a\u00020fH\u0087\b¢\u0006\u0004\bg\u0010hJ\u0010\u0010m\u001a\u00020jH\u0087\b¢\u0006\u0004\bk\u0010lJ\u000f\u0010q\u001a\u00020nH\u0017¢\u0006\u0004\bo\u0010pR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010r\u0012\u0004\bs\u0010t\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006v"}, d2 = {"Lkotlin/UInt;", "", "", "data", "constructor-impl", "(I)I", "Lkotlin/UByte;", "other", "compareTo-7apg3OU", "(IB)I", "compareTo", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(IS)I", "compareTo-WZ4Q5Ns", "(II)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(IJ)I", "plus-7apg3OU", "plus", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(IJ)J", "minus-7apg3OU", "minus", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times-7apg3OU", "times", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div-7apg3OU", "div", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem-7apg3OU", "rem", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv-7apg3OU", "floorDiv", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod-7apg3OU", "(IB)B", "mod", "mod-xj2QHRw", "(IS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc-pVg5ArA", "inc", "dec-pVg5ArA", "dec", "Lkotlin/ranges/UIntRange;", "rangeTo-WZ4Q5Ns", "(II)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-WZ4Q5Ns", "rangeUntil", "bitCount", "shl-pVg5ArA", "shl", "shr-pVg5ArA", "shr", "and-WZ4Q5Ns", "and", "or-WZ4Q5Ns", "or", "xor-WZ4Q5Ns", "xor", "inv-pVg5ArA", "inv", "", "toByte-impl", "(I)B", "toByte", "", "toShort-impl", "(I)S", "toShort", "toInt-impl", "toInt", "", "toLong-impl", "(I)J", "toLong", "toUByte-w2LRezQ", "toUByte", "toUShort-Mh2AYeg", "toUShort", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "", "toFloat-impl", "(I)F", "toFloat", "", "toDouble-impl", "(I)D", "toDouble", "", "toString-impl", "(I)Ljava/lang/String;", "toString", "I", "getData$annotations", "()V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
@JvmInline
public final class UInt implements Comparable<UInt> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final int MAX_VALUE = -1;
    public static final int MIN_VALUE = 0;
    public static final int SIZE_BITS = 32;
    public static final int SIZE_BYTES = 4;
    public final int data;

    /* JADX INFO: compiled from: UInt.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\b\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UInt$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UInt;", "I", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ UInt(int i2) {
        this.data = i2;
    }

    /* JADX INFO: renamed from: and-WZ4Q5Ns, reason: not valid java name */
    private static final int m21618andWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 & i3);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m21619boximpl(int i2) {
        return new UInt(i2);
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m21620compareTo7apg3OU(int i2, byte b2) {
        return Integer.compareUnsigned(i2, m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m21621compareToVKZWuLQ(int i2, long j2) {
        return Long.compareUnsigned(ULong.m21696constructorimpl(((long) i2) & 4294967295L), j2);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static int m21622compareToWZ4Q5Ns(int i2, int i3) {
        return UnsignedKt.uintCompare(i2, i3);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m21623compareToxj2QHRw(int i2, short s2) {
        return Integer.compareUnsigned(i2, m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m21624constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: dec-pVg5ArA, reason: not valid java name */
    private static final int m21625decpVg5ArA(int i2) {
        return m21624constructorimpl(i2 - 1);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m21626div7apg3OU(int i2, byte b2) {
        return Integer.divideUnsigned(i2, m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m21627divVKZWuLQ(int i2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) i2) & 4294967295L), j2);
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m21628divWZ4Q5Ns(int i2, int i3) {
        return UnsignedKt.m21832uintDivideJ1ME1BU(i2, i3);
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m21629divxj2QHRw(int i2, short s2) {
        return Integer.divideUnsigned(i2, m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21630equalsimpl(int i2, Object obj) {
        return (obj instanceof UInt) && i2 == ((UInt) obj).data;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21631equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m21632floorDiv7apg3OU(int i2, byte b2) {
        return Integer.divideUnsigned(i2, m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m21633floorDivVKZWuLQ(int i2, long j2) {
        return Long.divideUnsigned(ULong.m21696constructorimpl(((long) i2) & 4294967295L), j2);
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m21634floorDivWZ4Q5Ns(int i2, int i3) {
        return Integer.divideUnsigned(i2, i3);
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m21635floorDivxj2QHRw(int i2, short s2) {
        return Integer.divideUnsigned(i2, m21624constructorimpl(s2 & 65535));
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21636hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: inc-pVg5ArA, reason: not valid java name */
    private static final int m21637incpVg5ArA(int i2) {
        return m21624constructorimpl(i2 + 1);
    }

    /* JADX INFO: renamed from: inv-pVg5ArA, reason: not valid java name */
    private static final int m21638invpVg5ArA(int i2) {
        return m21624constructorimpl(~i2);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m21639minus7apg3OU(int i2, byte b2) {
        return m21624constructorimpl(i2 - m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m21640minusVKZWuLQ(int i2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) i2) & 4294967295L) - j2);
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21641minusWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 - i3);
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m21642minusxj2QHRw(int i2, short s2) {
        return m21624constructorimpl(i2 - m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m21643mod7apg3OU(int i2, byte b2) {
        return UByte.m21554constructorimpl((byte) Integer.remainderUnsigned(i2, m21624constructorimpl(b2 & 255)));
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m21644modVKZWuLQ(int i2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) i2) & 4294967295L), j2);
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m21645modWZ4Q5Ns(int i2, int i3) {
        return Integer.remainderUnsigned(i2, i3);
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m21646modxj2QHRw(int i2, short s2) {
        return UShort.m21768constructorimpl((short) Integer.remainderUnsigned(i2, m21624constructorimpl(s2 & 65535)));
    }

    /* JADX INFO: renamed from: or-WZ4Q5Ns, reason: not valid java name */
    private static final int m21647orWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 | i3);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m21648plus7apg3OU(int i2, byte b2) {
        return m21624constructorimpl(m21624constructorimpl(b2 & 255) + i2);
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m21649plusVKZWuLQ(int i2, long j2) {
        return ULong.m21696constructorimpl(ULong.m21696constructorimpl(((long) i2) & 4294967295L) + j2);
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m21650plusWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 + i3);
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m21651plusxj2QHRw(int i2, short s2) {
        return m21624constructorimpl(m21624constructorimpl(s2 & 65535) + i2);
    }

    /* JADX INFO: renamed from: rangeTo-WZ4Q5Ns, reason: not valid java name */
    private static final UIntRange m21652rangeToWZ4Q5Ns(int i2, int i3) {
        return new UIntRange(i2, i3, 1);
    }

    /* JADX INFO: renamed from: rangeUntil-WZ4Q5Ns, reason: not valid java name */
    private static final UIntRange m21653rangeUntilWZ4Q5Ns(int i2, int i3) {
        return URangesKt___URangesKt.m22703untilJ1ME1BU(i2, i3);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m21654rem7apg3OU(int i2, byte b2) {
        return Integer.remainderUnsigned(i2, m21624constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m21655remVKZWuLQ(int i2, long j2) {
        return Long.remainderUnsigned(ULong.m21696constructorimpl(((long) i2) & 4294967295L), j2);
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m21656remWZ4Q5Ns(int i2, int i3) {
        return UnsignedKt.m21833uintRemainderJ1ME1BU(i2, i3);
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m21657remxj2QHRw(int i2, short s2) {
        return Integer.remainderUnsigned(i2, m21624constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: shl-pVg5ArA, reason: not valid java name */
    private static final int m21658shlpVg5ArA(int i2, int i3) {
        return m21624constructorimpl(i2 << i3);
    }

    /* JADX INFO: renamed from: shr-pVg5ArA, reason: not valid java name */
    private static final int m21659shrpVg5ArA(int i2, int i3) {
        return m21624constructorimpl(i2 >>> i3);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m21660times7apg3OU(int i2, byte b2) {
        return m21624constructorimpl(m21624constructorimpl(b2 & 255) * i2);
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m21661timesVKZWuLQ(int i2, long j2) {
        return MutableFloatFloatMap$$ExternalSyntheticOutline0.m(((long) i2) & 4294967295L, j2);
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m21662timesWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 * i3);
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m21663timesxj2QHRw(int i2, short s2) {
        return m21624constructorimpl(m21624constructorimpl(s2 & 65535) * i2);
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m21664toByteimpl(int i2) {
        return (byte) i2;
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m21665toDoubleimpl(int i2) {
        return UnsignedKt.uintToDouble(i2);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m21666toFloatimpl(int i2) {
        return (float) UnsignedKt.uintToDouble(i2);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m21667toIntimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m21668toLongimpl(int i2) {
        return ((long) i2) & 4294967295L;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m21669toShortimpl(int i2) {
        return (short) i2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21670toStringimpl(int i2) {
        return String.valueOf(((long) i2) & 4294967295L);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m21671toUBytew2LRezQ(int i2) {
        return UByte.m21554constructorimpl((byte) i2);
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m21672toUIntpVg5ArA(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m21673toULongsVKNKU(int i2) {
        return ULong.m21696constructorimpl(((long) i2) & 4294967295L);
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m21674toUShortMh2AYeg(int i2) {
        return UShort.m21768constructorimpl((short) i2);
    }

    /* JADX INFO: renamed from: xor-WZ4Q5Ns, reason: not valid java name */
    private static final int m21675xorWZ4Q5Ns(int i2, int i3) {
        return m21624constructorimpl(i2 ^ i3);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedKt.uintCompare(this.data, uInt.data);
    }

    public final boolean equals(Object obj) {
        return m21630equalsimpl(this.data, obj);
    }

    public final int hashCode() {
        return m21636hashCodeimpl(this.data);
    }

    public final String toString() {
        return m21670toStringimpl(this.data);
    }
}
