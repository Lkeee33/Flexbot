package org.locationtech.jts.geom;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes21.dex */
public class CoordinateList extends ArrayList<Coordinate> {
    private static final Coordinate[] coordArrayType = new Coordinate[0];
    private static final long serialVersionUID = -1626110935756089896L;

    public final void add(Coordinate coordinate, boolean z2) {
        if (z2 || size() < 1 || !get(size() - 1).equals2D(coordinate)) {
            super.add(coordinate);
        }
    }

    @Override // java.util.ArrayList
    public final Object clone() {
        CoordinateList coordinateList = (CoordinateList) super.clone();
        for (int i2 = 0; i2 < size(); i2++) {
            coordinateList.add(i2, (Coordinate) get(i2).clone());
        }
        return coordinateList;
    }

    public final Coordinate[] toCoordinateArray() {
        return (Coordinate[]) toArray(coordArrayType);
    }
}
