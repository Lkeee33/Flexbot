package androidx.compose.material3.carousel;

import a.F$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Strategy.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/carousel/ShiftPointRange;", "", "fromStepIndex", "", "toStepIndex", "steppedInterpolation", "", "<init>", "(IIF)V", "getFromStepIndex", "()I", "getToStepIndex", "getSteppedInterpolation", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class ShiftPointRange {
    private final int fromStepIndex;
    private final float steppedInterpolation;
    private final int toStepIndex;

    public ShiftPointRange(int i2, int i3, float f2) {
        this.fromStepIndex = i2;
        this.toStepIndex = i3;
        this.steppedInterpolation = f2;
    }

    public static /* synthetic */ ShiftPointRange copy$default(ShiftPointRange shiftPointRange, int i2, int i3, float f2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = shiftPointRange.fromStepIndex;
        }
        if ((i4 & 2) != 0) {
            i3 = shiftPointRange.toStepIndex;
        }
        if ((i4 & 4) != 0) {
            f2 = shiftPointRange.steppedInterpolation;
        }
        return shiftPointRange.copy(i2, i3, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFromStepIndex() {
        return this.fromStepIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getToStepIndex() {
        return this.toStepIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSteppedInterpolation() {
        return this.steppedInterpolation;
    }

    public final ShiftPointRange copy(int fromStepIndex, int toStepIndex, float steppedInterpolation) {
        return new ShiftPointRange(fromStepIndex, toStepIndex, steppedInterpolation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShiftPointRange)) {
            return false;
        }
        ShiftPointRange shiftPointRange = (ShiftPointRange) other;
        return this.fromStepIndex == shiftPointRange.fromStepIndex && this.toStepIndex == shiftPointRange.toStepIndex && Float.compare(this.steppedInterpolation, shiftPointRange.steppedInterpolation) == 0;
    }

    public final int getFromStepIndex() {
        return this.fromStepIndex;
    }

    public final float getSteppedInterpolation() {
        return this.steppedInterpolation;
    }

    public final int getToStepIndex() {
        return this.toStepIndex;
    }

    public int hashCode() {
        return Float.hashCode(this.steppedInterpolation) + F$$ExternalSyntheticOutline0.m(this.toStepIndex, Integer.hashCode(this.fromStepIndex) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShiftPointRange(fromStepIndex=");
        sb.append(this.fromStepIndex);
        sb.append(", toStepIndex=");
        sb.append(this.toStepIndex);
        sb.append(", steppedInterpolation=");
        return GraphLocation$$ExternalSyntheticOutline0.m(sb, this.steppedInterpolation, ')');
    }
}
