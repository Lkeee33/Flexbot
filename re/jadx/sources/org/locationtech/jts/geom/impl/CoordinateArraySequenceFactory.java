package org.locationtech.jts.geom.impl;

import java.io.Serializable;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateArrays;
import org.locationtech.jts.geom.CoordinateSequenceFactory;
import org.locationtech.jts.geom.Coordinates;

/* JADX INFO: loaded from: classes21.dex */
public final class CoordinateArraySequenceFactory implements CoordinateSequenceFactory, Serializable {
    private static final CoordinateArraySequenceFactory instanceObject = new CoordinateArraySequenceFactory();
    private static final long serialVersionUID = -4099577099607551657L;

    private CoordinateArraySequenceFactory() {
    }

    public static CoordinateArraySequenceFactory instance() {
        return instanceObject;
    }

    public final CoordinateArraySequence create(int i2, int i3) {
        if (i3 > 3) {
            i3 = 3;
        }
        if (i3 < 2) {
            i3 = 2;
        }
        CoordinateArraySequence coordinateArraySequence = new CoordinateArraySequence();
        coordinateArraySequence.dimension = 3;
        coordinateArraySequence.measures = 0;
        coordinateArraySequence.coordinates = new Coordinate[i2];
        coordinateArraySequence.dimension = i3;
        for (int i4 = 0; i4 < i2; i4++) {
            coordinateArraySequence.coordinates[i4] = Coordinates.create(i3);
        }
        return coordinateArraySequence;
    }

    public final CoordinateArraySequence create(int i2, int i3, int i4) {
        int i5 = i3 - i4;
        if (i4 > 1) {
            i4 = 1;
        }
        if (i5 > 3) {
            i5 = 3;
        }
        if (i5 < 2) {
            i5 = 2;
        }
        CoordinateArraySequence coordinateArraySequence = new CoordinateArraySequence();
        coordinateArraySequence.dimension = 3;
        coordinateArraySequence.measures = 0;
        coordinateArraySequence.coordinates = new Coordinate[i2];
        coordinateArraySequence.dimension = i5 + i4;
        coordinateArraySequence.measures = i4;
        for (int i6 = 0; i6 < i2; i6++) {
            coordinateArraySequence.coordinates[i6] = Coordinates.create(coordinateArraySequence.dimension, coordinateArraySequence.measures);
        }
        return coordinateArraySequence;
    }

    public final CoordinateArraySequence create(Coordinate[] coordinateArr) {
        return new CoordinateArraySequence(coordinateArr, CoordinateArrays.dimension(coordinateArr), CoordinateArrays.measures(coordinateArr));
    }
}
