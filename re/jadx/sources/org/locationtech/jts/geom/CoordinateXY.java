package org.locationtech.jts.geom;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
public class CoordinateXY extends Coordinate {
    public static final int M = -1;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = -1;
    private static final long serialVersionUID = 3532307803472313082L;

    @Override // org.locationtech.jts.geom.Coordinate
    public final Coordinate copy() {
        return new CoordinateXY(this.f9630x, this.f9631y);
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final double getOrdinate(int i2) {
        if (i2 == 0) {
            return this.f9630x;
        }
        if (i2 != 1) {
            return Double.NaN;
        }
        return this.f9631y;
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final double getZ() {
        return Double.NaN;
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final void setCoordinate(Coordinate coordinate) {
        this.f9630x = coordinate.f9630x;
        this.f9631y = coordinate.f9631y;
        this.f9632z = coordinate.getZ();
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final void setOrdinate(int i2, double d2) {
        if (i2 == 0) {
            this.f9630x = d2;
        } else {
            if (i2 != 1) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid ordinate index: "));
            }
            this.f9631y = d2;
        }
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final void setZ(double d2) {
        throw new IllegalArgumentException("CoordinateXY dimension 2 does not support z-ordinate");
    }

    @Override // org.locationtech.jts.geom.Coordinate
    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f9630x);
        sb.append(", ");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.f9631y, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
