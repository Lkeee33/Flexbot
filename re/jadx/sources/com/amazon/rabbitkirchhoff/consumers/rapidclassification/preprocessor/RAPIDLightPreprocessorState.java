package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.kirchhoff.core.LightData;
import com.amazon.rabbitkirchhoff.utils.MLUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: RAPIDLightPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0005J\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0015H\u0002J \u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0005H\u0002J\u001f\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0(H\u0002J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0000R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDLightPreprocessorState;", "", "<init>", "()V", "value", "", "currentSecond", "getCurrentSecond", "()J", "currentSecondReadings", "", "", "lastLogValue", "lastRawLux", "lastReading", "Lcom/amazon/kirchhoff/core/LightData;", "ring", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/SensorRingBuffer;", "isEmpty", "", "getFeaturesAtTimestamp", "", "second", "addReading", "", "data", "advanceToTimestamp", "newSecond", "fillGapSecond", "features", "buildFeatures", "computeLookbackFeatures", "logValue", "referenceSecond", "logNSecondsAgo", "n", "", "(IJ)Ljava/lang/Float;", "setTrendFeatures", "window", "", "copyFrom", "other", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDLightPreprocessorState {
    private static final int BUFFER = 275;
    private static final int LIGHT_CHANGE_10S = 3;
    private static final int LIGHT_CHANGE_3S = 2;
    private static final float LIGHT_CHANGE_THRESHOLD = 0.05f;
    private static final int LIGHT_DERIVATIVE = 1;
    private static final int LIGHT_LOG = 0;
    private static final int LIGHT_STD_5S = 4;
    private static final int LIGHT_TREND_5S = 5;
    private static final int LIGHT_TREND_STRENGTH = 6;
    private static final int LUX_RAW = 7;
    private static final int MAX_READINGS_PER_SECOND = 100;
    private static final int NUM_FEATURES = 8;
    private static final long SLOT_DURATION_US = 1000000;
    private static final float TREND_MAJORITY = 0.6f;
    private static final int TREND_WINDOW = 5;
    private float lastLogValue;
    private float lastRawLux;
    private LightData lastReading;
    private long currentSecond = Long.MIN_VALUE;
    private final List<Float> currentSecondReadings = new ArrayList();
    private final SensorRingBuffer ring = new SensorRingBuffer(276, 1000000, 8);

    private final void buildFeatures(float[] features) {
        if (this.currentSecondReadings.isEmpty()) {
            fillGapSecond(features, this.currentSecond);
            return;
        }
        float fMax = Math.max(0.0f, MLUtils.median$default(MLUtils.INSTANCE, this.currentSecondReadings, false, 2, null));
        float fLog10 = (float) Math.log10(1.0f + fMax);
        features[0] = fLog10;
        features[7] = fMax;
        this.lastLogValue = fLog10;
        this.lastRawLux = fMax;
        computeLookbackFeatures(features, fLog10, this.currentSecond);
    }

    private final void computeLookbackFeatures(float[] features, float logValue, long referenceSecond) {
        Float fLogNSecondsAgo = logNSecondsAgo(1, referenceSecond);
        if (fLogNSecondsAgo != null) {
            features[1] = logValue - fLogNSecondsAgo.floatValue();
        }
        Float fLogNSecondsAgo2 = logNSecondsAgo(3, referenceSecond);
        if (fLogNSecondsAgo2 != null) {
            features[2] = logValue - fLogNSecondsAgo2.floatValue();
        }
        Float fLogNSecondsAgo3 = logNSecondsAgo(10, referenceSecond);
        if (fLogNSecondsAgo3 != null) {
            features[3] = logValue - fLogNSecondsAgo3.floatValue();
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, 5);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Float fLogNSecondsAgo4 = logNSecondsAgo(((IntIterator) it).nextInt(), referenceSecond);
            if (fLogNSecondsAgo4 != null) {
                arrayList.add(fLogNSecondsAgo4);
            }
        }
        List<Float> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
        if (listReversed.size() > 1) {
            features[4] = MLUtils.std$default(MLUtils.INSTANCE, listReversed, 0.0f, 0, 6, (Object) null);
            setTrendFeatures(features, listReversed);
        }
    }

    private final void fillGapSecond(float[] features, long second) {
        float f2 = this.lastLogValue;
        features[0] = f2;
        features[7] = this.lastRawLux;
        features[6] = 1.0f;
        computeLookbackFeatures(features, f2, second);
        MLUtils.INSTANCE.sanitize(features);
    }

    private final Float logNSecondsAgo(int n2, long referenceSecond) {
        float[] atTimestampSecOrNull = this.ring.getAtTimestampSecOrNull(referenceSecond - ((long) n2));
        if (atTimestampSecOrNull != null) {
            return Float.valueOf(atTimestampSecOrNull[0]);
        }
        return null;
    }

    private final void setTrendFeatures(float[] features, List<Float> window) {
        float f2;
        int size = window.size() - 1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int i5 = i2 + 1;
            float fFloatValue = window.get(i5).floatValue() - window.get(i2).floatValue();
            if (fFloatValue > 0.05f) {
                i3++;
            } else if (fFloatValue < -0.05f) {
                i4++;
            }
            i2 = i5;
        }
        float size2 = window.size() - 1;
        float f3 = i3 / size2;
        float f4 = i4 / size2;
        if (f3 > 0.6f) {
            f2 = 1.0f;
        } else {
            f2 = f4 > 0.6f ? -1.0f : 0.0f;
        }
        features[5] = f2;
        if (f3 <= 0.6f) {
            f3 = f4 > 0.6f ? f4 : 1.0f - ((i3 + i4) / size2);
        }
        features[6] = f3;
    }

    public final void addReading(LightData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.currentSecondReadings.size() >= 100) {
            return;
        }
        LightData lightData = this.lastReading;
        if (lightData != null && data.getTimestamp() == lightData.getTimestamp()) {
            float lux = data.getLux();
            LightData lightData2 = this.lastReading;
            if (Intrinsics.areEqual(lux, lightData2 != null ? Float.valueOf(lightData2.getLux()) : null)) {
                return;
            }
        }
        this.currentSecondReadings.add(Float.valueOf(data.getLux()));
        this.lastReading = data;
    }

    public final void advanceToTimestamp(long newSecond) {
        if (isEmpty()) {
            this.currentSecond = newSecond;
            return;
        }
        long currentSlotUs = this.ring.getCurrentSlotUs() == Long.MIN_VALUE ? this.currentSecond : this.ring.getCurrentSlotUs() / 1000000;
        float[] fArrAdvanceToSec = this.ring.advanceToSec(this.currentSecond);
        while (true) {
            currentSlotUs++;
            if (currentSlotUs >= this.currentSecond) {
                break;
            }
            float[] atTimestampSecOrNull = this.ring.getAtTimestampSecOrNull(currentSlotUs);
            if (atTimestampSecOrNull != null) {
                fillGapSecond(atTimestampSecOrNull, currentSlotUs);
            }
        }
        buildFeatures(fArrAdvanceToSec);
        MLUtils.INSTANCE.sanitize(fArrAdvanceToSec);
        this.currentSecondReadings.clear();
        long j2 = this.currentSecond;
        while (true) {
            j2++;
            if (j2 >= newSecond) {
                this.currentSecond = newSecond;
                return;
            }
            fillGapSecond(this.ring.advanceToSec(j2), j2);
        }
    }

    public final void copyFrom(RAPIDLightPreprocessorState other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.currentSecond = other.currentSecond;
        this.currentSecondReadings.clear();
        this.currentSecondReadings.addAll(other.currentSecondReadings);
        this.lastLogValue = other.lastLogValue;
        this.lastRawLux = other.lastRawLux;
        this.lastReading = other.lastReading;
        this.ring.copyFrom(other.ring);
    }

    public final long getCurrentSecond() {
        return this.currentSecond;
    }

    public final float[] getFeaturesAtTimestamp(long second) {
        return this.ring.getAtTimestampSecOrNull(second);
    }

    public final boolean isEmpty() {
        return this.currentSecond == Long.MIN_VALUE;
    }
}
