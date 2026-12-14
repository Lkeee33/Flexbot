package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.kirchhoff.core.CartesianVector3;
import com.amazon.rabbitkirchhoff.utils.MLUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: RAPIDImuChannelPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDImuChannelPreprocessor;", "", "hz", "", "divisor", "", "clipValue", "<init>", "(IFLjava/lang/Float;)V", "Ljava/lang/Float;", "ring", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/SensorRingBuffer;", "addSample", "", "data", "Lcom/amazon/kirchhoff/core/CartesianVector3;", "getSlot", "", "epochUs", "", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDImuChannelPreprocessor {
    private static final int BUFFER = 275;
    private static final float[] EMPTY = new float[3];
    private static final int NUM_FEATURES = 3;
    private final Float clipValue;
    private final float divisor;
    private final SensorRingBuffer ring;

    public RAPIDImuChannelPreprocessor(int i2, float f2, Float f3) {
        this.divisor = f2;
        this.clipValue = f3;
        this.ring = new SensorRingBuffer(i2 * 276, 1000000 / ((long) i2), 3);
    }

    public /* synthetic */ RAPIDImuChannelPreprocessor(int i2, float f2, Float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? 1.0f : f2, (i3 & 4) != 0 ? null : f3);
    }

    public final void addSample(CartesianVector3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        float[] fArrAdvanceToUs = this.ring.advanceToUs(data.getTimestamp());
        float x2 = data.getX() / this.divisor;
        float y2 = data.getY() / this.divisor;
        float z2 = data.getZ() / this.divisor;
        Float f2 = this.clipValue;
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            float f3 = -fFloatValue;
            x2 = RangesKt___RangesKt.coerceIn(x2, f3, fFloatValue);
            y2 = RangesKt___RangesKt.coerceIn(y2, f3, fFloatValue);
            z2 = RangesKt___RangesKt.coerceIn(z2, f3, fFloatValue);
        }
        MLUtils mLUtils = MLUtils.INSTANCE;
        fArrAdvanceToUs[0] = mLUtils.sanitize(x2);
        fArrAdvanceToUs[1] = mLUtils.sanitize(y2);
        fArrAdvanceToUs[2] = mLUtils.sanitize(z2);
    }

    public final float[] getSlot(long epochUs) {
        float[] atTimestampUsOrNull = this.ring.getAtTimestampUsOrNull(epochUs);
        return atTimestampUsOrNull == null ? EMPTY : atTimestampUsOrNull;
    }
}
