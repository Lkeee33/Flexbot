package com.bugsnag.android;

import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: DeviceWithState.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class DeviceWithState extends Device {
    public final Long freeDisk;
    public final Long freeMemory;
    public final String orientation;
    public final Date time;

    public DeviceWithState(DeviceBuildInfo deviceBuildInfo, Boolean bool, String str, String str2, Long l2, Map<String, Object> map, Long l3, Long l4, String str3, Date date) {
        super(deviceBuildInfo, deviceBuildInfo.cpuAbis, bool, str, str2, l2, map);
        this.freeDisk = l3;
        this.freeMemory = l4;
        this.orientation = str3;
        this.time = date;
    }

    @Override // com.bugsnag.android.Device
    public final void serializeFields$bugsnag_android_core_release(JsonStream jsonStream) throws Throwable {
        super.serializeFields$bugsnag_android_core_release(jsonStream);
        jsonStream.name("freeDisk");
        jsonStream.value((Number) this.freeDisk);
        jsonStream.name("freeMemory");
        jsonStream.value((Number) this.freeMemory);
        jsonStream.name("orientation");
        jsonStream.value(this.orientation);
        Date date = this.time;
        if (date != null) {
            jsonStream.name(ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME);
            jsonStream.value(date);
        }
    }
}
