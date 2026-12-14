package org.locationtech.jts.geom;

import org.locationtech.jts.geom.impl.CoordinateArraySequence;
import org.locationtech.jts.geom.impl.CoordinateArraySequenceFactory;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: loaded from: classes21.dex */
public class CoordinateSequences {
    public static void copy(CoordinateSequence coordinateSequence, int i2, CoordinateSequence coordinateSequence2, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            copyCoord(coordinateSequence, i2 + i5, coordinateSequence2, i3 + i5);
        }
    }

    public static void copyCoord(CoordinateSequence coordinateSequence, int i2, CoordinateSequence coordinateSequence2, int i3) {
        int iMin = Math.min(((CoordinateArraySequence) coordinateSequence).dimension, ((CoordinateArraySequence) coordinateSequence2).dimension);
        for (int i4 = 0; i4 < iMin; i4++) {
            ((CoordinateArraySequence) coordinateSequence2).setOrdinate(((CoordinateArraySequence) coordinateSequence).getOrdinate(i2, i4), i3, i4);
        }
    }

    private static CoordinateSequence createClosedRing(CoordinateSequenceFactory coordinateSequenceFactory, CoordinateSequence coordinateSequence, int i2) {
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        CoordinateArraySequence coordinateArraySequenceCreate = ((CoordinateArraySequenceFactory) coordinateSequenceFactory).create(i2, coordinateArraySequence.dimension);
        int length = coordinateArraySequence.coordinates.length;
        copy(coordinateSequence, 0, coordinateArraySequenceCreate, 0, length);
        while (length < i2) {
            copy(coordinateSequence, 0, coordinateArraySequenceCreate, length, 1);
            length++;
        }
        return coordinateArraySequenceCreate;
    }

    public static CoordinateSequence ensureValidRing(CoordinateSequenceFactory coordinateSequenceFactory, CoordinateSequence coordinateSequence) {
        int length = ((CoordinateArraySequence) coordinateSequence).coordinates.length;
        if (length == 0) {
            return coordinateSequence;
        }
        if (length <= 3) {
            return createClosedRing(coordinateSequenceFactory, coordinateSequence, 4);
        }
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        int i2 = length - 1;
        return (coordinateArraySequence.getOrdinate(0, 0) == coordinateArraySequence.getOrdinate(i2, 0) && coordinateArraySequence.getOrdinate(0, 1) == coordinateArraySequence.getOrdinate(i2, 1)) ? coordinateSequence : createClosedRing(coordinateSequenceFactory, coordinateSequence, length + 1);
    }

    public static CoordinateSequence extend(CoordinateSequenceFactory coordinateSequenceFactory, CoordinateSequence coordinateSequence, int i2) {
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        CoordinateArraySequence coordinateArraySequenceCreate = ((CoordinateArraySequenceFactory) coordinateSequenceFactory).create(i2, coordinateArraySequence.dimension);
        int length = coordinateArraySequence.coordinates.length;
        copy(coordinateSequence, 0, coordinateArraySequenceCreate, 0, length);
        if (length > 0) {
            for (int i3 = length; i3 < i2; i3++) {
                copy(coordinateSequence, length - 1, coordinateArraySequenceCreate, i3, 1);
            }
        }
        return coordinateArraySequenceCreate;
    }

    public static int indexOf(Coordinate coordinate, CoordinateSequence coordinateSequence) {
        for (int i2 = 0; i2 < ((CoordinateArraySequence) coordinateSequence).coordinates.length; i2++) {
            CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
            if (coordinate.f9630x == coordinateArraySequence.getOrdinate(i2, 0) && coordinate.f9631y == coordinateArraySequence.getOrdinate(i2, 1)) {
                return i2;
            }
        }
        return -1;
    }

    public static boolean isEqual(CoordinateSequence coordinateSequence, CoordinateSequence coordinateSequence2) {
        int length = ((CoordinateArraySequence) coordinateSequence).coordinates.length;
        if (length != ((CoordinateArraySequence) coordinateSequence2).coordinates.length) {
            return false;
        }
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        CoordinateArraySequence coordinateArraySequence2 = (CoordinateArraySequence) coordinateSequence2;
        int iMin = Math.min(coordinateArraySequence.dimension, coordinateArraySequence2.dimension);
        for (int i2 = 0; i2 < length; i2++) {
            for (int i3 = 0; i3 < iMin; i3++) {
                double ordinate = coordinateArraySequence.getOrdinate(i2, i3);
                double ordinate2 = coordinateArraySequence2.getOrdinate(i2, i3);
                if (coordinateArraySequence.getOrdinate(i2, i3) != coordinateArraySequence2.getOrdinate(i2, i3) && (!Double.isNaN(ordinate) || !Double.isNaN(ordinate2))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isRing(CoordinateSequence coordinateSequence) {
        int length = ((CoordinateArraySequence) coordinateSequence).coordinates.length;
        if (length == 0) {
            return true;
        }
        if (length <= 3) {
            return false;
        }
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        int i2 = length - 1;
        return coordinateArraySequence.getOrdinate(0, 0) == coordinateArraySequence.getOrdinate(i2, 0) && coordinateArraySequence.getOrdinate(0, 1) == coordinateArraySequence.getOrdinate(i2, 1);
    }

    public static Coordinate minCoordinate(CoordinateSequence coordinateSequence) {
        Coordinate coordinate = null;
        for (int i2 = 0; i2 < ((CoordinateArraySequence) coordinateSequence).coordinates.length; i2++) {
            Coordinate coordinate2 = ((CoordinateArraySequence) coordinateSequence).coordinates[i2];
            if (coordinate == null || coordinate.compareTo(coordinate2) > 0) {
                coordinate = coordinate2;
            }
        }
        return coordinate;
    }

    public static int minCoordinateIndex(CoordinateSequence coordinateSequence) {
        return minCoordinateIndex(coordinateSequence, 0, ((CoordinateArraySequence) coordinateSequence).coordinates.length - 1);
    }

    public static int minCoordinateIndex(CoordinateSequence coordinateSequence, int i2, int i3) {
        int i4 = -1;
        Coordinate coordinate = null;
        while (i2 <= i3) {
            Coordinate coordinate2 = ((CoordinateArraySequence) coordinateSequence).coordinates[i2];
            if (coordinate == null || coordinate.compareTo(coordinate2) > 0) {
                i4 = i2;
                coordinate = coordinate2;
            }
            i2++;
        }
        return i4;
    }

    public static void reverse(CoordinateSequence coordinateSequence) {
        if (((CoordinateArraySequence) coordinateSequence).coordinates.length <= 1) {
            return;
        }
        int length = ((CoordinateArraySequence) coordinateSequence).coordinates.length - 1;
        int i2 = length / 2;
        for (int i3 = 0; i3 <= i2; i3++) {
            swap(coordinateSequence, i3, length - i3);
        }
    }

    public static void scroll(CoordinateSequence coordinateSequence, int i2) {
        scroll(coordinateSequence, i2, isRing(coordinateSequence));
    }

    public static void scroll(CoordinateSequence coordinateSequence, int i2, boolean z2) {
        if (i2 <= 0) {
            return;
        }
        CoordinateArraySequence coordinateArraySequenceCopy = ((CoordinateArraySequence) coordinateSequence).copy();
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        int length = z2 ? coordinateArraySequence.coordinates.length - 1 : coordinateArraySequence.coordinates.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            while (true) {
                CoordinateArraySequence coordinateArraySequence2 = (CoordinateArraySequence) coordinateSequence;
                if (i4 < coordinateArraySequence2.dimension) {
                    coordinateArraySequence2.setOrdinate(coordinateArraySequenceCopy.getOrdinate((i2 + i3) % length, i4), i3, i4);
                    i4++;
                }
            }
        }
        if (!z2) {
            return;
        }
        int i5 = 0;
        while (true) {
            CoordinateArraySequence coordinateArraySequence3 = (CoordinateArraySequence) coordinateSequence;
            if (i5 >= coordinateArraySequence3.dimension) {
                return;
            }
            coordinateArraySequence3.setOrdinate(coordinateArraySequence3.getOrdinate(0, i5), length, i5);
            i5++;
        }
    }

    public static void scroll(CoordinateSequence coordinateSequence, Coordinate coordinate) {
        int iIndexOf = indexOf(coordinate, coordinateSequence);
        if (iIndexOf <= 0) {
            return;
        }
        scroll(coordinateSequence, iIndexOf);
    }

    public static void swap(CoordinateSequence coordinateSequence, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        for (int i4 = 0; i4 < ((CoordinateArraySequence) coordinateSequence).dimension; i4++) {
            CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
            double ordinate = coordinateArraySequence.getOrdinate(i2, i4);
            coordinateArraySequence.setOrdinate(coordinateArraySequence.getOrdinate(i3, i4), i2, i4);
            coordinateArraySequence.setOrdinate(ordinate, i3, i4);
        }
    }

    public static String toString(CoordinateSequence coordinateSequence) {
        int length = ((CoordinateArraySequence) coordinateSequence).coordinates.length;
        if (length == 0) {
            return "()";
        }
        CoordinateArraySequence coordinateArraySequence = (CoordinateArraySequence) coordinateSequence;
        int i2 = coordinateArraySequence.dimension;
        StringBuilder sb = new StringBuilder("(");
        for (int i3 = 0; i3 < length; i3++) {
            if (i3 > 0) {
                sb.append(" ");
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 > 0) {
                    sb.append(",");
                }
                sb.append(OrdinateFormat.DEFAULT.format(coordinateArraySequence.getOrdinate(i3, i4)));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
