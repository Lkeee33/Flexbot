package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import aws.smithy.kotlin.runtime.serde.json.JsonLexer$$ExternalSyntheticLambda0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorRingBuffer.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/SensorRingBuffer;", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RingBuffer;", "", MetricsConfigurationConstants.SIZE_KEY, "", "slotDurationUs", "", "slotSize", "<init>", "(IJI)V", "currentSlotUs", "latestSlotUs", "getLatestSlotUs", "()J", "advanceToUs", "timestampUs", "getAtTimestampUsOrNull", "advanceToSec", "timestampSec", "getAtTimestampSecOrNull", "resetTimeline", "", "copyFrom", "", "src", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SensorRingBuffer extends RingBuffer<float[]> {
    private long currentSlotUs;
    private final long slotDurationUs;
    private final int slotSize;

    public SensorRingBuffer(int i2, long j2, final int i3) {
        super(i2, new Function0() { // from class: com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor.SensorRingBuffer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorRingBuffer._init_$lambda$0(i3);
            }
        }, new JsonLexer$$ExternalSyntheticLambda0(4));
        this.slotDurationUs = j2;
        this.slotSize = i3;
        this.currentSlotUs = Long.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] _init_$lambda$0(int i2) {
        return new float[i2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(float[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArraysKt___ArraysJvmKt.fill$default(it, 0.0f, 0, 0, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public final float[] advanceToSec(long timestampSec) {
        return advanceToUs(timestampSec * ((long) 1000000));
    }

    public final float[] advanceToUs(long timestampUs) {
        long j2 = this.slotDurationUs;
        long j3 = (timestampUs / j2) * j2;
        long j4 = this.currentSlotUs;
        if (j4 == Long.MIN_VALUE) {
            this.currentSlotUs = j3;
            RingBuffer.advance$default(this, 0, 1, null);
            return getCurrent();
        }
        if (j3 > j4) {
            advance((int) ((j3 - j4) / j2));
            this.currentSlotUs = j3;
        }
        return getCurrent();
    }

    public final boolean copyFrom(SensorRingBuffer src) {
        Intrinsics.checkNotNullParameter(src, "src");
        if (getSize() != src.getSize() || this.slotSize != src.slotSize || this.slotDurationUs != src.slotDurationUs) {
            return false;
        }
        resetTimeline();
        if (src.getCount() == 0) {
            return true;
        }
        long currentSlotUs = src.getCurrentSlotUs() - (((long) (src.getCount() - 1)) * src.slotDurationUs);
        while (currentSlotUs <= src.getCurrentSlotUs()) {
            float[] fArrAdvanceToUs = advanceToUs(currentSlotUs);
            float[] atTimestampUsOrNull = src.getAtTimestampUsOrNull(currentSlotUs);
            if (atTimestampUsOrNull != null) {
                ArraysKt___ArraysJvmKt.copyInto$default(atTimestampUsOrNull, fArrAdvanceToUs, 0, 0, 0, 14, (Object) null);
            }
            currentSlotUs += src.slotDurationUs;
        }
        return true;
    }

    public final float[] getAtTimestampSecOrNull(long timestampSec) {
        return getAtTimestampUsOrNull(timestampSec * ((long) 1000000));
    }

    public final float[] getAtTimestampUsOrNull(long timestampUs) {
        long j2 = this.currentSlotUs;
        if (j2 == Long.MIN_VALUE) {
            return null;
        }
        long j3 = this.slotDurationUs;
        return getOrNull((getCount() - 1) + ((int) ((((timestampUs / j3) * j3) - j2) / j3)));
    }

    /* JADX INFO: renamed from: getLatestSlotUs, reason: from getter */
    public final long getCurrentSlotUs() {
        return this.currentSlotUs;
    }

    public final void resetTimeline() {
        reset();
        this.currentSlotUs = Long.MIN_VALUE;
    }
}
