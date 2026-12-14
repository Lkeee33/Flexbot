package org.maplibre.geojson.shifter;

import java.util.List;
import org.maplibre.geojson.Point;

/* JADX INFO: loaded from: classes21.dex */
public interface CoordinateShifter {
    List<Double> shiftLonLat(double d2, double d3);

    List<Double> shiftLonLatAlt(double d2, double d3, double d4);

    List<Double> unshiftPoint(List<Double> list);

    List<Double> unshiftPoint(Point point);
}
