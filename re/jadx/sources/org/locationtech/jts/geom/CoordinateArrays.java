package org.locationtech.jts.geom;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Comparator;
import org.locationtech.jts.math.MathUtil;

/* JADX INFO: loaded from: classes21.dex */
public class CoordinateArrays {
    private static final Coordinate[] coordArrayType = new Coordinate[0];

    private CoordinateArrays() {
    }

    public static Coordinate[] atLeastNCoordinatesOrNothing(int i2, Coordinate[] coordinateArr) {
        return coordinateArr.length >= i2 ? coordinateArr : new Coordinate[0];
    }

    public static int compare(Coordinate[] coordinateArr, Coordinate[] coordinateArr2) {
        int i2 = 0;
        while (i2 < coordinateArr.length && i2 < coordinateArr2.length) {
            int iCompareTo = coordinateArr[i2].compareTo(coordinateArr2[i2]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i2++;
        }
        if (i2 < coordinateArr2.length) {
            return -1;
        }
        return i2 < coordinateArr.length ? 1 : 0;
    }

    public static void copyDeep(Coordinate[] coordinateArr, int i2, Coordinate[] coordinateArr2, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            coordinateArr2[i3 + i5] = coordinateArr[i2 + i5].copy();
        }
    }

    public static Coordinate[] copyDeep(Coordinate[] coordinateArr) {
        Coordinate[] coordinateArr2 = new Coordinate[coordinateArr.length];
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            coordinateArr2[i2] = coordinateArr[i2].copy();
        }
        return coordinateArr2;
    }

    public static int dimension(Coordinate[] coordinateArr) {
        if (coordinateArr == null || coordinateArr.length == 0) {
            return 3;
        }
        int iMax = 0;
        for (Coordinate coordinate : coordinateArr) {
            iMax = Math.max(iMax, Coordinates.dimension(coordinate));
        }
        return iMax;
    }

    public static void enforceConsistency(Coordinate[] coordinateArr) {
        if (coordinateArr == null) {
            return;
        }
        boolean z2 = true;
        int iMax = -1;
        int iMax2 = -1;
        for (Coordinate coordinate : coordinateArr) {
            if (coordinate != null) {
                int iDimension = Coordinates.dimension(coordinate);
                int iMeasures = Coordinates.measures(coordinate);
                if (iMax == -1) {
                    iMax2 = iMeasures;
                    iMax = iDimension;
                } else if (iDimension != iMax || iMeasures != iMax2) {
                    iMax = Math.max(iMax, iDimension);
                    iMax2 = Math.max(iMax2, iMeasures);
                    z2 = false;
                }
            }
        }
        if (z2) {
            return;
        }
        Class<?> cls = Coordinates.create(iMax, iMax2).getClass();
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            Coordinate coordinate2 = coordinateArr[i2];
            if (coordinate2 != null && !coordinate2.getClass().equals(cls)) {
                Coordinate coordinateCreate = Coordinates.create(iMax, iMax2);
                coordinateCreate.setCoordinate(coordinate2);
                coordinateArr[i2] = coordinateCreate;
            }
        }
    }

    public static Coordinate[] enforceConsistency(Coordinate[] coordinateArr, int i2, int i3) {
        Coordinate coordinateCreate = Coordinates.create(i2, i3);
        Class<?> cls = coordinateCreate.getClass();
        for (Coordinate coordinate : coordinateArr) {
            if (coordinate != null && !coordinate.getClass().equals(cls)) {
                Coordinate[] coordinateArr2 = (Coordinate[]) Array.newInstance(coordinateCreate.getClass(), coordinateArr.length);
                for (int i4 = 0; i4 < coordinateArr2.length; i4++) {
                    Coordinate coordinate2 = coordinateArr[i4];
                    if (coordinate2 == null || coordinate2.getClass().equals(cls)) {
                        coordinateArr2[i4] = coordinate2;
                    } else {
                        Coordinate coordinateCreate2 = Coordinates.create(i2, i3);
                        coordinateCreate2.setCoordinate(coordinate2);
                        coordinateArr2[i4] = coordinateCreate2;
                    }
                }
                return coordinateArr2;
            }
        }
        return coordinateArr;
    }

    public static Envelope envelope(Coordinate[] coordinateArr) {
        Envelope envelope = new Envelope();
        for (Coordinate coordinate : coordinateArr) {
            envelope.expandToInclude(coordinate.f9630x, coordinate.f9631y);
        }
        return envelope;
    }

    public static boolean equals(Coordinate[] coordinateArr, Coordinate[] coordinateArr2) {
        if (coordinateArr == coordinateArr2) {
            return true;
        }
        if (coordinateArr == null || coordinateArr2 == null || coordinateArr.length != coordinateArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            if (!coordinateArr[i2].equals(coordinateArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public static boolean equals(Coordinate[] coordinateArr, Coordinate[] coordinateArr2, Comparator comparator) {
        if (coordinateArr == coordinateArr2) {
            return true;
        }
        if (coordinateArr == null || coordinateArr2 == null || coordinateArr.length != coordinateArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            if (comparator.compare(coordinateArr[i2], coordinateArr2[i2]) != 0) {
                return false;
            }
        }
        return true;
    }

    public static Coordinate[] extract(Coordinate[] coordinateArr, int i2, int i3) {
        int i4 = 0;
        int iClamp = MathUtil.clamp(i2, 0, coordinateArr.length);
        int iClamp2 = MathUtil.clamp(i3, -1, coordinateArr.length);
        int i5 = (iClamp2 - iClamp) + 1;
        if (iClamp2 < 0) {
            i5 = 0;
        }
        if (iClamp >= coordinateArr.length) {
            i5 = 0;
        }
        if (iClamp2 < iClamp) {
            i5 = 0;
        }
        Coordinate[] coordinateArr2 = new Coordinate[i5];
        if (i5 != 0) {
            while (iClamp <= iClamp2) {
                coordinateArr2[i4] = coordinateArr[iClamp];
                iClamp++;
                i4++;
            }
        }
        return coordinateArr2;
    }

    public static boolean hasRepeatedOrInvalidPoints(Coordinate[] coordinateArr) {
        for (int i2 = 1; i2 < coordinateArr.length; i2++) {
            Coordinate coordinate = coordinateArr[i2];
            if (!Double.isFinite(coordinate.f9630x) || !Double.isFinite(coordinate.f9631y) || coordinateArr[i2 - 1].equals(coordinateArr[i2])) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasRepeatedPoints(Coordinate[] coordinateArr) {
        for (int i2 = 1; i2 < coordinateArr.length; i2++) {
            if (coordinateArr[i2 - 1].equals(coordinateArr[i2])) {
                return true;
            }
        }
        return false;
    }

    public static int increasingDirection(Coordinate[] coordinateArr) {
        for (int i2 = 0; i2 < coordinateArr.length / 2; i2++) {
            int iCompareTo = coordinateArr[i2].compareTo(coordinateArr[(coordinateArr.length - 1) - i2]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 1;
    }

    public static int indexOf(Coordinate coordinate, Coordinate[] coordinateArr) {
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            if (coordinate.equals(coordinateArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public static Coordinate[] intersection(Coordinate[] coordinateArr, Envelope envelope) {
        CoordinateList coordinateList = new CoordinateList();
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            Coordinate coordinate = coordinateArr[i2];
            envelope.getClass();
            double d2 = coordinate.f9630x;
            double d3 = coordinate.f9631y;
            if (!envelope.isNull() && d2 <= envelope.maxx && d2 >= envelope.minx && d3 <= envelope.maxy && d3 >= envelope.miny) {
                coordinateList.add(coordinateArr[i2], true);
            }
        }
        return coordinateList.toCoordinateArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEqualReversed(Coordinate[] coordinateArr, Coordinate[] coordinateArr2) {
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            if (coordinateArr[i2].compareTo(coordinateArr2[(coordinateArr.length - i2) - 1]) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isRing(Coordinate[] coordinateArr) {
        return coordinateArr.length >= 4 && coordinateArr[0].equals2D(coordinateArr[coordinateArr.length - 1]);
    }

    public static int measures(Coordinate[] coordinateArr) {
        if (coordinateArr == null || coordinateArr.length == 0) {
            return 0;
        }
        int iMax = 0;
        for (Coordinate coordinate : coordinateArr) {
            iMax = Math.max(iMax, Coordinates.measures(coordinate));
        }
        return iMax;
    }

    public static Coordinate minCoordinate(Coordinate[] coordinateArr) {
        Coordinate coordinate = null;
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            if (coordinate == null || coordinate.compareTo(coordinateArr[i2]) > 0) {
                coordinate = coordinateArr[i2];
            }
        }
        return coordinate;
    }

    public static Coordinate ptNotInList(Coordinate[] coordinateArr, Coordinate[] coordinateArr2) {
        for (Coordinate coordinate : coordinateArr) {
            if (indexOf(coordinate, coordinateArr2) < 0) {
                return coordinate;
            }
        }
        return null;
    }

    public static Coordinate[] removeNull(Coordinate[] coordinateArr) {
        int i2 = 0;
        for (Coordinate coordinate : coordinateArr) {
            if (coordinate != null) {
                i2++;
            }
        }
        Coordinate[] coordinateArr2 = new Coordinate[i2];
        if (i2 != 0) {
            int i3 = 0;
            for (Coordinate coordinate2 : coordinateArr) {
                if (coordinate2 != null) {
                    coordinateArr2[i3] = coordinate2;
                    i3++;
                }
            }
        }
        return coordinateArr2;
    }

    public static Coordinate[] removeRepeatedOrInvalidPoints(Coordinate[] coordinateArr) {
        if (!hasRepeatedOrInvalidPoints(coordinateArr)) {
            return coordinateArr;
        }
        CoordinateList coordinateList = new CoordinateList();
        for (int i2 = 0; i2 < coordinateArr.length; i2++) {
            Coordinate coordinate = coordinateArr[i2];
            if (Double.isFinite(coordinate.f9630x) && Double.isFinite(coordinate.f9631y)) {
                coordinateList.add(coordinateArr[i2], false);
            }
        }
        return coordinateList.toCoordinateArray();
    }

    public static Coordinate[] removeRepeatedPoints(Coordinate[] coordinateArr) {
        if (!hasRepeatedPoints(coordinateArr)) {
            return coordinateArr;
        }
        CoordinateList coordinateList = new CoordinateList();
        coordinateList.ensureCapacity(coordinateArr.length);
        for (Coordinate coordinate : coordinateArr) {
            coordinateList.add(coordinate, false);
        }
        return coordinateList.toCoordinateArray();
    }

    public static void reverse(Coordinate[] coordinateArr) {
        if (coordinateArr.length <= 1) {
            return;
        }
        int length = coordinateArr.length - 1;
        int i2 = length / 2;
        for (int i3 = 0; i3 <= i2; i3++) {
            Coordinate coordinate = coordinateArr[i3];
            int i4 = length - i3;
            coordinateArr[i3] = coordinateArr[i4];
            coordinateArr[i4] = coordinate;
        }
    }

    public static void scroll(Coordinate[] coordinateArr, int i2) {
        scroll(coordinateArr, i2, isRing(coordinateArr));
    }

    public static void scroll(Coordinate[] coordinateArr, int i2, boolean z2) {
        if (i2 <= 0) {
            return;
        }
        Coordinate[] coordinateArr2 = new Coordinate[coordinateArr.length];
        if (z2) {
            int length = coordinateArr.length - 1;
            int i3 = 0;
            while (i3 < length) {
                coordinateArr2[i3] = coordinateArr[(i2 + i3) % length];
                i3++;
            }
            coordinateArr2[i3] = coordinateArr2[0].copy();
        } else {
            System.arraycopy(coordinateArr, i2, coordinateArr2, 0, coordinateArr.length - i2);
            System.arraycopy(coordinateArr, 0, coordinateArr2, coordinateArr.length - i2, i2);
        }
        System.arraycopy(coordinateArr2, 0, coordinateArr, 0, coordinateArr.length);
    }

    public static void scroll(Coordinate[] coordinateArr, Coordinate coordinate) {
        scroll(coordinateArr, indexOf(coordinate, coordinateArr));
    }

    public static Coordinate[] toCoordinateArray(Collection collection) {
        return (Coordinate[]) collection.toArray(coordArrayType);
    }
}
