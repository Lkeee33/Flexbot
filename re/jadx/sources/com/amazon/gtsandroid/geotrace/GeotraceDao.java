package com.amazon.gtsandroid.geotrace;

import com.amazon.gtsandroid.model.GeotraceHistoryRecord;
import com.amazon.location.model.Location;
import com.amazon.rabbit.geotrace.DeviceStateEnum;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes24.dex */
public interface GeotraceDao {
    GeotraceHistoryRecord createGeoTraceHistoryRecord(String str, Location location, DeviceStateEnum deviceStateEnum);

    void deleteGeoTraceHistoryRecord(String str);

    void deleteGeoTraceHistoryRecords(Collection<String> collection);

    Map<String, GeotraceHistoryRecord> getGeoTraceHistoryRecords(int i2);

    Location getLastKnownLocation(String str);

    void updateUploadAttemptCountForGeoTraceHistoryRecord(String str, int i2);
}
