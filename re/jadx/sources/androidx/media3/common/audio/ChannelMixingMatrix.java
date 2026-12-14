package androidx.media3.common.audio;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class ChannelMixingMatrix {
    private final float[] coefficients;
    private final int inputChannelCount;
    private final boolean isDiagonal;
    private final boolean isIdentity;
    private final boolean isZero;
    private final int outputChannelCount;

    public ChannelMixingMatrix(int i2, int i3, float[] fArr) {
        boolean z2 = false;
        Preconditions.checkArgument(i2 > 0, "Input channel count must be positive.");
        Preconditions.checkArgument(i3 > 0, "Output channel count must be positive.");
        Preconditions.checkArgument(fArr.length == i2 * i3, "Coefficient array length is invalid.");
        this.inputChannelCount = i2;
        this.outputChannelCount = i3;
        this.coefficients = checkCoefficientsValid(fArr);
        int i4 = 0;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        while (i4 < i2) {
            int i5 = 0;
            while (i5 < i3) {
                float mixingCoefficient = getMixingCoefficient(i4, i5);
                boolean z6 = i4 == i5;
                if (mixingCoefficient != 1.0f && z6) {
                    z5 = false;
                }
                if (mixingCoefficient != 0.0f) {
                    z3 = false;
                    if (!z6) {
                        z4 = false;
                    }
                }
                i5++;
            }
            i4++;
        }
        this.isZero = z3;
        boolean z7 = isSquare() && z4;
        this.isDiagonal = z7;
        if (z7 && z5) {
            z2 = true;
        }
        this.isIdentity = z2;
    }

    private static float[] checkCoefficientsValid(float[] fArr) {
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] < 0.0f) {
                throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Coefficient at index ", " is negative."));
            }
        }
        return fArr;
    }

    @Deprecated
    public static ChannelMixingMatrix create(@IntRange(from = 1, to = 2) int i2, @IntRange(from = 1, to = 2) int i3) {
        return createForConstantGain(i2, i3);
    }

    private static float[] createConstantGainMixingCoefficients(int i2, int i3) {
        if (i2 == i3) {
            return initializeIdentityMatrix(i3);
        }
        if (i2 == 1 && i3 == 2) {
            return new float[]{1.0f, 1.0f};
        }
        if (i2 == 2 && i3 == 1) {
            return new float[]{0.5f, 0.5f};
        }
        throw new UnsupportedOperationException(ExternalValue$$ExternalSyntheticOutline0.m("Default channel mixing coefficients for ", i2, "->", i3, " are not yet implemented."));
    }

    private static float[] createConstantPowerMixingCoefficients(int i2, int i3) {
        if (i3 == 1) {
            return getConstantPowerCoefficientsToMono(i2);
        }
        if (i3 == 2) {
            return getConstantPowerCoefficientsToStereo(i2);
        }
        if (i2 == i3) {
            return initializeIdentityMatrix(i3);
        }
        throw new UnsupportedOperationException(ExternalValue$$ExternalSyntheticOutline0.m("Default constant power channel mixing coefficients for ", i2, "->", i3, " are not implemented."));
    }

    public static ChannelMixingMatrix createForConstantGain(@IntRange(from = 1, to = 2) int i2, @IntRange(from = 1, to = 2) int i3) {
        return new ChannelMixingMatrix(i2, i3, createConstantGainMixingCoefficients(i2, i3));
    }

    public static ChannelMixingMatrix createForConstantPower(@IntRange(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i2, @IntRange(from = 1, to = 2) int i3) {
        return new ChannelMixingMatrix(i2, i3, createConstantPowerMixingCoefficients(i2, i3));
    }

    private static float[] getConstantPowerCoefficientsToMono(int i2) {
        switch (i2) {
            case 1:
                return new float[]{1.0f};
            case 2:
                return new float[]{0.7071f, 0.7071f};
            case 3:
                return new float[]{0.7071f, 0.7071f, 1.0f};
            case 4:
                return new float[]{0.7071f, 0.7071f, 0.5f, 0.5f};
            case 5:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.5f, 0.5f};
            case 6:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.7071f, 0.5f, 0.5f};
            default:
                throw new UnsupportedOperationException(Transition$$ExternalSyntheticLambda2.m(i2, "Default constant power channel mixing coefficients for ", "->1 are not implemented."));
        }
    }

    private static float[] getConstantPowerCoefficientsToStereo(int i2) {
        switch (i2) {
            case 1:
                return new float[]{0.7071f, 0.7071f};
            case 2:
                return new float[]{1.0f, 0.0f, 0.0f, 1.0f};
            case 3:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 1.0f, 0.7071f};
            case 4:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.0f, 0.7071f};
            case 5:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.0f, 0.7071f};
            case 6:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.5f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.5f, 0.0f, 0.7071f};
            default:
                throw new UnsupportedOperationException(Transition$$ExternalSyntheticLambda2.m(i2, "Default constant power channel mixing coefficients for ", "->2 are not implemented."));
        }
    }

    private static float[] initializeIdentityMatrix(int i2) {
        float[] fArr = new float[i2 * i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[(i2 * i3) + i3] = 1.0f;
        }
        return fArr;
    }

    public int getInputChannelCount() {
        return this.inputChannelCount;
    }

    public float getMixingCoefficient(int i2, int i3) {
        return this.coefficients[(i2 * this.outputChannelCount) + i3];
    }

    public int getOutputChannelCount() {
        return this.outputChannelCount;
    }

    public boolean isDiagonal() {
        return this.isDiagonal;
    }

    public boolean isIdentity() {
        return this.isIdentity;
    }

    public boolean isSquare() {
        return this.inputChannelCount == this.outputChannelCount;
    }

    public boolean isZero() {
        return this.isZero;
    }

    public ChannelMixingMatrix scaleBy(float f2) {
        float[] fArr = new float[this.coefficients.length];
        int i2 = 0;
        while (true) {
            float[] fArr2 = this.coefficients;
            if (i2 >= fArr2.length) {
                return new ChannelMixingMatrix(this.inputChannelCount, this.outputChannelCount, fArr);
            }
            fArr[i2] = fArr2[i2] * f2;
            i2++;
        }
    }
}
