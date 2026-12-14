package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: SpringSimulation.kt */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J'\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\u0005R$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0005¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/core/SpringSimulation;", "", "finalPosition", "", "<init>", "(F)V", "getFinalPosition", "()F", "setFinalPosition", "naturalFreq", "", "value", "stiffness", "getStiffness", "setStiffness", "dampingRatio", "getDampingRatio", "setDampingRatio", "getAcceleration", "lastDisplacement", "lastVelocity", "updateValues", "Landroidx/compose/animation/core/Motion;", "timeElapsed", "", "updateValues-IJZedt4$animation_core", "(FFJ)J", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpringSimulation {
    public static final int $stable = 8;
    private float finalPosition;
    private double naturalFreq = Math.sqrt(50.0d);
    private float dampingRatio = 1.0f;

    public SpringSimulation(float f2) {
        this.finalPosition = f2;
    }

    public final float getAcceleration(float lastDisplacement, float lastVelocity) {
        float f2 = lastDisplacement - this.finalPosition;
        double d2 = this.naturalFreq;
        return (float) (((-(d2 * d2)) * ((double) f2)) - (((d2 * 2.0d) * ((double) this.dampingRatio)) * ((double) lastVelocity)));
    }

    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float getFinalPosition() {
        return this.finalPosition;
    }

    public final float getStiffness() {
        double d2 = this.naturalFreq;
        return (float) (d2 * d2);
    }

    public final void setDampingRatio(float f2) {
        if (f2 < 0.0f) {
            PreconditionsKt.throwIllegalArgumentException("Damping ratio must be non-negative");
        }
        this.dampingRatio = f2;
    }

    public final void setFinalPosition(float f2) {
        this.finalPosition = f2;
    }

    public final void setStiffness(float f2) {
        if (getStiffness() <= 0.0f) {
            PreconditionsKt.throwIllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f2);
    }

    /* JADX INFO: renamed from: updateValues-IJZedt4$animation_core, reason: not valid java name */
    public final long m408updateValuesIJZedt4$animation_core(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dSin;
        double dCos;
        double dExp;
        double dExp2;
        float f2 = lastDisplacement - this.finalPosition;
        double d2 = timeElapsed / 1000.0d;
        float f3 = this.dampingRatio;
        double d3 = ((double) f3) * ((double) f3);
        double d4 = this.naturalFreq;
        double d5 = ((double) (-f3)) * d4;
        if (f3 <= 1.0f) {
            if (f3 == 1.0f) {
                double d6 = f2;
                double d7 = (d4 * d6) + ((double) lastVelocity);
                double d8 = (-d4) * d2;
                double d9 = (d2 * d7) + d6;
                dSin = Math.exp(d8) * d9;
                dExp = Math.exp(d8) * d9 * (-this.naturalFreq);
                dExp2 = Math.exp(d8) * d7;
            } else {
                double d10 = 1;
                double dSqrt = Math.sqrt(d10 - d3) * d4;
                double d11 = f2;
                double d12 = (((-d5) * d11) + ((double) lastVelocity)) * (d10 / dSqrt);
                double d13 = dSqrt * d2;
                double d14 = d2 * d5;
                dSin = ((Math.sin(d13) * d12) + (Math.cos(d13) * d11)) * Math.exp(d14);
                dCos = (((Math.cos(d13) * dSqrt * d12) + (Math.sin(d13) * (-dSqrt) * d11)) * Math.exp(d14)) + (d5 * dSin);
            }
            return Motion.m398constructorimpl((((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.finalPosition))) << 32));
        }
        double dSqrt2 = Math.sqrt(d3 - ((double) 1)) * d4;
        double d15 = d5 + dSqrt2;
        double d16 = d5 - dSqrt2;
        double d17 = f2;
        double d18 = ((d16 * d17) - ((double) lastVelocity)) / (d16 - d15);
        double d19 = d17 - d18;
        double d20 = d16 * d2;
        double d21 = d2 * d15;
        dSin = (Math.exp(d21) * d18) + (Math.exp(d20) * d19);
        dExp = Math.exp(d20) * d19 * d16;
        dExp2 = Math.exp(d21) * d18 * d15;
        dCos = dExp2 + dExp;
        return Motion.m398constructorimpl((((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.finalPosition))) << 32));
    }
}
