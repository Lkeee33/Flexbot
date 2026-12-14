package com.google.android.material.carousel;

import a.D$$ExternalSyntheticOutline1;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Arrangement {
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    public final float cost;
    public final int largeCount;
    public final float largeSize;
    public int mediumCount;
    public final float mediumSize;
    public final int priority;
    public int smallCount;
    public final float smallSize;

    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    public Arrangement(int i2, float f2, float f3, float f4, int i3, float f5, int i4, float f6, int i5, float f7) {
        float fAbs;
        this.priority = i2;
        float fClamp = MathUtils.clamp(f2, f3, f4);
        this.smallSize = fClamp;
        this.smallCount = i3;
        this.mediumSize = f5;
        this.mediumCount = i4;
        this.largeSize = f6;
        this.largeCount = i5;
        float f8 = i5;
        float f9 = (f5 * i4) + (f6 * f8);
        float f10 = i3;
        float f11 = f7 - ((fClamp * f10) + f9);
        if (i3 > 0 && f11 > 0.0f) {
            this.smallSize = Math.min(f11 / f10, f4 - fClamp) + fClamp;
        } else if (i3 > 0 && f11 < 0.0f) {
            this.smallSize = Math.max(f11 / f10, f3 - fClamp) + fClamp;
        }
        int i6 = this.smallCount;
        float f12 = i6 > 0 ? this.smallSize : 0.0f;
        this.smallSize = f12;
        int i7 = this.mediumCount;
        float f13 = i7;
        float f14 = f13 / 2.0f;
        float f15 = (f7 - ((i6 + f14) * (i6 > 0 ? f12 : 0.0f))) / (f14 + f8);
        this.largeSize = f15;
        float f16 = (f12 + f15) / 2.0f;
        this.mediumSize = f16;
        if (i7 > 0 && f15 != f6) {
            float f17 = (f6 - f15) * f8;
            float fMin = Math.min(Math.abs(f17), f16 * 0.1f * f13);
            if (f17 > 0.0f) {
                this.mediumSize -= fMin / this.mediumCount;
                this.largeSize = (fMin / f8) + this.largeSize;
            } else {
                this.mediumSize = (fMin / this.mediumCount) + this.mediumSize;
                this.largeSize -= fMin / f8;
            }
        }
        if (i5 > 0 && this.smallCount > 0 && this.mediumCount > 0) {
            float f18 = this.largeSize;
            float f19 = this.mediumSize;
            if (f18 <= f19 || f19 <= this.smallSize) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i2 * Math.abs(f6 - this.largeSize);
            }
        } else if (i5 <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize) {
            fAbs = i2 * Math.abs(f6 - this.largeSize);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.cost = fAbs;
    }

    @Nullable
    public static Arrangement findLowestCostArrangement(float f2, float f3, float f4, float f5, @NonNull int[] iArr, float f6, @NonNull int[] iArr2, float f7, @NonNull int[] iArr3) {
        Arrangement arrangement = null;
        int i2 = 1;
        for (int i3 : iArr3) {
            int length = iArr2.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr2[i4];
                int length2 = iArr.length;
                int i6 = 0;
                while (i6 < length2) {
                    int i7 = length;
                    int i8 = i4;
                    int i9 = i2;
                    int i10 = length2;
                    int i11 = i6;
                    Arrangement arrangement2 = new Arrangement(i9, f3, f4, f5, iArr[i6], f6, i5, f7, i3, f2);
                    float f8 = arrangement2.cost;
                    if (arrangement == null || f8 < arrangement.cost) {
                        if (f8 == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    int i12 = i9 + 1;
                    i6 = i11 + 1;
                    i4 = i8;
                    i2 = i12;
                    length = i7;
                    length2 = i10;
                }
                i4++;
                i2 = i2;
                length = length;
            }
        }
        return arrangement;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Arrangement [priority=");
        sb.append(this.priority);
        sb.append(", smallCount=");
        sb.append(this.smallCount);
        sb.append(", smallSize=");
        sb.append(this.smallSize);
        sb.append(", mediumCount=");
        sb.append(this.mediumCount);
        sb.append(", mediumSize=");
        sb.append(this.mediumSize);
        sb.append(", largeCount=");
        sb.append(this.largeCount);
        sb.append(", largeSize=");
        sb.append(this.largeSize);
        sb.append(", cost=");
        return D$$ExternalSyntheticOutline1.m(sb, "]", this.cost);
    }
}
