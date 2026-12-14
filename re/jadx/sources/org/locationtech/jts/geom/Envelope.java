package org.locationtech.jts.geom;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes21.dex */
public class Envelope implements Comparable, Serializable {
    private static final long serialVersionUID = 5873921885273102420L;
    public double maxx;
    public double maxy;
    public double minx;
    public double miny;

    public Envelope() {
        this.minx = 0.0d;
        this.maxx = -1.0d;
        this.miny = 0.0d;
        this.maxy = -1.0d;
    }

    public Envelope(Envelope envelope) {
        this.minx = envelope.minx;
        this.maxx = envelope.maxx;
        this.miny = envelope.miny;
        this.maxy = envelope.maxy;
    }

    public static boolean intersects(Coordinate coordinate, Coordinate coordinate2, Coordinate coordinate3) {
        double d2 = coordinate3.f9630x;
        double d3 = coordinate.f9630x;
        double d4 = coordinate2.f9630x;
        if (d2 < (d3 < d4 ? d3 : d4)) {
            return false;
        }
        if (d3 <= d4) {
            d3 = d4;
        }
        if (d2 > d3) {
            return false;
        }
        double d5 = coordinate3.f9631y;
        double d6 = coordinate.f9631y;
        double d7 = coordinate2.f9631y;
        if (d5 < (d6 < d7 ? d6 : d7)) {
            return false;
        }
        if (d6 <= d7) {
            d6 = d7;
        }
        return d5 <= d6;
    }

    public static boolean intersects(Coordinate coordinate, Coordinate coordinate2, Coordinate coordinate3, Coordinate coordinate4) {
        double dMin = Math.min(coordinate3.f9630x, coordinate4.f9630x);
        double dMax = Math.max(coordinate3.f9630x, coordinate4.f9630x);
        double dMin2 = Math.min(coordinate.f9630x, coordinate2.f9630x);
        double dMax2 = Math.max(coordinate.f9630x, coordinate2.f9630x);
        if (dMin2 > dMax || dMax2 < dMin) {
            return false;
        }
        double dMin3 = Math.min(coordinate3.f9631y, coordinate4.f9631y);
        return Math.min(coordinate.f9631y, coordinate2.f9631y) <= Math.max(coordinate3.f9631y, coordinate4.f9631y) && Math.max(coordinate.f9631y, coordinate2.f9631y) >= dMin3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Envelope envelope = (Envelope) obj;
        if (isNull()) {
            return envelope.isNull() ? 0 : -1;
        }
        if (envelope.isNull()) {
            return 1;
        }
        double d2 = this.minx;
        double d3 = envelope.minx;
        if (d2 < d3) {
            return -1;
        }
        if (d2 > d3) {
            return 1;
        }
        double d4 = this.miny;
        double d5 = envelope.miny;
        if (d4 < d5) {
            return -1;
        }
        if (d4 > d5) {
            return 1;
        }
        double d6 = this.maxx;
        double d7 = envelope.maxx;
        if (d6 < d7) {
            return -1;
        }
        if (d6 > d7) {
            return 1;
        }
        double d8 = this.maxy;
        double d9 = envelope.maxy;
        if (d8 < d9) {
            return -1;
        }
        return d8 > d9 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Envelope)) {
            return false;
        }
        Envelope envelope = (Envelope) obj;
        if (isNull()) {
            return envelope.isNull();
        }
        return this.maxx == envelope.maxx && this.maxy == envelope.maxy && this.minx == envelope.minx && this.miny == envelope.miny;
    }

    public final void expandToInclude(double d2, double d3) {
        if (isNull()) {
            this.minx = d2;
            this.maxx = d2;
            this.miny = d3;
            this.maxy = d3;
            return;
        }
        if (d2 < this.minx) {
            this.minx = d2;
        }
        if (d2 > this.maxx) {
            this.maxx = d2;
        }
        if (d3 < this.miny) {
            this.miny = d3;
        }
        if (d3 > this.maxy) {
            this.maxy = d3;
        }
    }

    public final int hashCode() {
        return Coordinate.hashCode(this.maxy) + ((Coordinate.hashCode(this.miny) + ((Coordinate.hashCode(this.maxx) + ((Coordinate.hashCode(this.minx) + 629) * 37)) * 37)) * 37);
    }

    public final boolean isNull() {
        return this.maxx < this.minx;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Env[");
        sb.append(this.minx);
        sb.append(" : ");
        sb.append(this.maxx);
        sb.append(", ");
        sb.append(this.miny);
        sb.append(" : ");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.maxy, "]");
    }
}
