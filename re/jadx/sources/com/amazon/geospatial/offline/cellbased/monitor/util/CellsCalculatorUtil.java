package com.amazon.geospatial.offline.cellbased.monitor.util;

import androidx.annotation.VisibleForTesting;
import com.amazon.geospatial.itinerary.model.Stop;
import com.amazon.geospatial.offline.cellbased.cellmodels.Cell;
import com.amazon.location.model.Geocode;
import com.amazon.location.model.GeocodeType;
import com.amazon.location.model.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: CellsCalculatorUtil.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/monitor/util/CellsCalculatorUtil;", "", "<init>", "()V", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CellsCalculatorUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CellsCalculatorUtil.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\nJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0007J*\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f0\u001c2\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\nJ\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\nJ\u0018\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\nJ\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0015J \u0010%\u001a\u0004\u0018\u00010\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006'"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/monitor/util/CellsCalculatorUtil$Companion;", "", "<init>", "()V", "getXYCell", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "lat", "", "lon", "zoom", "", "getCellBounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "cell", "getCellIdsFromDriverLocation", "", "currentLocation", "Lcom/amazon/location/model/Location;", "radius", "getLatLngBounds", "latLongList", "", "Lcom/amazon/location/model/geofence/LatLng;", "getLatLongList", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/geospatial/itinerary/model/Stop;", "driverLocation", "getCellsFromBoundingBox", "Lkotlin/Pair;", "latLngBounds", "cellBuffer", "getCellCountFromBoundingBox", "", "getBoundsFromBoundingBox", "getCellsFromCellIDs", "cellIDs", "", "getBoundingBoxFromRoute", "getCurrentLocationCell", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LatLngBounds getBoundsFromBoundingBox$default(Companion companion, LatLngBounds latLngBounds, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return companion.getBoundsFromBoundingBox(latLngBounds, i2);
        }

        public static /* synthetic */ long getCellCountFromBoundingBox$default(Companion companion, LatLngBounds latLngBounds, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return companion.getCellCountFromBoundingBox(latLngBounds, i2);
        }

        public static /* synthetic */ Set getCellIdsFromDriverLocation$default(Companion companion, Location location, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 1;
            }
            return companion.getCellIdsFromDriverLocation(location, i2);
        }

        public static /* synthetic */ Pair getCellsFromBoundingBox$default(Companion companion, LatLngBounds latLngBounds, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return companion.getCellsFromBoundingBox(latLngBounds, i2);
        }

        public static /* synthetic */ Cell getXYCell$default(Companion companion, double d2, double d3, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i2 = 14;
            }
            return companion.getXYCell(d2, d3, i2);
        }

        public final LatLngBounds getBoundingBoxFromRoute(List<Stop> stops, Location driverLocation) {
            Intrinsics.checkNotNullParameter(stops, "stops");
            return getLatLngBounds(getLatLongList(stops, driverLocation));
        }

        public final LatLngBounds getBoundsFromBoundingBox(LatLngBounds latLngBounds, int cellBuffer) {
            Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
            Cell xYCell$default = getXYCell$default(this, latLngBounds.getSouthwest().getLatitude(), latLngBounds.getSouthwest().getLongitude(), 0, 4, null);
            Cell xYCell$default2 = getXYCell$default(this, latLngBounds.getNortheast().getLatitude(), latLngBounds.getNortheast().getLongitude(), 0, 4, null);
            return new LatLngBounds(getCellBounds(new Cell(xYCell$default.getX() - cellBuffer, xYCell$default.getY() + cellBuffer, 0, 4, null)).getSouthwest(), getCellBounds(new Cell(xYCell$default2.getX() + cellBuffer, xYCell$default2.getY() - cellBuffer, 0, 4, null)).getNortheast());
        }

        public final LatLngBounds getCellBounds(Cell cell) {
            Intrinsics.checkNotNullParameter(cell, "cell");
            double dPow = Math.pow(2.0d, cell.getZoom());
            double d2 = 1;
            return new LatLngBounds(new LatLng(Math.toDegrees(Math.atan(Math.sinh((d2 - (((double) ((cell.getY() + 1) * 2)) / dPow)) * 3.141592653589793d))), ((((double) cell.getX()) / dPow) * 360.0d) - 180.0d), new LatLng(Math.toDegrees(Math.atan(Math.sinh((d2 - (((double) (cell.getY() * 2)) / dPow)) * 3.141592653589793d))), ((((double) (cell.getX() + 1)) / dPow) * 360.0d) - 180.0d));
        }

        public final long getCellCountFromBoundingBox(LatLngBounds latLngBounds, int cellBuffer) {
            Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
            Cell xYCell$default = getXYCell$default(this, latLngBounds.getSouthwest().getLatitude(), latLngBounds.getSouthwest().getLongitude(), 0, 4, null);
            Cell xYCell$default2 = getXYCell$default(this, latLngBounds.getNortheast().getLatitude(), latLngBounds.getNortheast().getLongitude(), 0, 4, null);
            return ((long) RangesKt___RangesKt.coerceAtLeast(((xYCell$default2.getX() + cellBuffer) - (xYCell$default.getX() - cellBuffer)) + 1, 0)) * ((long) RangesKt___RangesKt.coerceAtLeast(((xYCell$default.getY() + cellBuffer) - (xYCell$default2.getY() - cellBuffer)) + 1, 0));
        }

        public final Set<Cell> getCellIdsFromDriverLocation(Location currentLocation, int radius) {
            Intrinsics.checkNotNullParameter(currentLocation, "currentLocation");
            Cell xYCell$default = getXYCell$default(this, currentLocation.getLatitude(), currentLocation.getLongitude(), 0, 4, null);
            IntRange intRange = new IntRange(xYCell$default.getX() - radius, xYCell$default.getX() + radius, 1);
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                IntRange intRange2 = new IntRange(xYCell$default.getY() - radius, xYCell$default.getY() + radius, 1);
                ArrayList arrayList2 = new ArrayList();
                Iterator<Integer> it2 = intRange2.iterator();
                while (it2.hasNext()) {
                    int iNextInt2 = ((IntIterator) it2).nextInt();
                    Cell cell = (iNextInt <= 0 || iNextInt2 <= 0) ? null : new Cell(iNextInt, iNextInt2, 0, 4, null);
                    if (cell != null) {
                        arrayList2.add(cell);
                    }
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList);
        }

        public final Pair<LatLngBounds, Set<Cell>> getCellsFromBoundingBox(LatLngBounds latLngBounds, int cellBuffer) {
            Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
            Cell xYCell$default = getXYCell$default(this, latLngBounds.getSouthwest().getLatitude(), latLngBounds.getSouthwest().getLongitude(), 0, 4, null);
            Cell xYCell$default2 = getXYCell$default(this, latLngBounds.getNortheast().getLatitude(), latLngBounds.getNortheast().getLongitude(), 0, 4, null);
            Cell cell = new Cell(xYCell$default.getX() - cellBuffer, xYCell$default2.getY() - cellBuffer, 0, 4, null);
            Cell cell2 = new Cell(xYCell$default2.getX() + cellBuffer, xYCell$default.getY() + cellBuffer, 0, 4, null);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int x2 = cell.getX();
            int x3 = cell2.getX();
            if (x2 <= x3) {
                int i2 = x2;
                while (true) {
                    int y2 = cell.getY();
                    int y3 = cell2.getY();
                    if (y2 <= y3) {
                        int i3 = y2;
                        while (true) {
                            linkedHashSet.add(new Cell(i2, i3, 0, 4, null));
                            if (i3 == y3) {
                                break;
                            }
                            i3++;
                        }
                    }
                    if (i2 == x3) {
                        break;
                    }
                    i2++;
                }
            }
            return new Pair<>(getBoundsFromBoundingBox(latLngBounds, cellBuffer), linkedHashSet);
        }

        public final List<Cell> getCellsFromCellIDs(List<String> cellIDs) {
            Intrinsics.checkNotNullParameter(cellIDs, "cellIDs");
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = cellIDs.iterator();
            while (it.hasNext()) {
                arrayList.add(new Cell(it.next()));
            }
            return arrayList;
        }

        public final Cell getCurrentLocationCell(Location currentLocation) {
            Intrinsics.checkNotNullParameter(currentLocation, "currentLocation");
            return getXYCell$default(this, currentLocation.getLatitude(), currentLocation.getLongitude(), 0, 4, null);
        }

        @VisibleForTesting
        public final LatLngBounds getLatLngBounds(List<LatLng> latLongList) {
            Intrinsics.checkNotNullParameter(latLongList, "latLongList");
            if (latLongList.isEmpty()) {
                return null;
            }
            List<LatLng> list = latLongList;
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                double latitude = ((LatLng) next).getLatitude();
                do {
                    Object next2 = it.next();
                    double latitude2 = ((LatLng) next2).getLatitude();
                    if (Double.compare(latitude, latitude2) > 0) {
                        next = next2;
                        latitude = latitude2;
                    }
                } while (it.hasNext());
            }
            LatLng latLng = (LatLng) next;
            double latitude3 = latLng != null ? latLng.getLatitude() : 0.0d;
            Iterator<T> it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next3 = it2.next();
            if (it2.hasNext()) {
                double longitude = ((LatLng) next3).getLongitude();
                do {
                    Object next4 = it2.next();
                    double longitude2 = ((LatLng) next4).getLongitude();
                    if (Double.compare(longitude, longitude2) > 0) {
                        next3 = next4;
                        longitude = longitude2;
                    }
                } while (it2.hasNext());
            }
            LatLng latLng2 = (LatLng) next3;
            double longitude3 = latLng2 != null ? latLng2.getLongitude() : 0.0d;
            Iterator<T> it3 = list.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next5 = it3.next();
            if (it3.hasNext()) {
                double latitude4 = ((LatLng) next5).getLatitude();
                do {
                    Object next6 = it3.next();
                    double latitude5 = ((LatLng) next6).getLatitude();
                    if (Double.compare(latitude4, latitude5) < 0) {
                        next5 = next6;
                        latitude4 = latitude5;
                    }
                } while (it3.hasNext());
            }
            LatLng latLng3 = (LatLng) next5;
            double latitude6 = latLng3 != null ? latLng3.getLatitude() : 0.0d;
            Iterator<T> it4 = list.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next7 = it4.next();
            if (it4.hasNext()) {
                double longitude4 = ((LatLng) next7).getLongitude();
                do {
                    Object next8 = it4.next();
                    double longitude5 = ((LatLng) next8).getLongitude();
                    if (Double.compare(longitude4, longitude5) < 0) {
                        next7 = next8;
                        longitude4 = longitude5;
                    }
                } while (it4.hasNext());
            }
            LatLng latLng4 = (LatLng) next7;
            return new LatLngBounds(new LatLng(latitude3, longitude3), new LatLng(latitude6, latLng4 != null ? latLng4.getLongitude() : 0.0d));
        }

        @VisibleForTesting
        public final List<LatLng> getLatLongList(List<Stop> stops, Location driverLocation) {
            Object next;
            Geocode geocode;
            Intrinsics.checkNotNullParameter(stops, "stops");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stops.iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((Stop) it.next()).getAddress().getGeocodes().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    geocode = (Geocode) next;
                    if (Intrinsics.areEqual(geocode.getType(), GeocodeType.DELIVERY_POINT.getValue())) {
                        break;
                    }
                } while (!Intrinsics.areEqual(geocode.getType(), GeocodeType.DELIVERY_POINT_2.getValue()));
                Geocode geocode2 = (Geocode) next;
                if (geocode2 != null) {
                    arrayList.add(new LatLng(geocode2.getLatitude(), geocode2.getLongitude()));
                }
            }
            if (driverLocation != null) {
                LatLng latLng = new LatLng(driverLocation.getLatitude(), driverLocation.getLongitude());
                if (!arrayList.contains(latLng)) {
                    arrayList.add(latLng);
                }
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }

        @VisibleForTesting
        public final Cell getXYCell(double lat, double lon, int zoom) {
            int iFloor;
            double radians = Math.toRadians(lat);
            int i2 = 1 << zoom;
            double d2 = i2;
            int iFloor2 = (int) Math.floor(((lon + ((double) 180)) / ((double) 360)) * d2);
            if (Math.cos(radians) > 0.0d) {
                iFloor = (int) Math.floor(((1.0d - (Math.log(Math.tan(radians) + (((double) 1) / Math.cos(radians))) / 3.141592653589793d)) * d2) / ((double) 2));
            } else {
                iFloor = 0;
            }
            if (iFloor2 < 0) {
                iFloor2 = 0;
            }
            if (iFloor2 >= i2) {
                iFloor2 = i2 - 1;
            }
            int i3 = iFloor2;
            int i4 = iFloor >= 0 ? iFloor : 0;
            if (i4 >= i2) {
                i4 = i2 - 1;
            }
            return new Cell(i3, i4, 0, 4, null);
        }
    }

    @Inject
    public CellsCalculatorUtil() {
    }
}
