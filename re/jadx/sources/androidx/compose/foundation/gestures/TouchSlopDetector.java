package androidx.compose.foundation.gestures;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\u00020\r*\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\r*\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006'"}, d2 = {"Landroidx/compose/foundation/gestures/TouchSlopDetector;", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "initialPositionChange", "Landroidx/compose/ui/geometry/Offset;", "<init>", "(Landroidx/compose/foundation/gestures/Orientation;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "setOrientation", "(Landroidx/compose/foundation/gestures/Orientation;)V", "mainAxis", "", "mainAxis-k-4lQ0M", "(J)F", "crossAxis", "crossAxis-k-4lQ0M", "totalPositionChange", "J", "getPostSlopOffset", "positionChange", "touchSlop", "shouldCommit", "", "getPostSlopOffset-qto3Fdw", "(JFZ)J", AttestationMetricValue.FLOW_RESET, "", "initialPositionAccumulator", "reset-k-4lQ0M", "(J)V", "isDeltaAtAngleOfInterest", DeltaItinerarySyncManager.METRIC_ITINERARY_TYPE_DELTA, "isDeltaAtAngleOfInterest-k-4lQ0M", "(J)Z", "calculatePostSlopOffset", "calculatePostSlopOffset-tuRUvjQ", "(F)J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TouchSlopDetector {
    public static final int $stable = 8;
    private Orientation orientation;
    private long totalPositionChange;

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TouchSlopDetector(Orientation orientation, long j2) {
        this.orientation = orientation;
        this.totalPositionChange = j2;
    }

    public /* synthetic */ TouchSlopDetector(Orientation orientation, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : orientation, (i2 & 2) != 0 ? Offset.INSTANCE.m6375getZeroF1C5BW0() : j2, null);
    }

    public /* synthetic */ TouchSlopDetector(Orientation orientation, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(orientation, j2);
    }

    /* JADX INFO: renamed from: calculatePostSlopOffset-tuRUvjQ, reason: not valid java name */
    private final long m885calculatePostSlopOffsettuRUvjQ(float touchSlop) {
        if (this.orientation == null) {
            long j2 = this.totalPositionChange;
            return Offset.m6363minusMKHz9U(this.totalPositionChange, Offset.m6366timestuRUvjQ(Offset.m6354divtuRUvjQ(j2, Offset.m6357getDistanceimpl(j2)), touchSlop));
        }
        float fM891mainAxisk4lQ0M = m891mainAxisk4lQ0M(this.totalPositionChange) - (Math.signum(m891mainAxisk4lQ0M(this.totalPositionChange)) * touchSlop);
        float fM888crossAxisk4lQ0M = m888crossAxisk4lQ0M(this.totalPositionChange);
        if (this.orientation != Orientation.Horizontal) {
            return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(fM888crossAxisk4lQ0M)) << 32) | (((long) Float.floatToRawIntBits(fM891mainAxisk4lQ0M)) & 4294967295L));
        }
        return Offset.m6351constructorimpl((((long) Float.floatToRawIntBits(fM888crossAxisk4lQ0M)) & 4294967295L) | (Float.floatToRawIntBits(fM891mainAxisk4lQ0M) << 32));
    }

    /* JADX INFO: renamed from: getPostSlopOffset-qto3Fdw$default, reason: not valid java name */
    public static /* synthetic */ long m886getPostSlopOffsetqto3Fdw$default(TouchSlopDetector touchSlopDetector, long j2, float f2, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        return touchSlopDetector.m889getPostSlopOffsetqto3Fdw(j2, f2, z2);
    }

    /* JADX INFO: renamed from: reset-k-4lQ0M$default, reason: not valid java name */
    public static /* synthetic */ void m887resetk4lQ0M$default(TouchSlopDetector touchSlopDetector, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = Offset.INSTANCE.m6375getZeroF1C5BW0();
        }
        touchSlopDetector.m892resetk4lQ0M(j2);
    }

    /* JADX INFO: renamed from: crossAxis-k-4lQ0M, reason: not valid java name */
    public final float m888crossAxisk4lQ0M(long j2) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j2 & 4294967295L : j2 >> 32));
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: getPostSlopOffset-qto3Fdw, reason: not valid java name */
    public final long m889getPostSlopOffsetqto3Fdw(long positionChange, float touchSlop, boolean shouldCommit) {
        long jM6364plusMKHz9U;
        if (shouldCommit) {
            jM6364plusMKHz9U = Offset.m6364plusMKHz9U(this.totalPositionChange, positionChange);
            this.totalPositionChange = jM6364plusMKHz9U;
        } else {
            jM6364plusMKHz9U = Offset.m6364plusMKHz9U(this.totalPositionChange, positionChange);
        }
        return (this.orientation == null ? Offset.m6357getDistanceimpl(jM6364plusMKHz9U) : Math.abs(m891mainAxisk4lQ0M(jM6364plusMKHz9U))) >= touchSlop ? m885calculatePostSlopOffsettuRUvjQ(touchSlop) : Offset.INSTANCE.m6374getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: renamed from: isDeltaAtAngleOfInterest-k-4lQ0M, reason: not valid java name */
    public final boolean m890isDeltaAtAngleOfInterestk4lQ0M(long delta) {
        long jM6364plusMKHz9U = Offset.m6364plusMKHz9U(this.totalPositionChange, delta);
        double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jM6364plusMKHz9U & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jM6364plusMKHz9U >> 32))))) * 180)) / 3.141592653589793d;
        Orientation orientation = this.orientation;
        int i2 = orientation == null ? -1 : WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i2 != 1) {
            return i2 == 2 && dAtan2 > 30.0d;
        }
        return dAtan2 < 30.0d;
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m891mainAxisk4lQ0M(long j2) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j2 >> 32 : j2 & 4294967295L));
    }

    /* JADX INFO: renamed from: reset-k-4lQ0M, reason: not valid java name */
    public final void m892resetk4lQ0M(long initialPositionAccumulator) {
        this.totalPositionChange = initialPositionAccumulator;
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }
}
