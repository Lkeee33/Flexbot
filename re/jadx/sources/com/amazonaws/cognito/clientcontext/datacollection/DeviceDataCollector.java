package com.amazonaws.cognito.clientcontext.datacollection;

import a.C0742g$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.Display;
import android.view.WindowManager;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
public class DeviceDataCollector extends DataCollector {
    protected static final String LOCAL_STORAGE_DEVICE_ID_KEY = "CognitoDeviceId";
    protected static final String LOCAL_STORAGE_PATH = "AWS.Cognito.ContextData";
    private static final String PLATFORM = "ANDROID";

    private Display getDisplay(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    private String getTimezoneOffset() {
        int rawOffset = getTimezone().getRawOffset();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j2 = rawOffset;
        long hours = timeUnit.toHours(j2);
        return (hours < 0 ? "-" : "").concat(String.format(Locale.US, "%02d:%02d", Long.valueOf(Math.abs(hours)), Long.valueOf(timeUnit.toMinutes(j2) - TimeUnit.HOURS.toMinutes(hours))));
    }

    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    public Map<String, String> collect(Context context) {
        HashMap map = new HashMap();
        map.put(DataRecordKey.TIMEZONE, getTimezoneOffset());
        map.put(DataRecordKey.PLATFORM, "ANDROID");
        map.put(DataRecordKey.THIRD_PARTY_DEVICE_AGENT, getThirdPartyDeviceAgent());
        map.put(DataRecordKey.DEVICE_AGENT, getCognitoDeviceAgent(context));
        map.put(DataRecordKey.DEVICE_LANGUAGE, getLanguage());
        Display display = getDisplay(context);
        map.put(DataRecordKey.DEVICE_HEIGHT, String.valueOf(display.getHeight()));
        map.put(DataRecordKey.DEVICE_WIDTH, String.valueOf(display.getWidth()));
        return map;
    }

    public String getCognitoDeviceAgent(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(LOCAL_STORAGE_PATH, 0);
        if (sharedPreferences == null) {
            return null;
        }
        String string = sharedPreferences.getString(LOCAL_STORAGE_DEVICE_ID_KEY, null);
        if (string != null) {
            return string;
        }
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(UUID.randomUUID().toString(), ":");
        sbM.append(new Date().getTime());
        String string2 = sbM.toString();
        Z$$ExternalSyntheticOutline0.m(sharedPreferences, LOCAL_STORAGE_DEVICE_ID_KEY, string2);
        return string2;
    }

    public String getLanguage() {
        return Locale.getDefault().toString();
    }

    public String getThirdPartyDeviceAgent() {
        return "android_id";
    }

    public TimeZone getTimezone() {
        return TimeZone.getDefault();
    }
}
