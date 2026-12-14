package androidx.media3.common.audio;

import a.Z$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.common.base.Preconditions;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private static final float MINIMUM_SLOWDOWN_RATE = 0.99999f;
    private static final float MINIMUM_SPEEDUP_RATE = 1.00001f;
    private double accumulatedSpeedAdjustmentError;
    private final int channelCount;
    private final SonicImpl<?> impl;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private int outputFrameCount;
    private final float pitch;
    private int pitchFrameCount;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public final class SonicFloatImpl implements SonicImpl<float[]> {
        private final float[] downSampleBuffer;
        private float[] inputBuffer;
        private double maxDiff;
        private double minDiff;
        private float[] outputBuffer;
        private float[] pitchBuffer;
        private double prevMinDiff;

        public SonicFloatImpl() {
            this.downSampleBuffer = new float[Sonic.this.maxRequiredFrameCount];
            this.inputBuffer = new float[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
            this.outputBuffer = new float[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
            this.pitchBuffer = new float[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
        }

        private float[] ensureSpaceForAdditionalFrames(float[] fArr, int i2, int i3) {
            int length = fArr.length / Sonic.this.channelCount;
            return i2 + i3 <= length ? fArr : Arrays.copyOf(fArr, Exif$$ExternalSyntheticOutline0.m(length, 3, 2, i3) * Sonic.this.channelCount);
        }

        private int findPitchPeriodInRange(float[] fArr, int i2, int i3, int i4) {
            int i5 = Sonic.this.channelCount * i2;
            double d2 = 1.0d;
            int i6 = 0;
            double d3 = 0.0d;
            int i7 = 255;
            int i8 = i3;
            while (i8 <= i4) {
                double dAbs = 0.0d;
                for (int i9 = 0; i9 < i8; i9++) {
                    dAbs += (double) Math.abs(fArr[i5 + i9] - fArr[(i5 + i8) + i9]);
                }
                int i10 = i5;
                double d4 = i8;
                if (((double) i6) * dAbs < d2 * d4) {
                    i6 = i8;
                    d2 = dAbs;
                }
                if (((double) i7) * dAbs > d4 * d3) {
                    i7 = i8;
                    d3 = dAbs;
                }
                i8++;
                i5 = i10;
            }
            this.minDiff = d2 / ((double) i6);
            this.maxDiff = d3 / ((double) i7);
            return i6;
        }

        private float interpolate(float[] fArr, int i2, long j2, long j3) {
            float f2 = fArr[i2];
            float f3 = fArr[i2 + Sonic.this.channelCount];
            long j4 = ((long) Sonic.this.newRatePosition) * j2;
            long j5 = ((long) Sonic.this.oldRatePosition) * j3;
            long j6 = ((long) (Sonic.this.oldRatePosition + 1)) * j3;
            long j7 = j6 - j4;
            long j8 = j6 - j5;
            return (((j8 - j7) * f3) + (j7 * f2)) / j8;
        }

        private void overlapAdd(int i2, int i3, float[] fArr, int i4, float[] fArr2, int i5, float[] fArr3, int i6) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i4 * i3) + i7;
                int i9 = (i6 * i3) + i7;
                int i10 = (i5 * i3) + i7;
                for (int i11 = 0; i11 < i2; i11++) {
                    fArr[i8] = ((fArr3[i9] * i11) + (fArr2[i10] * (i2 - i11))) / i2;
                    i8 += i3;
                    i10 += i3;
                    i9 += i3;
                }
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int bytesPerSample() {
            return 4;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyBufferToInputBuffer(ByteBuffer byteBuffer, int i2) {
            byteBuffer.asFloatBuffer().get(this.inputBuffer, Sonic.this.inputFrameCount * Sonic.this.channelCount, i2 / bytesPerSample());
            byteBuffer.position(byteBuffer.position() + i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyOutputToByteBuffer(ByteBuffer byteBuffer, int i2) {
            byteBuffer.asFloatBuffer().put(this.outputBuffer, 0, Sonic.this.channelCount * i2);
            byteBuffer.position((i2 * bytesPerSample() * Sonic.this.channelCount) + byteBuffer.position());
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void downSampleInput(int i2, int i3) {
            int i4 = Sonic.this.maxRequiredFrameCount / i3;
            int i5 = Sonic.this.channelCount * i3;
            int i6 = i2 * Sonic.this.channelCount;
            for (int i7 = 0; i7 < i4; i7++) {
                double d2 = 0.0d;
                for (int i8 = 0; i8 < i5; i8++) {
                    d2 += (double) this.inputBuffer[Z$$ExternalSyntheticOutline0.m$1(i7, i5, i6, i8)];
                }
                this.downSampleBuffer[i7] = (float) (d2 / ((double) i5));
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInInputBuffer(int i2) {
            this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, Sonic.this.inputFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInOutputBuffer(int i2) {
            this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, Sonic.this.outputFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInPitchBuffer(int i2) {
            this.pitchBuffer = ensureSpaceForAdditionalFrames(this.pitchBuffer, Sonic.this.pitchFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithDownsampleBuffer(int i2, int i3, int i4) {
            return findPitchPeriodInRange(this.downSampleBuffer, i2, i3, i4);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithInputBuffer(int i2, int i3, int i4) {
            return findPitchPeriodInRange(this.inputBuffer, i2, i3, i4);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void flush() {
            this.prevMinDiff = 0.0d;
            this.minDiff = 0.0d;
            this.maxDiff = 0.0d;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public float[] getInputBuffer() {
            return this.inputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public float[] getOutputBuffer() {
            return this.outputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public float[] getPitchBuffer() {
            return this.pitchBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void interpolateFrame(int i2, long j2, long j3) {
            int i3 = 0;
            while (i3 < Sonic.this.channelCount) {
                SonicFloatImpl sonicFloatImpl = this;
                this.outputBuffer[(Sonic.this.outputFrameCount * Sonic.this.channelCount) + i3] = sonicFloatImpl.interpolate(this.pitchBuffer, (Sonic.this.channelCount * i2) + i3, j2, j3);
                i3++;
                this = sonicFloatImpl;
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public boolean isPreviousPeriodBetter() {
            if (this.minDiff == 0.0d || Sonic.this.prevPeriod == 0) {
                return false;
            }
            double d2 = this.maxDiff;
            double d3 = this.minDiff;
            return d2 <= d3 * 3.0d && d3 * 2.0d > this.prevMinDiff * 3.0d;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void overlapAdd(int i2, int i3, int i4, int i5, int i6) {
            float[] fArr = this.outputBuffer;
            float[] fArr2 = this.inputBuffer;
            overlapAdd(i2, i3, fArr, i4, fArr2, i5, fArr2, i6);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void updatePreviousMinDiff() {
            this.prevMinDiff = this.minDiff;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void zeroInputBuffer(int i2, int i3) {
            for (int i4 = 0; i4 < Sonic.this.channelCount * i3; i4++) {
                this.inputBuffer[i2 + i4] = 0.0f;
            }
        }
    }

    public interface SonicImpl<T> {
        int bytesPerSample();

        void copyBufferToInputBuffer(ByteBuffer byteBuffer, int i2);

        void copyOutputToByteBuffer(ByteBuffer byteBuffer, int i2);

        void downSampleInput(int i2, int i3);

        void ensureAdditionalFramesInInputBuffer(int i2);

        void ensureAdditionalFramesInOutputBuffer(int i2);

        void ensureAdditionalFramesInPitchBuffer(int i2);

        int findPitchPeriodInRangeWithDownsampleBuffer(int i2, int i3, int i4);

        int findPitchPeriodInRangeWithInputBuffer(int i2, int i3, int i4);

        void flush();

        T getInputBuffer();

        T getOutputBuffer();

        T getPitchBuffer();

        void interpolateFrame(int i2, long j2, long j3);

        boolean isPreviousPeriodBetter();

        void overlapAdd(int i2, int i3, int i4, int i5, int i6);

        void updatePreviousMinDiff();

        void zeroInputBuffer(int i2, int i3);
    }

    public final class SonicShortImpl implements SonicImpl<short[]> {
        private final short[] downSampleBuffer;
        private short[] inputBuffer;
        private int maxDiff;
        private int minDiff;
        private short[] outputBuffer;
        private short[] pitchBuffer;
        private int prevMinDiff;

        public SonicShortImpl() {
            this.downSampleBuffer = new short[Sonic.this.maxRequiredFrameCount];
            this.inputBuffer = new short[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
            this.outputBuffer = new short[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
            this.pitchBuffer = new short[Sonic.this.maxRequiredFrameCount * Sonic.this.channelCount];
        }

        private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i2, int i3) {
            int length = sArr.length / Sonic.this.channelCount;
            return i2 + i3 <= length ? sArr : Arrays.copyOf(sArr, Exif$$ExternalSyntheticOutline0.m(length, 3, 2, i3) * Sonic.this.channelCount);
        }

        private int findPitchPeriodInRange(short[] sArr, int i2, int i3, int i4) {
            int i5 = i2 * Sonic.this.channelCount;
            int i6 = 255;
            int i7 = 1;
            int i8 = 0;
            int i9 = 0;
            while (i3 <= i4) {
                int iAbs = 0;
                for (int i10 = 0; i10 < i3; i10++) {
                    iAbs += Math.abs(sArr[i5 + i10] - sArr[(i5 + i3) + i10]);
                }
                if (iAbs * i8 < i7 * i3) {
                    i8 = i3;
                    i7 = iAbs;
                }
                if (iAbs * i6 > i9 * i3) {
                    i6 = i3;
                    i9 = iAbs;
                }
                i3++;
            }
            this.minDiff = i7 / i8;
            this.maxDiff = i9 / i6;
            return i8;
        }

        private short interpolate(short[] sArr, int i2, long j2, long j3) {
            short s2 = sArr[i2];
            short s3 = sArr[i2 + Sonic.this.channelCount];
            long j4 = ((long) Sonic.this.newRatePosition) * j2;
            long j5 = ((long) Sonic.this.oldRatePosition) * j3;
            long j6 = ((long) (Sonic.this.oldRatePosition + 1)) * j3;
            long j7 = j6 - j4;
            long j8 = j6 - j5;
            return (short) ((((j8 - j7) * ((long) s3)) + (((long) s2) * j7)) / j8);
        }

        private void overlapAdd(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i4 * i3) + i7;
                int i9 = (i6 * i3) + i7;
                int i10 = (i5 * i3) + i7;
                for (int i11 = 0; i11 < i2; i11++) {
                    sArr[i8] = (short) (((sArr3[i9] * i11) + ((i2 - i11) * sArr2[i10])) / i2);
                    i8 += i3;
                    i10 += i3;
                    i9 += i3;
                }
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int bytesPerSample() {
            return 2;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyBufferToInputBuffer(ByteBuffer byteBuffer, int i2) {
            byteBuffer.asShortBuffer().get(this.inputBuffer, Sonic.this.inputFrameCount * Sonic.this.channelCount, i2 / 2);
            byteBuffer.position(byteBuffer.position() + i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void copyOutputToByteBuffer(ByteBuffer byteBuffer, int i2) {
            byteBuffer.asShortBuffer().put(this.outputBuffer, 0, Sonic.this.channelCount * i2);
            byteBuffer.position((i2 * bytesPerSample() * Sonic.this.channelCount) + byteBuffer.position());
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void downSampleInput(int i2, int i3) {
            short[] sArr = this.inputBuffer;
            int i4 = Sonic.this.maxRequiredFrameCount / i3;
            int i5 = Sonic.this.channelCount * i3;
            int i6 = i2 * Sonic.this.channelCount;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = 0;
                for (int i9 = 0; i9 < i5; i9++) {
                    i8 += sArr[Z$$ExternalSyntheticOutline0.m$1(i7, i5, i6, i9)];
                }
                this.downSampleBuffer[i7] = (short) (i8 / i5);
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInInputBuffer(int i2) {
            this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, Sonic.this.inputFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInOutputBuffer(int i2) {
            this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, Sonic.this.outputFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void ensureAdditionalFramesInPitchBuffer(int i2) {
            this.pitchBuffer = ensureSpaceForAdditionalFrames(this.pitchBuffer, Sonic.this.pitchFrameCount, i2);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithDownsampleBuffer(int i2, int i3, int i4) {
            return findPitchPeriodInRange(this.downSampleBuffer, i2, i3, i4);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public int findPitchPeriodInRangeWithInputBuffer(int i2, int i3, int i4) {
            return findPitchPeriodInRange(this.inputBuffer, i2, i3, i4);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void flush() {
            this.prevMinDiff = 0;
            this.minDiff = 0;
            this.maxDiff = 0;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public short[] getInputBuffer() {
            return this.inputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public short[] getOutputBuffer() {
            return this.outputBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public short[] getPitchBuffer() {
            return this.pitchBuffer;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void interpolateFrame(int i2, long j2, long j3) {
            int i3 = 0;
            while (i3 < Sonic.this.channelCount) {
                SonicShortImpl sonicShortImpl = this;
                this.outputBuffer[(Sonic.this.outputFrameCount * Sonic.this.channelCount) + i3] = sonicShortImpl.interpolate(this.pitchBuffer, (Sonic.this.channelCount * i2) + i3, j2, j3);
                i3++;
                this = sonicShortImpl;
            }
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public boolean isPreviousPeriodBetter() {
            if (this.minDiff == 0 || Sonic.this.prevPeriod == 0) {
                return false;
            }
            int i2 = this.maxDiff;
            int i3 = this.minDiff;
            return i2 <= i3 * 3 && i3 * 2 > this.prevMinDiff * 3;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void overlapAdd(int i2, int i3, int i4, int i5, int i6) {
            short[] sArr = this.outputBuffer;
            short[] sArr2 = this.inputBuffer;
            overlapAdd(i2, i3, sArr, i4, sArr2, i5, sArr2, i6);
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void updatePreviousMinDiff() {
            this.prevMinDiff = this.minDiff;
        }

        @Override // androidx.media3.common.audio.Sonic.SonicImpl
        public void zeroInputBuffer(int i2, int i3) {
            for (int i4 = 0; i4 < Sonic.this.channelCount * i3; i4++) {
                this.inputBuffer[i2 + i4] = 0;
            }
        }
    }

    public Sonic(int i2, int i3, float f2, float f3, int i4, boolean z2) {
        this.inputSampleRateHz = i2;
        this.channelCount = i3;
        this.speed = f2;
        this.pitch = f3;
        this.rate = i2 / i4;
        this.minPeriod = i2 / 400;
        int i5 = i2 / 65;
        this.maxPeriod = i5;
        this.maxRequiredFrameCount = i5 * 2;
        this.impl = z2 ? new SonicFloatImpl() : new SonicShortImpl();
    }

    private void adjustRate(float f2, int i2) {
        int i3;
        int i4;
        if (this.outputFrameCount == i2) {
            return;
        }
        int i5 = this.inputSampleRateHz;
        long j2 = (long) (i5 / f2);
        long j3 = i5;
        while (j2 != 0 && j3 != 0 && j2 % 2 == 0 && j3 % 2 == 0) {
            j2 /= 2;
            j3 /= 2;
        }
        moveNewSamplesToPitchBuffer(i2);
        int i6 = 0;
        while (true) {
            int i7 = this.pitchFrameCount;
            if (i6 >= i7 - 1) {
                removePitchFrames(i7 - 1);
                return;
            }
            while (true) {
                i3 = this.oldRatePosition;
                long j4 = ((long) (i3 + 1)) * j2;
                i4 = this.newRatePosition;
                if (j4 <= ((long) i4) * j3) {
                    break;
                }
                this.impl.ensureAdditionalFramesInOutputBuffer(1);
                this.impl.interpolateFrame(i6, j3, j2);
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            int i8 = i3 + 1;
            this.oldRatePosition = i8;
            if (i8 == j3) {
                this.oldRatePosition = 0;
                Preconditions.checkState(((long) i4) == j2);
                this.newRatePosition = 0;
            }
            i6++;
        }
    }

    public static long calculateAccumulatedTruncationErrorForResampling(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 20, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(bigDecimal3, 20, roundingMode);
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        return bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
    }

    private void changeSpeed(double d2) {
        int iInsertPitchPeriod;
        int i2 = this.inputFrameCount;
        if (i2 < this.maxRequiredFrameCount) {
            return;
        }
        int iSkipPitchPeriod = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iInsertPitchPeriod = copyInputToOutput(iSkipPitchPeriod);
            } else {
                int iFindPitchPeriod = findPitchPeriod(iSkipPitchPeriod);
                if (d2 > 1.0d) {
                    iSkipPitchPeriod = iFindPitchPeriod + skipPitchPeriod(iSkipPitchPeriod, d2, iFindPitchPeriod) + iSkipPitchPeriod;
                } else {
                    iInsertPitchPeriod = insertPitchPeriod(iSkipPitchPeriod, d2, iFindPitchPeriod);
                }
            }
            iSkipPitchPeriod += iInsertPitchPeriod;
        } while (this.maxRequiredFrameCount + iSkipPitchPeriod <= i2);
        removeProcessedInputFrames(iSkipPitchPeriod);
    }

    private int copyInputToOutput(int i2) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(i2, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(int i2, int i3) {
        this.impl.ensureAdditionalFramesInOutputBuffer(i3);
        Object inputBuffer = this.impl.getInputBuffer();
        int i4 = i2 * this.channelCount;
        Object outputBuffer = this.impl.getOutputBuffer();
        int i5 = this.outputFrameCount;
        int i6 = this.channelCount;
        System.arraycopy(inputBuffer, i4, outputBuffer, i5 * i6, i6 * i3);
        this.outputFrameCount += i3;
    }

    private int findPitchPeriod(int i2) {
        int iFindPitchPeriodInRangeWithDownsampleBuffer;
        int i3 = this.inputSampleRateHz;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.channelCount == 1 && i4 == 1) {
            iFindPitchPeriodInRangeWithDownsampleBuffer = this.impl.findPitchPeriodInRangeWithInputBuffer(i2, this.minPeriod, this.maxPeriod);
        } else {
            this.impl.downSampleInput(i2, i4);
            int iFindPitchPeriodInRangeWithDownsampleBuffer2 = this.impl.findPitchPeriodInRangeWithDownsampleBuffer(0, this.minPeriod / i4, this.maxPeriod / i4);
            if (i4 != 1) {
                int i5 = iFindPitchPeriodInRangeWithDownsampleBuffer2 * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.minPeriod;
                if (i7 < i9) {
                    i7 = i9;
                }
                int i10 = this.maxPeriod;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRangeWithDownsampleBuffer = this.impl.findPitchPeriodInRangeWithInputBuffer(i2, i7, i8);
                } else {
                    this.impl.downSampleInput(i2, 1);
                    iFindPitchPeriodInRangeWithDownsampleBuffer = this.impl.findPitchPeriodInRangeWithDownsampleBuffer(0, i7, i8);
                }
            } else {
                iFindPitchPeriodInRangeWithDownsampleBuffer = iFindPitchPeriodInRangeWithDownsampleBuffer2;
            }
        }
        int i11 = this.impl.isPreviousPeriodBetter() ? this.prevPeriod : iFindPitchPeriodInRangeWithDownsampleBuffer;
        this.impl.updatePreviousMinDiff();
        this.prevPeriod = iFindPitchPeriodInRangeWithDownsampleBuffer;
        return i11;
    }

    public static long getExpectedFrameCountAfterProcessorApplied(int i2, int i3, float f2, float f3, long j2) {
        float f4 = (i2 / i3) * f3;
        double d2 = f2 / f3;
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f4));
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j2);
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d2), RoundingMode.HALF_EVEN);
        }
        return f4 == 1.0f ? bigDecimalValueOf.longValueExact() : bigDecimalValueOf.divide(bigDecimal, RoundingMode.HALF_EVEN).longValueExact() - calculateAccumulatedTruncationErrorForResampling(bigDecimalValueOf, BigDecimal.valueOf(i2), bigDecimal);
    }

    public static long getExpectedInputFrameCountForOutputFrameCount(int i2, int i3, float f2, float f3, long j2) {
        long frameCountBeforeResamplingForOutputCount = getFrameCountBeforeResamplingForOutputCount(BigDecimal.valueOf(i2), new BigDecimal(String.valueOf((i2 / i3) * f3)), BigDecimal.valueOf(j2));
        double d2 = f2 / f3;
        return (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) ? BigDecimal.valueOf(frameCountBeforeResamplingForOutputCount).multiply(BigDecimal.valueOf(d2)).setScale(0, RoundingMode.FLOOR).longValueExact() : frameCountBeforeResamplingForOutputCount;
    }

    private static long getFrameCountBeforeResamplingForOutputCount(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        return bigDecimal.multiply(bigDecimal3).divide(bigDecimal.divide(bigDecimal2, 0, roundingMode), 0, roundingMode).longValueExact();
    }

    private int insertPitchPeriod(int i2, double d2, int i3) {
        int iRound;
        if (d2 < 0.5d) {
            double d3 = ((((double) i3) * d2) / (1.0d - d2)) + this.accumulatedSpeedAdjustmentError;
            iRound = (int) Math.round(d3);
            this.accumulatedSpeedAdjustmentError = d3 - ((double) iRound);
        } else {
            double d4 = ((((2.0d * d2) - 1.0d) * ((double) i3)) / (1.0d - d2)) + this.accumulatedSpeedAdjustmentError;
            int iRound2 = (int) Math.round(d4);
            this.remainingInputToCopyFrameCount = iRound2;
            this.accumulatedSpeedAdjustmentError = d4 - ((double) iRound2);
            iRound = i3;
        }
        int i4 = i3 + iRound;
        this.impl.ensureAdditionalFramesInOutputBuffer(i4);
        Object inputBuffer = this.impl.getInputBuffer();
        int i5 = this.channelCount * i2;
        Object outputBuffer = this.impl.getOutputBuffer();
        int i6 = this.outputFrameCount;
        int i7 = this.channelCount;
        System.arraycopy(inputBuffer, i5, outputBuffer, i6 * i7, i7 * i3);
        this.impl.overlapAdd(iRound, this.channelCount, this.outputFrameCount + i3, i2 + i3, i2);
        this.outputFrameCount += i4;
        return iRound;
    }

    private void moveNewSamplesToPitchBuffer(int i2) {
        int i3 = this.outputFrameCount - i2;
        this.impl.ensureAdditionalFramesInPitchBuffer(i3);
        Object outputBuffer = this.impl.getOutputBuffer();
        int i4 = this.channelCount * i2;
        Object pitchBuffer = this.impl.getPitchBuffer();
        int i5 = this.pitchFrameCount;
        int i6 = this.channelCount;
        System.arraycopy(outputBuffer, i4, pitchBuffer, i5 * i6, i6 * i3);
        this.outputFrameCount = i2;
        this.pitchFrameCount += i3;
    }

    private void processStreamInput() {
        int i2 = this.outputFrameCount;
        float f2 = this.speed;
        float f3 = this.pitch;
        double d2 = f2 / f3;
        float f4 = this.rate * f3;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            changeSpeed(d2);
        } else {
            copyToOutput(0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f4 != 1.0f) {
            adjustRate(f4, i2);
        }
    }

    private void removePitchFrames(int i2) {
        if (i2 == 0) {
            return;
        }
        System.arraycopy(this.impl.getPitchBuffer(), this.channelCount * i2, this.impl.getPitchBuffer(), 0, (this.pitchFrameCount - i2) * this.channelCount);
        this.pitchFrameCount -= i2;
    }

    private void removeProcessedInputFrames(int i2) {
        int i3 = this.inputFrameCount - i2;
        System.arraycopy(this.impl.getInputBuffer(), i2 * this.channelCount, this.impl.getInputBuffer(), 0, this.channelCount * i3);
        this.inputFrameCount = i3;
    }

    private int skipPitchPeriod(int i2, double d2, int i3) {
        int i4;
        if (d2 >= 2.0d) {
            double d3 = (((double) i3) / (d2 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
            int iRound = (int) Math.round(d3);
            this.accumulatedSpeedAdjustmentError = d3 - ((double) iRound);
            i4 = iRound;
        } else {
            double d4 = (((2.0d - d2) * ((double) i3)) / (d2 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
            int iRound2 = (int) Math.round(d4);
            this.remainingInputToCopyFrameCount = iRound2;
            this.accumulatedSpeedAdjustmentError = d4 - ((double) iRound2);
            i4 = i3;
        }
        this.impl.ensureAdditionalFramesInOutputBuffer(i4);
        this.impl.overlapAdd(i4, this.channelCount, this.outputFrameCount, i2, i2 + i3);
        this.outputFrameCount += i4;
        return i4;
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.accumulatedSpeedAdjustmentError = 0.0d;
        this.impl.flush();
    }

    public void getOutput(ByteBuffer byteBuffer) {
        Preconditions.checkState(this.outputFrameCount >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.channelCount * this.impl.bytesPerSample()), this.outputFrameCount);
        this.impl.copyOutputToByteBuffer(byteBuffer, iMin);
        this.outputFrameCount -= iMin;
        System.arraycopy(this.impl.getOutputBuffer(), iMin * this.channelCount, this.impl.getOutputBuffer(), 0, this.outputFrameCount * this.channelCount);
    }

    public int getOutputSize() {
        Preconditions.checkState(this.outputFrameCount >= 0);
        return this.outputFrameCount * this.channelCount * this.impl.bytesPerSample();
    }

    public int getPendingInputBytes() {
        return this.inputFrameCount * this.channelCount * this.impl.bytesPerSample();
    }

    public void queueEndOfStream() {
        int i2 = this.inputFrameCount;
        float f2 = this.speed;
        float f3 = this.pitch;
        double d2 = f2 / f3;
        double d3 = this.rate * f3;
        int i3 = this.remainingInputToCopyFrameCount;
        int i4 = this.outputFrameCount + ((int) ((((((((double) (i2 - i3)) / d2) + ((double) i3)) + this.accumulatedSpeedAdjustmentError) + ((double) this.pitchFrameCount)) / d3) + 0.5d));
        this.accumulatedSpeedAdjustmentError = 0.0d;
        this.impl.ensureAdditionalFramesInInputBuffer((this.maxRequiredFrameCount * 2) + i2);
        this.impl.zeroInputBuffer(i2 * this.channelCount, this.maxRequiredFrameCount * 2);
        this.inputFrameCount = (this.maxRequiredFrameCount * 2) + this.inputFrameCount;
        processStreamInput();
        if (this.outputFrameCount > i4) {
            this.outputFrameCount = Math.max(i4, 0);
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iBytesPerSample = iRemaining / (this.channelCount * this.impl.bytesPerSample());
        this.impl.ensureAdditionalFramesInInputBuffer(iBytesPerSample);
        this.impl.copyBufferToInputBuffer(byteBuffer, iRemaining);
        this.inputFrameCount += iBytesPerSample;
        processStreamInput();
    }
}
