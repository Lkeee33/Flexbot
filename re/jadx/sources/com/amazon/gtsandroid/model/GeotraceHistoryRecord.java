package com.amazon.gtsandroid.model;

import com.amazon.location.model.Location;
import com.amazon.rabbit.geotrace.DeviceStateEnum;
import com.google.common.base.Preconditions;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes24.dex */
public class GeotraceHistoryRecord {
    private final DeviceStateEnum deviceState;
    private final String geoTraceHistoryRecordId;
    private final Location location;
    private final String transporterId;
    private final int uploadAttemptCount;

    public GeotraceHistoryRecord(String str, String str2, Location location, int i2, DeviceStateEnum deviceStateEnum) {
        this.geoTraceHistoryRecordId = (String) Preconditions.checkNotNull(str, "geoTraceHistoryRecordId must be provided");
        this.transporterId = (String) Preconditions.checkNotNull(str2, "transporterId must be provided");
        this.location = (Location) Preconditions.checkNotNull(location, "location must be provided");
        this.uploadAttemptCount = i2;
        this.deviceState = deviceStateEnum;
    }

    public DeviceStateEnum getDeviceState() {
        return this.deviceState;
    }

    public String getGeoTraceHistoryRecordId() {
        return this.geoTraceHistoryRecordId;
    }

    public Location getLocation() {
        return this.location;
    }

    public String getTransporterId() {
        return this.transporterId;
    }

    public int getUploadAttemptCount() {
        return this.uploadAttemptCount;
    }

    public String toString() {
        return "GeotraceHistoryRecord{geoTraceHistoryRecordId='" + this.geoTraceHistoryRecordId + "', transporterId='" + this.transporterId + "', location=" + this.location + ", uploadAttemptCount=" + this.uploadAttemptCount + ", deviceState=" + this.deviceState + AbstractJsonLexerKt.END_OBJ;
    }
}
