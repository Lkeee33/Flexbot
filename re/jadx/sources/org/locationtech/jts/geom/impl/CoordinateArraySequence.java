package org.locationtech.jts.geom.impl;

import java.io.Serializable;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Coordinates;

/* JADX INFO: loaded from: classes21.dex */
public final class CoordinateArraySequence implements CoordinateSequence, Serializable {
    private static final long serialVersionUID = -915438501601840650L;
    public Coordinate[] coordinates;
    public int dimension;
    public int measures;

    public CoordinateArraySequence(Coordinate[] coordinateArr, int i2, int i3) {
        this.dimension = i2;
        this.measures = i3;
        if (coordinateArr == null) {
            this.coordinates = new Coordinate[0];
        } else {
            this.coordinates = coordinateArr;
        }
    }

    public final Object clone() {
        return copy();
    }

    public final CoordinateArraySequence copy() {
        int i2 = this.measures;
        int i3 = this.dimension;
        Coordinate[] coordinateArr = this.coordinates;
        Coordinate[] coordinateArr2 = new Coordinate[coordinateArr.length];
        for (int i4 = 0; i4 < coordinateArr.length; i4++) {
            Coordinate coordinateCreate = Coordinates.create(i3, i2);
            coordinateCreate.setCoordinate(coordinateArr[i4]);
            coordinateArr2[i4] = coordinateCreate;
        }
        return new CoordinateArraySequence(coordinateArr2, i3, i2);
    }

    public final double getOrdinate(int i2, int i3) {
        Coordinate[] coordinateArr = this.coordinates;
        if (i3 != 0) {
            return i3 != 1 ? coordinateArr[i2].getOrdinate(i3) : coordinateArr[i2].f9631y;
        }
        return coordinateArr[i2].f9630x;
    }

    public final void setOrdinate(double d2, int i2, int i3) {
        Coordinate[] coordinateArr = this.coordinates;
        if (i3 == 0) {
            coordinateArr[i2].f9630x = d2;
        } else if (i3 != 1) {
            coordinateArr[i2].setOrdinate(i3, d2);
        } else {
            coordinateArr[i2].f9631y = d2;
        }
    }

    public final String toString() {
        Coordinate[] coordinateArr = this.coordinates;
        if (coordinateArr.length <= 0) {
            return "()";
        }
        StringBuilder sb = new StringBuilder(coordinateArr.length * 17);
        sb.append('(');
        sb.append(coordinateArr[0]);
        for (int i2 = 1; i2 < coordinateArr.length; i2++) {
            sb.append(", ");
            sb.append(coordinateArr[i2]);
        }
        sb.append(')');
        return sb.toString();
    }
}
