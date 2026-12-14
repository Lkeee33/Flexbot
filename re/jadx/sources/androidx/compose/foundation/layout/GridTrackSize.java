package androidx.compose.foundation.layout;

import androidx.annotation.FloatRange;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.Dp;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/GridTrackSize;", "Landroidx/compose/foundation/layout/GridTrackSpec;", "encodedValue", "", "constructor-impl", "(J)J", "type", "", "getType-impl$foundation_layout", "(J)I", "value", "", "getValue-impl$foundation_layout", "(J)F", "minValue", "getMinValue-impl$foundation_layout", "maxValue", "getMaxValue-impl$foundation_layout", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "equals", "", "other", "", "hashCode", "Companion", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Immutable
@JvmInline
@ExperimentalGridApi
public final class GridTrackSize implements GridTrackSpec {
    private static final long Auto;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final long MaxContent;
    private static final long MinContent;
    public static final int TypeAuto = 6;
    public static final int TypeFixed = 1;
    public static final int TypeFlex = 3;
    public static final int TypeMaxContent = 5;
    public static final int TypeMinContent = 4;
    public static final int TypeMinMax = 7;
    public static final int TypePercentage = 2;
    private final long encodedValue;

    /* JADX INFO: compiled from: Grid.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0011J\u0019\u0010\u0016\u001a\u00020\r2\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u0011J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000f2\b\b\u0001\u0010\u001c\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010'\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010\u001eJ\u001f\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0013\u0010\u001f\u001a\u00020\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010#\u001a\u00020\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0013\u0010%\u001a\u00020\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b&\u0010!¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/GridTrackSize$Companion;", "", "<init>", "()V", "TypeFixed", "", "TypePercentage", "TypeFlex", "TypeMinContent", "TypeMaxContent", "TypeAuto", "TypeMinMax", "Fixed", "Landroidx/compose/foundation/layout/GridTrackSize;", MetricsConfigurationConstants.SIZE_KEY, "Landroidx/compose/ui/unit/Dp;", "Fixed-psSkOvk", "(F)J", "Percentage", "value", "", "Percentage-9Tp3RV8", "Flex", "weight", "Landroidx/compose/foundation/layout/Fr;", "Flex-KGB9zo8", "MinMax", "min", "max", "MinMax-1z8F7YY", "(FF)J", "MinContent", "getMinContent-eyNpfc4", "()J", "J", "MaxContent", "getMaxContent-eyNpfc4", "Auto", "getAuto-eyNpfc4", "packMinMax", "packMinMax-ALYS8Xw", "pack", "type", "pack-ALYS8Xw", "(IF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: pack-ALYS8Xw, reason: not valid java name */
        public final long m1260packALYS8Xw(int type, float value) {
            return GridTrackSize.m1249constructorimpl(((((long) type) & 15) << 60) | (((long) Float.floatToRawIntBits(value)) & 4294967295L));
        }

        /* JADX INFO: renamed from: packMinMax-ALYS8Xw, reason: not valid java name */
        private final long m1261packMinMaxALYS8Xw(float min, float max) {
            if (min < 0.0f || max < 0.0f) {
                throw new IllegalArgumentException("minmax values must be non-negative");
            }
            return GridTrackSize.m1249constructorimpl(((((long) (Float.floatToRawIntBits(min) >>> 2)) & LockFreeTaskQueueCore.HEAD_MASK) << 30) | 8070450532247928832L | (LockFreeTaskQueueCore.HEAD_MASK & ((long) (Float.floatToRawIntBits(max) >>> 2))));
        }

        @Stable
        /* JADX INFO: renamed from: Fixed-psSkOvk, reason: not valid java name */
        public final long m1262FixedpsSkOvk(float size) {
            if (!Dp.m9510equalsimpl0(size, Dp.INSTANCE.m9525getUnspecifiedD9Ej5fM()) && size >= 0.0f) {
                return m1260packALYS8Xw(1, size);
            }
            throw new IllegalArgumentException(("Fixed size must be non-negative and specified (was " + ((Object) Dp.m9516toStringimpl(size)) + ')').toString());
        }

