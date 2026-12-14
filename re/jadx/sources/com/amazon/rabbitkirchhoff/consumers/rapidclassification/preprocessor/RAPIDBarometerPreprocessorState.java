package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.kirchhoff.core.BarometerDataPackage;
import com.amazon.rabbitkirchhoff.utils.MLUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: RAPIDBarometerPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0005J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010%\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0018\u0010&\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0000R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDBarometerPreprocessorState;", "", "<init>", "()V", "value", "", "currentSecond", "getCurrentSecond", "()J", "currentSecondReadings", "", "", "firstMedian", "Ljava/lang/Float;", "lastMedian", "lastReading", "Lcom/amazon/kirchhoff/core/BarometerDataPackage;", "ring", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/SensorRingBuffer;", "isEmpty", "", "getFeaturesAtTimestamp", "", "second", "addReading", "", "data", "advanceToTimestamp", "newSecond", "fillGapSecond", "features", "medianNSecondsAgo", "n", "", "referenceSecond", "(IJ)Ljava/lang/Float;", "buildFeatures", "computeLookbackFeatures", "setTrendFeatures", "setStd5s", "copyFrom", "barometerState", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDBarometerPreprocessorState {
    private static final int BUFFER = 275;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_READINGS_PER_SECOND = 100;
    private static final int NUM_FEATURES = 13;
    public static final int PRESSURE_ACCELERATION = 4;
    public static final int PRESSURE_CHANGE_10S = 6;
    public static final int PRESSURE_CHANGE_30S = 7;
    public static final int PRESSURE_CHANGE_3S = 5;
    private static final float PRESSURE_CHANGE_THRESHOLD = 0.01f;
    public static final int PRESSURE_CUMULATIVE_CHANGE = 8;
    public static final int PRESSURE_DERIVATIVE = 3;
    public static final int PRESSURE_RANGE_1S = 1;
    public static final int PRESSURE_RAW = 12;
    public static final int PRESSURE_SLOPE_1S = 2;
    public static final int PRESSURE_STD_1S = 0;
    public static final int PRESSURE_STD_5S = 11;
    public static final int PRESSURE_TREND_5S = 9;
    public static final int PRESSURE_TREND_STRENGTH = 10;
    private static final float SLOPE_SCALING_FACTOR = 10.0f;
    private static final long SLOT_DURATION_US = 1000000;
    private static final float TREND_MAJORITY_THRESHOLD = 0.6f;
    private Float firstMedian;
    private float lastMedian;
    private BarometerDataPackage lastReading;
    private long currentSecond = Long.MIN_VALUE;
    private final List<Float> currentSecondReadings = new ArrayList();
    private final SensorRingBuffer ring = new SensorRingBuffer(276, 1000000, 13);

    /* JADX INFO: compiled from: RAPIDBarometerPreprocessor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u001b\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDBarometerPreprocessorState$Companion;", "", "<init>", "()V", "PRESSURE_STD_1S", "", "PRESSURE_RANGE_1S", "PRESSURE_SLOPE_1S", "PRESSURE_DERIVATIVE", "PRESSURE_ACCELERATION", "PRESSURE_CHANGE_3S", "PRESSURE_CHANGE_10S", "PRESSURE_CHANGE_30S", "PRESSURE_CUMULATIVE_CHANGE", "PRESSURE_TREND_5S", "PRESSURE_TREND_STRENGTH", "PRESSURE_STD_5S", "PRESSURE_RAW", "BUFFER", "NUM_FEATURES", "PRESSURE_CHANGE_THRESHOLD", "", "TREND_MAJORITY_THRESHOLD", "SLOPE_SCALING_FACTOR", "SLOT_DURATION_US", "", "MAX_READINGS_PER_SECOND", "linearSlope", "values", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float linearSlope(List<Float> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            int size = values.size();
            if (size < 2) {
                return 0.0f;
            }
            float f2 = (size - 1) / 2.0f;
            float fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(values);
            float f3 = 0.0f;
            float fFloatValue = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                float f4 = i2 - f2;
                fFloatValue += (values.get(i2).floatValue() - fAverageOfFloat) * f4;
                f3 += f4 * f4;
            }
            if (f3 == 0.0f) {
                return 0.0f;
            }
            float f5 = fFloatValue / f3;
            if (Float.isNaN(f5) || Float.isInfinite(f5)) {
                return 0.0f;
            }
            return f5;
        }
    }

    private final void buildFeatures(float[] features) {
        List<Float> list = this.currentSecondReadings;
        if (list.isEmpty()) {
            fillGapSecond(features, this.currentSecond);
            return;
        }
        List<Float> list2 = list;
        List listSorted = CollectionsKt___CollectionsKt.sorted(list2);
        MLUtils mLUtils = MLUtils.INSTANCE;
        float fMedian$default = MLUtils.median$default(mLUtils, list, false, 2, null);
        float fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(list2);
        if (list.size() > 1) {
            features[0] = MLUtils.std$default(mLUtils, list, fAverageOfFloat, 0, 4, (Object) null);
            features[1] = ((Number) CollectionsKt___CollectionsKt.last(listSorted)).floatValue() - ((Number) CollectionsKt___CollectionsKt.first(listSorted)).floatValue();
            features[2] = INSTANCE.linearSlope(list) * 10.0f;
        }
        features[12] = fMedian$default;
        this.lastMedian = fMedian$default;
        Float fValueOf = this.firstMedian;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(fMedian$default);
        }
        this.firstMedian = fValueOf;
        computeLookbackFeatures(features, this.currentSecond);
    }

    private final void computeLookbackFeatures(float[] features, long referenceSecond) {
        Float fMedianNSecondsAgo = medianNSecondsAgo(1, referenceSecond);
        if (fMedianNSecondsAgo != null) {
            float fFloatValue = fMedianNSecondsAgo.floatValue();
            features[3] = this.lastMedian - fFloatValue;
            Float fMedianNSecondsAgo2 = medianNSecondsAgo(2, referenceSecond);
            if (fMedianNSecondsAgo2 != null) {
                features[4] = (this.lastMedian - (2 * fFloatValue)) + fMedianNSecondsAgo2.floatValue();
            }
        }
        Float fMedianNSecondsAgo3 = medianNSecondsAgo(3, referenceSecond);
        if (fMedianNSecondsAgo3 != null) {
            features[5] = this.lastMedian - fMedianNSecondsAgo3.floatValue();
        }
        Float fMedianNSecondsAgo4 = medianNSecondsAgo(10, referenceSecond);
        if (fMedianNSecondsAgo4 != null) {
            features[6] = this.lastMedian - fMedianNSecondsAgo4.floatValue();
        }
        Float fMedianNSecondsAgo5 = medianNSecondsAgo(30, referenceSecond);
        if (fMedianNSecondsAgo5 != null) {
            features[7] = this.lastMedian - fMedianNSecondsAgo5.floatValue();
        }
        Float f2 = this.firstMedian;
        if (f2 != null) {
            features[8] = this.lastMedian - f2.floatValue();
        }
        setTrendFeatures(features, referenceSecond);
        setStd5s(features, referenceSecond);
    }

    private final void fillGapSecond(float[] features, long second) {
        features[12] = this.lastMedian;
        computeLookbackFeatures(features, second);
        MLUtils.INSTANCE.sanitize(features);
    }

    private final Float medianNSecondsAgo(int n2, long referenceSecond) {
        float[] atTimestampSecOrNull = this.ring.getAtTimestampSecOrNull(referenceSecond - ((long) n2));
        if (atTimestampSecOrNull != null) {
            return Float.valueOf(atTimestampSecOrNull[12]);
        }
        return null;
    }

    private final void setStd5s(float[] features, long referenceSecond) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, Math.min(5, this.ring.getCount()));
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Float fMedianNSecondsAgo = medianNSecondsAgo(((IntIterator) it).nextInt(), referenceSecond);
            if (fMedianNSecondsAgo != null) {
                arrayList.add(fMedianNSecondsAgo);
            }
        }
        List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
        if (listReversed.size() < 2) {
            return;
        }
        features[11] = MLUtils.std$default(MLUtils.INSTANCE, listReversed, 0.0f, 0, 6, (Object) null);
    }

    private final void setTrendFeatures(float[] features, long referenceSecond) {
        float f2;
        int i2 = 0;
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, Math.min(5, this.ring.getCount()));
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Float fMedianNSecondsAgo = medianNSecondsAgo(((IntIterator) it).nextInt(), referenceSecond);
            if (fMedianNSecondsAgo != null) {
                arrayList.add(fMedianNSecondsAgo);
            }
        }
        List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
        if (listReversed.size() < 2) {
            return;
        }
        int size = listReversed.size() - 1;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int i5 = i2 + 1;
            float fFloatValue = ((Number) listReversed.get(i5)).floatValue() - ((Number) listReversed.get(i2)).floatValue();
            if (fFloatValue > 0.01f) {
                i3++;
            } else if (fFloatValue < -0.01f) {
                i4++;
            }
            i2 = i5;
        }
        float size2 = listReversed.size() - 1;
        float f3 = i3 / size2;
        float f4 = i4 / size2;
        if (f3 > 0.6f) {
            f2 = 1.0f;
        } else {
            f2 = f4 > 0.6f ? -1.0f : 0.0f;
        }
        features[9] = f2;
        if (f3 <= 0.6f) {
            f3 = f4 > 0.6f ? f4 : 1.0f - ((i3 + i4) / size2);
        }
        features[10] = f3;
    }

    public final void addReading(BarometerDataPackage data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.currentSecondReadings.size() >= 100) {
            return;
        }
        BarometerDataPackage barometerDataPackage = this.lastReading;
        if (barometerDataPackage != null && data.getTimestamp() == barometerDataPackage.getTimestamp()) {
            float pressure = data.getPressure();
            BarometerDataPackage barometerDataPackage2 = this.lastReading;
            if (Intrinsics.areEqual(pressure, barometerDataPackage2 != null ? Float.valueOf(barometerDataPackage2.getPressure()) : null)) {
                return;
            }
        }
        this.currentSecondReadings.add(Float.valueOf(data.getPressure()));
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

    public final void copyFrom(RAPIDBarometerPreprocessorState barometerState) {
        Intrinsics.checkNotNullParameter(barometerState, "barometerState");
        this.currentSecond = barometerState.currentSecond;
        this.currentSecondReadings.clear();
        this.currentSecondReadings.addAll(barometerState.currentSecondReadings);
        this.firstMedian = barometerState.firstMedian;
        this.lastMedian = barometerState.lastMedian;
        this.lastReading = barometerState.lastReading;
        this.ring.copyFrom(barometerState.ring);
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
