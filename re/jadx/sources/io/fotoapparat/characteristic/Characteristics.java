package io.fotoapparat.characteristic;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.fotoapparat.hardware.orientation.Orientation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Characteristics.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Characteristics {
    public final int cameraId;
    public final Orientation cameraOrientation;
    public final boolean isMirrored;
    public final LensPosition lensPosition;

    public Characteristics(int i2, LensPosition lensPosition, Orientation cameraOrientation, boolean z2) {
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        this.cameraId = i2;
        this.lensPosition = lensPosition;
        this.cameraOrientation = cameraOrientation;
        this.isMirrored = z2;
    }

    public static Characteristics copy$default(Characteristics characteristics, int i2, LensPosition lensPosition, Orientation cameraOrientation, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = characteristics.cameraId;
        }
        if ((i3 & 2) != 0) {
            lensPosition = characteristics.lensPosition;
        }
        if ((i3 & 4) != 0) {
            cameraOrientation = characteristics.cameraOrientation;
        }
        if ((i3 & 8) != 0) {
            z2 = characteristics.isMirrored;
        }
        characteristics.getClass();
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        return new Characteristics(i2, lensPosition, cameraOrientation, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Characteristics)) {
            return false;
        }
        Characteristics characteristics = (Characteristics) obj;
        return this.cameraId == characteristics.cameraId && Intrinsics.areEqual(this.lensPosition, characteristics.lensPosition) && Intrinsics.areEqual(this.cameraOrientation, characteristics.cameraOrientation) && this.isMirrored == characteristics.isMirrored;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int i2 = this.cameraId * 31;
        LensPosition lensPosition = this.lensPosition;
        int iHashCode = (i2 + (lensPosition != null ? lensPosition.hashCode() : 0)) * 31;
        Orientation orientation = this.cameraOrientation;
        int iHashCode2 = (iHashCode + (orientation != null ? orientation.hashCode() : 0)) * 31;
        boolean z2 = this.isMirrored;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        return iHashCode2 + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Characteristics(cameraId=");
        sb.append(this.cameraId);
        sb.append(", lensPosition=");
        sb.append(this.lensPosition);
        sb.append(", cameraOrientation=");
        sb.append(this.cameraOrientation);
        sb.append(", isMirrored=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isMirrored, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