        @Stable
        /* JADX INFO: renamed from: Flex-KGB9zo8, reason: not valid java name */
        public final long m1263FlexKGB9zo8(@FloatRange(from = 0.0d) float weight) {
            if (weight >= 0.0f) {
                return m1260packALYS8Xw(3, weight);
            }
            throw new IllegalArgumentException("Flex weight must be non-negative");
        }

        @Stable
        /* JADX INFO: renamed from: MinMax-1z8F7YY, reason: not valid java name */
        public final long m1264MinMax1z8F7YY(float min, @FloatRange(from = 0.0d) float max) {
            if (min < 0.0f) {
                throw new IllegalArgumentException("MinMax minimum size cannot be negative");
            }
            if (max >= 0.0f) {
                return m1261packMinMaxALYS8Xw(min, max);
            }
            throw new IllegalArgumentException("MinMax max weight cannot be negative");
        }

        @Stable
        /* JADX INFO: renamed from: Percentage-9Tp3RV8, reason: not valid java name */
        public final long m1265Percentage9Tp3RV8(@FloatRange(from = 0.0d) float value) {
            if (value >= 0.0f) {
                return m1260packALYS8Xw(2, value);
            }
            throw new IllegalArgumentException("Percentage cannot be negative");
        }

        /* JADX INFO: renamed from: getAuto-eyNpfc4, reason: not valid java name */
        public final long m1266getAutoeyNpfc4() {
            return GridTrackSize.Auto;
        }

        /* JADX INFO: renamed from: getMaxContent-eyNpfc4, reason: not valid java name */
        public final long m1267getMaxContenteyNpfc4() {
            return GridTrackSize.MaxContent;
        }

        /* JADX INFO: renamed from: getMinContent-eyNpfc4, reason: not valid java name */
        public final long m1268getMinContenteyNpfc4() {
            return GridTrackSize.MinContent;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        MinContent = companion.m1260packALYS8Xw(4, 0.0f);
        MaxContent = companion.m1260packALYS8Xw(5, 0.0f);
        Auto = companion.m1260packALYS8Xw(6, 0.0f);
    }

    private /* synthetic */ GridTrackSize(long j2) {
        this.encodedValue = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GridTrackSize m1248boximpl(long j2) {
        return new GridTrackSize(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1249constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1250equalsimpl(long j2, Object obj) {
        return (obj instanceof GridTrackSize) && j2 == ((GridTrackSize) obj).getEncodedValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1251equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getMaxValue-impl$foundation_layout, reason: not valid java name */
    public static final float m1252getMaxValueimpl$foundation_layout(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(((int) (j2 & LockFreeTaskQueueCore.HEAD_MASK)) << 2);
    }

    /* JADX INFO: renamed from: getMinValue-impl$foundation_layout, reason: not valid java name */
    public static final float m1253getMinValueimpl$foundation_layout(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(((int) ((j2 >>> 30) & LockFreeTaskQueueCore.HEAD_MASK)) << 2);
    }

    /* JADX INFO: renamed from: getType-impl$foundation_layout, reason: not valid java name */
    public static final int m1254getTypeimpl$foundation_layout(long j2) {
        return (int) (j2 >>> 60);
    }

    /* JADX INFO: renamed from: getValue-impl$foundation_layout, reason: not valid java name */
    public static final float m1255getValueimpl$foundation_layout(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) j2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1256hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1257toStringimpl(long j2) {
        switch (m1254getTypeimpl$foundation_layout(j2)) {
            case 1:
                return "Fixed(" + m1255getValueimpl$foundation_layout(j2) + "dp)";
            case 2:
                return "Percentage(" + m1255getValueimpl$foundation_layout(j2) + ')';
            case 3:
                return "Flex(" + m1255getValueimpl$foundation_layout(j2) + "fr)";
            case 4:
                return "MinContent";
            case 5:
                return "MaxContent";
            case 6:
                return "Auto";
            case 7:
                return "MinMax(" + m1253getMinValueimpl$foundation_layout(j2) + "dp, " + m1252getMaxValueimpl$foundation_layout(j2) + "fr)";
            default:
                return "Unknown";
        }
    }

    public boolean equals(Object other) {
        return m1250equalsimpl(this.encodedValue, other);
    }

    public int hashCode() {
        return m1256hashCodeimpl(this.encodedValue);
    }

    public String toString() {
        return m1257toStringimpl(this.encodedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getEncodedValue() {
        return this.encodedValue;
    }
}
