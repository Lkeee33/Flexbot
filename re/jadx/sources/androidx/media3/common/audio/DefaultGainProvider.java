package androidx.media3.common.audio;

import android.util.Pair;
import androidx.annotation.IntRange;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.ExifAttribute$$ExternalSyntheticOutline0;
import androidx.media3.common.C;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Range;
import com.google.common.collect.TreeRangeMap;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final TreeRangeMap<Long, Function<Pair<Long, Integer>, Float>> gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new DefaultGainProvider$$ExternalSyntheticLambda0();
    public static final FadeProvider FADE_OUT_LINEAR = new Exif$$ExternalSyntheticOutline0();
    public static final FadeProvider FADE_IN_EQUAL_POWER = new ExifAttribute$$ExternalSyntheticOutline0();
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new DefaultGainProvider$$ExternalSyntheticLambda3();

    public static final class Builder {
        private final float defaultGain;
        private final TreeRangeMap<Long, Function<Pair<Long, Integer>, Float>> gainMap;

        public Builder(float f2) {
            TreeRangeMap<Long, Function<Pair<Long, Integer>, Float>> treeRangeMapCreate = TreeRangeMap.create();
            this.gainMap = treeRangeMapCreate;
            this.defaultGain = f2;
            treeRangeMapCreate.put(Range.all(), new DefaultGainProvider$Builder$$ExternalSyntheticLambda0());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$addFadeAt$1(long j2, FadeProvider fadeProvider, long j3, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j2, iIntValue), Util.durationUsToSampleCount(j3, iIntValue)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$new$0(Pair pair) {
            return Float.valueOf(-3.4028235E38f);
        }

        public Builder addFadeAt(@IntRange(from = 0) final long j2, @IntRange(from = 1) final long j3, final FadeProvider fadeProvider) {
            Preconditions.checkArgument(j2 >= 0);
            Preconditions.checkArgument(j3 > 1);
            this.gainMap.put(Range.closedOpen(Long.valueOf(j2), Long.valueOf(j2 + j3)), new Function() { // from class: androidx.media3.common.audio.DefaultGainProvider$Builder$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.lambda$addFadeAt$1(j2, fadeProvider, j3, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }
    }

    public interface FadeProvider {
        float getGainFactorAt(@IntRange(from = 0) long j2, @IntRange(from = 1) long j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DefaultGainProvider(TreeRangeMap<Long, Function<Pair<Long, Integer>, Float>> treeRangeMap, float f2) {
        TreeRangeMap<Long, Function<Pair<Long, Integer>, Float>> treeRangeMapCreate = TreeRangeMap.create();
        this.gainMap = treeRangeMapCreate;
        treeRangeMapCreate.getClass();
        for (Map.Entry entry : ((Maps.IteratorBasedAbstractMap) treeRangeMap.asMapOfRanges()).entrySet()) {
            treeRangeMapCreate.put((Range) entry.getKey(), entry.getValue());
        }
        this.defaultGain = f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$0(long j2, long j3) {
        return j2 / j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$1(long j2, long j3) {
        return (j3 - j2) / j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$2(long j2, long j3) {
        return (float) Math.sin((j2 * 1.5707963267948966d) / j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$3(long j2, long j3) {
        return (float) Math.cos((j2 * 1.5707963267948966d) / j3);
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(@IntRange(from = 0) long j2, @IntRange(from = 1) int i2) {
        Preconditions.checkState(i2 > 0);
        Preconditions.checkArgument(j2 >= 0);
        Map.Entry entry = this.gainMap.getEntry(Long.valueOf(Util.sampleCountToDurationUs(j2, i2)));
        float fFloatValue = ((Float) ((Function) Preconditions.checkNotNull((Function) (entry == null ? null : entry.getValue()))).apply(Pair.create(Long.valueOf(j2), Integer.valueOf(i2)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(@IntRange(from = 0) long j2, @IntRange(from = 1) int i2) {
        Preconditions.checkState(i2 > 0);
        Preconditions.checkArgument(j2 >= 0);
        Map.Entry entry = (Map.Entry) Preconditions.checkNotNull(this.gainMap.getEntry(Long.valueOf(Util.sampleCountToDurationUs(j2, i2))));
        float fFloatValue = ((Float) ((Function) entry.getValue()).apply(Pair.create(Long.valueOf(j2), Integer.valueOf(i2)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j2 + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return C.TIME_UNSET;
        }
        if (((Range) entry.getKey()).hasUpperBound()) {
            return Util.durationUsToSampleCount(((Long) ((Range) entry.getKey()).upperBound.endpoint()).longValue(), i2);
        }
        return Long.MIN_VALUE;
    }
}
