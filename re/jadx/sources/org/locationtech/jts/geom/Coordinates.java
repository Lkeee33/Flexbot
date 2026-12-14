package org.locationtech.jts.geom;

/* JADX INFO: loaded from: classes21.dex */
public class Coordinates {
    public static Coordinate create(int i2) {
        return create(i2, 0);
    }

    public static Coordinate create(int i2, int i3) {
        if (i2 == 2) {
            return new CoordinateXY();
        }
        if (i2 == 3 && i3 == 0) {
            return new Coordinate();
        }
        if (i2 == 3 && i3 == 1) {
            return new CoordinateXYM();
        }
        return (i2 == 4 && i3 == 1) ? new CoordinateXYZM() : new Coordinate();
    }

    public static int dimension(Coordinate coordinate) {
        if (coordinate instanceof CoordinateXY) {
            return 2;
        }
        return (!(coordinate instanceof CoordinateXYM) && (coordinate instanceof CoordinateXYZM)) ? 4 : 3;
    }

    public static int measures(Coordinate coordinate) {
        if (coordinate instanceof CoordinateXY) {
            return 0;
        }
        return ((coordinate instanceof CoordinateXYM) || (coordinate instanceof CoordinateXYZM)) ? 1 : 0;
    }
}
