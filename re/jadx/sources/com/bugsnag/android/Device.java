package com.bugsnag.android;

import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.eze.api.EzeAPIConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Device.kt */
/* JADX INFO: loaded from: classes27.dex */
public class Device implements JsonStream.Streamable {
    public final String[] cpuAbi;
    public final String id;
    public final Boolean jailbroken;
    public final String locale;
    public final String manufacturer;
    public final String model;
    public final String osVersion;
    public final LinkedHashMap runtimeVersions;
    public final Long totalMemory;

    public Device(DeviceBuildInfo deviceBuildInfo, String[] strArr, Boolean bool, String str, String str2, Long l2, Map<String, Object> map) {
        LinkedHashMap linkedHashMap;
        this.cpuAbi = strArr;
        this.jailbroken = bool;
        this.id = str;
        this.locale = str2;
        this.totalMemory = l2;
        this.manufacturer = deviceBuildInfo.manufacturer;
        this.model = deviceBuildInfo.model;
        this.osVersion = deviceBuildInfo.osVersion;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        } else {
            linkedHashMap = null;
        }
        this.runtimeVersions = linkedHashMap;
    }

    public void serializeFields$bugsnag_android_core_release(JsonStream jsonStream) throws Throwable {
        jsonStream.name("cpuAbi");
        jsonStream.value(this.cpuAbi);
        jsonStream.name("jailbroken");
        jsonStream.value(this.jailbroken);
        jsonStream.name("id");
        jsonStream.value(this.id);
        jsonStream.name("locale");
        jsonStream.value(this.locale);
        jsonStream.name(EzeAPIConstants.KEY_MANUFACTURER);
        jsonStream.value(this.manufacturer);
        jsonStream.name("model");
        jsonStream.value(this.model);
        jsonStream.name("osName");
        jsonStream.value("android");
        jsonStream.name(DeviceInformationInspector.OS_VERSION);
        jsonStream.value(this.osVersion);
        jsonStream.name("runtimeVersions");
        jsonStream.value(this.runtimeVersions);
        jsonStream.name("totalMemory");
        jsonStream.value((Number) this.totalMemory);
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        serializeFields$bugsnag_android_core_release(jsonStream);
        jsonStream.endObject();
    }
}
