package androidx.compose.animation.core;

import a.V$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.facebook.hermes.intl.Constants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: ArcSpline.kt */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005R\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/ArcSpline;", "", "arcModes", "", "timePoints", "", "y", "", "<init>", "([I[F[[F)V", "arcs", "Landroidx/compose/animation/core/ArcSpline$Arc;", "[[Landroidx/compose/animation/core/ArcSpline$Arc;", "isExtrapolate", "", "getPos", "", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "v", "getSlope", "Arc", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArcSpline {
    public static final int $stable = 8;
    private final Arc[][] arcs;
    private final boolean isExtrapolate = true;

    /* JADX INFO: compiled from: ArcSpline.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005J\u0011\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0082\bJ\t\u0010&\u001a\u00020\u0005H\u0086\bJ\t\u0010'\u001a\u00020\u0005H\u0086\bJ\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J-\u0010.\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b/R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u001e\u001a\u00020\u00058À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0015\u0010 \u001a\u00020\u00058À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000e¨\u00060"}, d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc;", "", ConfigurationConstants.AttrKeys.mode, "", "time1", "", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "getTime1", "()F", "getTime2", "arcDistance", "tmpSinAngle", "tmpCosAngle", "lut", "", "oneOverDeltaTime", "arcVelocity", "vertical", "ellipseA", "ellipseB", "isLinear", "", "ellipseCenterX", "ellipseCenterY", "linearDX", "getLinearDX$animation_core", "linearDY", "getLinearDY$animation_core", "setPoint", "", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "calcAngle", "calcX", "calcY", "calcDX", "calcDY", "getLinearX", "getLinearY", Constants.LOCALEMATCHER_LOOKUP, "v", "buildTable", "buildTable$animation_core", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Arc {
        public static final int $stable = 8;
        private float arcDistance;
        private final float arcVelocity;
        public final float ellipseA;
        public final float ellipseB;
        public final float ellipseCenterX;
        public final float ellipseCenterY;
        public final boolean isLinear;
        private final float[] lut;
        private final float oneOverDeltaTime;
        private final float time1;
        private final float time2;
        private float tmpCosAngle;
        private float tmpSinAngle;
        private final float vertical;
        private final float x1;
        private final float x2;
        private final float y1;
        private final float y2;

        public Arc(int i2, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.time1 = f2;
            this.time2 = f3;
            this.x1 = f4;
            this.y1 = f5;
            this.x2 = f6;
            this.y2 = f7;
            float f8 = f6 - f4;
            float f9 = f7 - f5;
            boolean z2 = true;
            boolean z3 = i2 == 1 || (i2 == 4 ? f9 > 0.0f : !(i2 != 5 || f9 >= 0.0f));
            float f10 = z3 ? -1.0f : 1.0f;
            this.vertical = f10;
            float f11 = 1 / (f3 - f2);
            this.oneOverDeltaTime = f11;
            this.lut = new float[101];
            boolean z4 = i2 == 3;
            if (z4 || Math.abs(f8) < 0.001f || Math.abs(f9) < 0.001f) {
                float fHypot = (float) Math.hypot(f9, f8);
                this.arcDistance = fHypot;
                this.arcVelocity = fHypot * f11;
                this.ellipseCenterX = f8 * f11;
                this.ellipseCenterY = f9 * f11;
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
            } else {
                this.ellipseA = f8 * f10;
                this.ellipseB = f9 * (-f10);
                this.ellipseCenterX = z3 ? f6 : f4;
                this.ellipseCenterY = z3 ? f5 : f7;
                buildTable$animation_core(f4, f5, f6, f7);
                this.arcVelocity = this.arcDistance * f11;
                z2 = z4;
            }
            this.isLinear = z2;
        }

        private final float calcAngle(float time) {
            return lookup((this.vertical == -1.0f ? this.time2 - time : time - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
        }

        private final float lookup(float v2) {
            if (v2 <= 0.0f) {
                return 0.0f;
            }
            if (v2 >= 1.0f) {
                return 1.0f;
            }
            float f2 = v2 * 100;
            int i2 = (int) f2;
            float f3 = f2 - i2;
            float[] fArr = this.lut;
            float f4 = fArr[i2];
            return V$$ExternalSyntheticOutline0.m(fArr[i2 + 1], f4, f3, f4);
        }

        public final void buildTable$animation_core(float x1, float y1, float x2, float y2) {
            float f2;
            float f3;
            float fHypot;
            float f4 = x2 - x1;
            float f5 = y1 - y2;
            float[] fArr = ArcSplineKt.OurPercentCache;
            int length = fArr.length - 1;
            float f6 = length;
            float[] fArr2 = this.lut;
            if (1 <= length) {
                float f7 = f5;
                int i2 = 1;
                fHypot = 0.0f;
                float f8 = 0.0f;
                while (true) {
                    f3 = 0.0f;
                    double d2 = (float) (((((double) i2) * 90.0d) / ((double) length)) * 0.017453292519943295d);
                    float fSin = ((float) Math.sin(d2)) * f4;
                    float fCos = ((float) Math.cos(d2)) * f5;
                    f2 = f6;
                    fHypot += (float) Math.hypot(fSin - f8, fCos - f7);
                    fArr[i2] = fHypot;
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                    f7 = fCos;
                    f6 = f2;
                    f8 = fSin;
                }
            } else {
                f2 = f6;
                f3 = 0.0f;
                fHypot = 0.0f;
            }
            this.arcDistance = fHypot;
            if (1 <= length) {
                int i3 = 1;
                while (true) {
                    fArr[i3] = fArr[i3] / fHypot;
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            int length2 = fArr2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                float f9 = i4 / 100.0f;
                int iBinarySearch$default = ArraysKt___ArraysJvmKt.binarySearch$default(fArr, f9, 0, 0, 6, (Object) null);
                if (iBinarySearch$default >= 0) {
                    fArr2[i4] = iBinarySearch$default / f2;
                } else {
                    if (iBinarySearch$default == -1) {
                        fArr2[i4] = f3;
                    } else {
                        int i5 = -iBinarySearch$default;
                        int i6 = i5 - 2;
                        float f10 = i6;
                        float f11 = fArr[i6];
                        fArr2[i4] = (((f9 - f11) / (fArr[i5 - 1] - f11)) + f10) / f2;
                    }
                }
            }
        }

        public final float calcDX() {
            float f2 = this.ellipseA * this.tmpCosAngle;
            return f2 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f2, (-this.ellipseB) * this.tmpSinAngle)));
        }

        public final float calcDY() {
            float f2 = this.ellipseA * this.tmpCosAngle;
            float f3 = (-this.ellipseB) * this.tmpSinAngle;
            return f3 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f2, f3)));
        }

        public final float calcX() {
            return (this.tmpSinAngle * this.ellipseA) + this.ellipseCenterX;
        }

        public final float calcY() {
            return (this.tmpCosAngle * this.ellipseB) + this.ellipseCenterY;
        }

        /* JADX INFO: renamed from: getLinearDX$animation_core, reason: from getter */
        public final float getEllipseCenterX() {
            return this.ellipseCenterX;
        }

        /* JADX INFO: renamed from: getLinearDY$animation_core, reason: from getter */
        public final float getEllipseCenterY() {
            return this.ellipseCenterY;
        }

        public final float getLinearX(float time) {
            float f2 = (time - this.time1) * this.oneOverDeltaTime;
            float f3 = this.x1;
            return V$$ExternalSyntheticOutline0.m(this.x2, f3, f2, f3);
        }

        public final float getLinearY(float time) {
            float f2 = (time - this.time1) * this.oneOverDeltaTime;
            float f3 = this.y1;
            return V$$ExternalSyntheticOutline0.m(this.y2, f3, f2, f3);
        }

        public final float getTime1() {
            return this.time1;
        }

        public final float getTime2() {
            return this.time2;
        }

        public final void setPoint(float time) {
            double dLookup = lookup((this.vertical == -1.0f ? this.time2 - time : time - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(dLookup);
            this.tmpCosAngle = (float) Math.cos(dLookup);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[PHI: r10
      0x0028: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public ArcSpline(int[] iArr, float[] fArr, float[][] fArr2) {
        int i2;
        int i3 = 1;
        int length = fArr.length - 1;
        Arc[][] arcArr = new Arc[length][];
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i6 < length) {
            int i7 = iArr[i6];
            int i8 = 3;
            if (i7 == 0) {
                i2 = i8;
            } else if (i7 == i3) {
                i4 = i3;
                i2 = i4;
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        i8 = 4;
                        if (i7 != 4) {
                            i8 = 5;
                            if (i7 != 5) {
                                i2 = i5;
                            } else {
                                i2 = i8;
                            }
                        } else {
                            i2 = i8;
                        }
                    } else {
                        if (i4 != i3) {
                            i4 = i3;
                        }
                        i2 = i4;
                    }
                }
                i4 = 2;
                i2 = i4;
            }
            float[] fArr3 = fArr2[i6];
            int i9 = i6 + 1;
            float[] fArr4 = fArr2[i9];
            float f2 = fArr[i6];
            float f3 = fArr[i9];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            Arc[] arcArr2 = new Arc[length2];
            int i10 = 0;
            while (i10 < length2) {
                int i11 = i10 * 2;
                int i12 = i10;
                int i13 = i11 + 1;
                arcArr2[i12] = new Arc(i2, f2, f3, fArr3[i11], fArr3[i13], fArr4[i11], fArr4[i13]);
                i10 = i12 + 1;
            }
            arcArr[i6] = arcArr2;
            i6 = i9;
            i5 = i2;
            i3 = 1;
        }
        this.arcs = arcArr;
    }

    public final void getPos(float time, float[] v2) {
        Arc[][] arcArr = this.arcs;
        int length = arcArr.length - 1;
        int i2 = 0;
        float time1 = arcArr[0][0].getTime1();
        float time2 = arcArr[length][0].getTime2();
        int length2 = v2.length;
        if (!this.isExtrapolate) {
            time = Math.min(Math.max(time, time1), time2);
        } else if (time < time1 || time > time2) {
            if (time > time2) {
                time1 = time2;
            } else {
                length = 0;
            }
            float f2 = time - time1;
            int i3 = 0;
            while (i2 < length2 - 1) {
                Arc arc = arcArr[length][i3];
                if (arc.isLinear) {
                    v2[i2] = (arc.ellipseCenterX * f2) + arc.getLinearX(time1);
                    v2[i2 + 1] = (arc.ellipseCenterY * f2) + arc.getLinearY(time1);
                } else {
                    arc.setPoint(time1);
                    v2[i2] = (arc.calcDX() * f2) + (arc.tmpSinAngle * arc.ellipseA) + arc.ellipseCenterX;
                    v2[i2 + 1] = (arc.calcDY() * f2) + (arc.tmpCosAngle * arc.ellipseB) + arc.ellipseCenterY;
                }
                i2 += 2;
                i3++;
            }
            return;
        }
        boolean z2 = false;
        for (Arc[] arcArr2 : arcArr) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < length2 - 1) {
                Arc arc2 = arcArr2[i5];
                if (time <= arc2.getTime2()) {
                    if (arc2.isLinear) {
                        v2[i4] = arc2.getLinearX(time);
                        v2[i4 + 1] = arc2.getLinearY(time);
                    } else {
                        arc2.setPoint(time);
                        v2[i4] = (arc2.tmpSinAngle * arc2.ellipseA) + arc2.ellipseCenterX;
                        v2[i4 + 1] = (arc2.tmpCosAngle * arc2.ellipseB) + arc2.ellipseCenterY;
                    }
                    z2 = true;
                }
                i4 += 2;
                i5++;
            }
            if (z2) {
                return;
            }
        }
    }

    public final void getSlope(float time, float[] v2) {
        Arc[][] arcArr = this.arcs;
        float time1 = arcArr[0][0].getTime1();
        float time2 = arcArr[arcArr.length - 1][0].getTime2();
        if (time < time1) {
            time = time1;
        }
        if (time <= time2) {
            time2 = time;
        }
        int length = v2.length;
        boolean z2 = false;
        for (Arc[] arcArr2 : arcArr) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < length - 1) {
                Arc arc = arcArr2[i3];
                if (time2 <= arc.getTime2()) {
                    if (arc.isLinear) {
                        v2[i2] = arc.ellipseCenterX;
                        v2[i2 + 1] = arc.ellipseCenterY;
                    } else {
                        arc.setPoint(time2);
                        v2[i2] = arc.calcDX();
                        v2[i2 + 1] = arc.calcDY();
                    }
                    z2 = true;
                }
                i2 += 2;
                i3++;
            }
            if (z2) {
                return;
            }
        }
    }
}
