package androidx.compose.foundation.layout;

import androidx.annotation.FloatRange;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFlexBoxApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/FlexBasis;", "", "packedValue", "", "constructor-impl", "(J)J", "getPackedValue$annotations", "()V", "isAuto", "", "isAuto-impl$foundation_layout", "(J)Z", "isDp", "isDp-impl$foundation_layout", "isPercent", "isPercent-impl$foundation_layout", "value", "", "getValue-impl$foundation_layout", "(J)F", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "equals", "other", "hashCode", "", "Companion", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class FlexBasis {
    private static final long TypeAuto = 0;
    private static final long TypeDp = 1;
    private static final long TypePercent = 2;
    private static final int TypeShift = 32;
    private final long packedValue;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long Auto = m1087constructorimpl(0);

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00020\u000b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/FlexBasis$Companion;", "", "<init>", "()V", "TypeShift", "", "TypeAuto", "", "TypeDp", "TypePercent", "Auto", "Landroidx/compose/foundation/layout/FlexBasis;", "getAuto-d-lZNVs", "()J", "J", "Dp", "value", "Landroidx/compose/ui/unit/Dp;", "Dp-cHuBJEI", "(F)J", "Percent", "", "Percent-uoj9tHE", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Dp-cHuBJEI, reason: not valid java name */
        public final long m1097DpcHuBJEI(float value) {
            return FlexBasis.m1087constructorimpl((((long) Float.floatToIntBits(value)) & 4294967295L) | 4294967296L);
        }

        /* JADX INFO: renamed from: Percent-uoj9tHE, reason: not valid java name */
        public final long m1098Percentuoj9tHE(@FloatRange(from = 0.0d, to = 1.0d) float value) {
            return FlexBasis.m1087constructorimpl((((long) Float.floatToIntBits(value)) & 4294967295L) | 8589934592L);
        }

        /* JADX INFO: renamed from: getAuto-d-lZNVs, reason: not valid java name */
        public final long m1099getAutodlZNVs() {
            return FlexBasis.Auto;
        }
    }

    private /* synthetic */ FlexBasis(long j2) {
        this.packedValue = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FlexBasis m1086boximpl(long j2) {
        return new FlexBasis(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1087constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1088equalsimpl(long j2, Object obj) {
        return (obj instanceof FlexBasis) && j2 == ((FlexBasis) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1089equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getValue-impl$foundation_layout, reason: not valid java name */
    public static final float m1090getValueimpl$foundation_layout(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) j2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1091hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: isAuto-impl$foundation_layout, reason: not valid java name */
    public static final boolean m1092isAutoimpl$foundation_layout(long j2) {
        return (j2 >>> 32) == 0;
    }

    /* JADX INFO: renamed from: isDp-impl$foundation_layout, reason: not valid java name */
    public static final boolean m1093isDpimpl$foundation_layout(long j2) {
        return (j2 >>> 32) == 1;
    }

    /* JADX INFO: renamed from: isPercent-impl$foundation_layout, reason: not valid java name */
    public static final boolean m1094isPercentimpl$foundation_layout(long j2) {
        return (j2 >>> 32) == 2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1095toStringimpl(long j2) {
        if (m1092isAutoimpl$foundation_layout(j2)) {
            return "FlexBasis.Auto";
        }
        if (m1093isDpimpl$foundation_layout(j2)) {
            return "FlexBasis.Dp(" + m1090getValueimpl$foundation_layout(j2) + ".dp)";
        }
        if (!m1094isPercentimpl$foundation_layout(j2)) {
            return "FlexBasis.Unknown";
        }
        return "FlexBasis.Percent(" + MathKt__MathJVMKt.roundToInt(m1090getValueimpl$foundation_layout(j2) * 100) + "%)";
    }

    public boolean equals(Object other) {
        return m1088equalsimpl(this.packedValue, other);
    }

    public int hashCode() {
        return m1091hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m1095toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }
}
