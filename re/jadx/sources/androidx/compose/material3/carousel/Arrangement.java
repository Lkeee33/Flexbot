package androidx.compose.material3.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: Arrangement.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0006\u0010\u0019\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement;", "", ExtendedNewsfeedRow.PRIORITY, "", "smallSize", "", "smallCount", "mediumSize", "mediumCount", "largeSize", "largeCount", "<init>", "(IFIFIFI)V", "getSmallSize", "()F", "getSmallCount", "()I", "getMediumSize", "getMediumCount", "getLargeSize", "getLargeCount", "isValid", "", "cost", "targetLargeSize", "itemCount", "Companion", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Arrangement {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float MediumItemFlexPercentage = 0.1f;
    private final int largeCount;
    private final float largeSize;
    private final int mediumCount;
    private final float mediumSize;
    private final int priority;
    private final int smallCount;
    private final float smallSize;

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000eJ`\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J0\u0010\u001c\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement$Companion;", "", "<init>", "()V", "MediumItemFlexPercentage", "", "findLowestCostArrangement", "Landroidx/compose/material3/carousel/Arrangement;", "availableSpace", "itemSpacing", "targetSmallSize", "minSmallSize", "maxSmallSize", "smallCounts", "", "targetMediumSize", "mediumCounts", "targetLargeSize", "largeCounts", "fit", ExtendedNewsfeedRow.PRIORITY, "", "smallCount", "smallSize", "mediumCount", "mediumSize", "largeCount", "largeSize", "calculateLargeSize", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float calculateLargeSize(float availableSpace, int smallCount, float smallSize, int mediumCount, int largeCount) {
            float f2 = smallCount;
            float f3 = mediumCount / 2.0f;
            return (availableSpace - ((f2 + f3) * smallSize)) / (largeCount + f3);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        /* JADX WARN: Code duplicated, block: B:23:0x0069  */
        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        private final Arrangement fit(int priority, float availableSpace, float itemSpacing, int smallCount, float smallSize, float minSmallSize, float maxSmallSize, int mediumCount, float mediumSize, int largeCount, float largeSize) {
            float fMax;
            float f2;
            float fCalculateLargeSize;
            float f3;
            float f4;
            float fMin;
            float f5 = availableSpace - ((((largeCount + mediumCount) + smallCount) - 1) * itemSpacing);
            float fCoerceIn = RangesKt___RangesKt.coerceIn(smallSize, minSmallSize, maxSmallSize);
            float f6 = largeCount;
            float f7 = mediumCount;
            float f8 = smallCount;
            float f9 = f5 - ((fCoerceIn * f8) + ((mediumSize * f7) + (largeSize * f6)));
            if (smallCount <= 0 || f9 <= 0.0f) {
                if (smallCount > 0 && f9 < 0.0f) {
                    fMax = Math.max(f9 / f8, minSmallSize - fCoerceIn);
                }
                if (smallCount > 0) {
                    f2 = fCoerceIn;
                } else {
                    f2 = 0.0f;
                }
                fCalculateLargeSize = calculateLargeSize(f5, smallCount, f2, mediumCount, largeCount);
                float f10 = f2;
                f3 = (fCalculateLargeSize + f10) / 2.0f;
                if (mediumCount > 0 && fCalculateLargeSize != largeSize) {
                    f4 = (largeSize - fCalculateLargeSize) * f6;
                    fMin = Math.min(Math.abs(f4), 0.1f * f3 * f7);
                    if (f4 > 0.0f) {
                        f3 -= fMin / f7;
                        fCalculateLargeSize += fMin / f6;
                    } else {
                        f3 += fMin / f7;
                        fCalculateLargeSize -= fMin / f6;
                    }
                }
                return new Arrangement(priority, f10, smallCount, f3, mediumCount, fCalculateLargeSize, largeCount);
            }
            fMax = Math.min(f9 / f8, maxSmallSize - fCoerceIn);
            fCoerceIn += fMax;
            if (smallCount > 0) {
                f2 = fCoerceIn;
            } else {
                f2 = 0.0f;
            }
            fCalculateLargeSize = calculateLargeSize(f5, smallCount, f2, mediumCount, largeCount);
            float f11 = f2;
            f3 = (fCalculateLargeSize + f11) / 2.0f;
            if (mediumCount > 0) {
                f4 = (largeSize - fCalculateLargeSize) * f6;
                fMin = Math.min(Math.abs(f4), 0.1f * f3 * f7);
                if (f4 > 0.0f) {
                    f3 -= fMin / f7;
                    fCalculateLargeSize += fMin / f6;
                } else {
                    f3 += fMin / f7;
                    fCalculateLargeSize -= fMin / f6;
                }
            }
            return new Arrangement(priority, f11, smallCount, f3, mediumCount, fCalculateLargeSize, largeCount);
        }

        public final Arrangement findLowestCostArrangement(float availableSpace, float itemSpacing, float targetSmallSize, float minSmallSize, float maxSmallSize, int[] smallCounts, float targetMediumSize, int[] mediumCounts, float targetLargeSize, int[] largeCounts) {
            int length = largeCounts.length;
            Arrangement arrangement = null;
            int i2 = 1;
            int i3 = 0;
            while (i3 < length) {
                int i4 = largeCounts[i3];
                int length2 = mediumCounts.length;
                int i5 = 0;
                while (i5 < length2) {
                    int i6 = mediumCounts[i5];
                    int length3 = smallCounts.length;
                    int i7 = 0;
                    while (i7 < length3) {
                        int i8 = i5;
                        int i9 = smallCounts[i7];
                        Arrangement arrangement2 = arrangement;
                        int i10 = i3;
                        int i11 = length2;
                        int i12 = length3;
                        int i13 = i7;
                        Arrangement arrangementFit = fit(i2, availableSpace, itemSpacing, i9, targetSmallSize, minSmallSize, maxSmallSize, i6, targetMediumSize, i4, targetLargeSize);
                        if (arrangement2 != null && arrangementFit.cost(targetLargeSize) >= arrangement2.cost(targetLargeSize)) {
                            arrangement = arrangement2;
                        } else {
                            if (arrangementFit.cost(targetLargeSize) == 0.0f) {
                                return arrangementFit;
                            }
                            arrangement = arrangementFit;
                        }
                        i2++;
                        i7 = i13 + 1;
                        smallCounts = smallCounts;
                        i3 = i10;
                        length2 = i11;
                        i5 = i8;
                        length3 = i12;
                    }
                    i5++;
                    smallCounts = smallCounts;
                }
                i3++;
            }
            return arrangement;
        }
    }

    public Arrangement(int i2, float f2, int i3, float f3, int i4, float f4, int i5) {
        this.priority = i2;
        this.smallSize = f2;
        this.smallCount = i3;
        this.mediumSize = f3;
        this.mediumCount = i4;
        this.largeSize = f4;
        this.largeCount = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float cost(float targetLargeSize) {
        if (isValid()) {
            return Math.abs(targetLargeSize - this.largeSize) * this.priority;
        }
        return Float.MAX_VALUE;
    }

    private final boolean isValid() {
        int i2 = this.largeCount;
        if (i2 <= 0 || this.smallCount <= 0 || this.mediumCount <= 0) {
            return i2 <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize;
        }
        float f2 = this.largeSize;
        float f3 = this.mediumSize;
        return f2 > f3 && f3 > this.smallSize;
    }

    public final int getLargeCount() {
        return this.largeCount;
    }

    public final float getLargeSize() {
        return this.largeSize;
    }

    public final int getMediumCount() {
        return this.mediumCount;
    }

    public final float getMediumSize() {
        return this.mediumSize;
    }

    public final int getSmallCount() {
        return this.smallCount;
    }

    public final float getSmallSize() {
        return this.smallSize;
    }

    public final int itemCount() {
        return this.largeCount + this.mediumCount + this.smallCount;
    }
}
