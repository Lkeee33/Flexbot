package org.locationtech.jts.geom;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import org.locationtech.jts.util.Assert;

/* JADX INFO: loaded from: classes21.dex */
public class Coordinate implements Comparable<Coordinate>, Cloneable, Serializable {
    public static final int M = 3;
    public static final double NULL_ORDINATE = Double.NaN;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    private static final long serialVersionUID = 6683108902428366910L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public double f9630x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public double f9631y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public double f9632z;

    public Coordinate() {
        this(0.0d, 0.0d);
    }

    public Coordinate(double d2, double d3) {
        this(d2, d3, Double.NaN);
    }

    public Coordinate(double d2, double d3, double d4) {
        this.f9630x = d2;
        this.f9631y = d3;
        this.f9632z = d4;
    }

    public Coordinate(Coordinate coordinate) {
        this(coordinate.f9630x, coordinate.f9631y, coordinate.getZ());
    }

    public static int hashCode(double d2) {
        long jDoubleToLongBits = Double.doubleToLongBits(d2);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final Object clone() {
        try {
            return (Coordinate) super.clone();
        } catch (CloneNotSupportedException unused) {
            Assert.shouldNeverReachHere("this shouldn't happen because this class is Cloneable");
            return null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Coordinate coordinate) {
        double d2 = this.f9630x;
        double d3 = coordinate.f9630x;
        if (d2 < d3) {
            return -1;
        }
        if (d2 > d3) {
            return 1;
        }
        double d4 = this.f9631y;
        double d5 = coordinate.f9631y;
        if (d4 < d5) {
            return -1;
        }
        return d4 > d5 ? 1 : 0;
    }

    public Coordinate copy() {
        return new Coordinate(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Coordinate) {
            return equals2D((Coordinate) obj);
        }
        return false;
    }

    public final boolean equals2D(Coordinate coordinate) {
        return this.f9630x == coordinate.f9630x && this.f9631y == coordinate.f9631y;
    }

    public double getM() {
        return Double.NaN;
    }

    public double getOrdinate(int i2) {
        if (i2 == 0) {
            return this.f9630x;
        }
        if (i2 == 1) {
            return this.f9631y;
        }
        if (i2 == 2) {
            return getZ();
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid ordinate index: "));
    }

    public double getZ() {
        return this.f9632z;
    }

    public final int hashCode() {
        return hashCode(this.f9631y) + ((hashCode(this.f9630x) + 629) * 37);
    }

    public void setCoordinate(Coordinate coordinate) {
        this.f9630x = coordinate.f9630x;
        this.f9631y = coordinate.f9631y;
        this.f9632z = coordinate.getZ();
    }

    public void setOrdinate(int i2, double d2) {
        if (i2 == 0) {
            this.f9630x = d2;
        } else if (i2 == 1) {
            this.f9631y = d2;
        } else {
            if (i2 != 2) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid ordinate index: "));
            }
            setZ(d2);
        }
    }

    public void setZ(double d2) {
        this.f9632z = d2;
    }

    public String toString() {
        return "(" + this.f9630x + ", " + this.f9631y + ", " + getZ() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
