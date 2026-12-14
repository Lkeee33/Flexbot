package com.amazon.device.crashmanager;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda6;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.eze.api.EzeAPIConstants;
import java.io.File;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class DeviceDetailsCollector {
    private static final String[] ROOT_INDICATORS = {"/system/xbin/su", "/system/bin/su", "/system/app/Superuser.apk", "/system/app/SuperSU.apk", "/system/app/Superuser", "/system/app/SuperSU", "/system/xbin/daemonsu", "/su/bin"};
    private static final String TAG = "DeviceDetailsCollector";

    private DeviceDetailsCollector() {
    }

    public static void collect(Context context, Map<String, String> map) {
        map.put("deviceManufacturer", Build.MANUFACTURER);
        map.put("hardwareModel", Build.MODEL);
        map.put("deviceBoard", Build.BOARD);
        map.put("deviceBrand", Build.BRAND);
        map.put("buildDisplayId", Build.DISPLAY);
        map.put(DeviceInformationInspector.BUILD_ID, Build.ID);
        map.put(EzeAPIConstants.KEY_PRODUCT_NAME, Build.PRODUCT);
        map.put("buildUser", Build.USER);
        map.put(DeviceInformationInspector.OS_VERSION, Build.VERSION.RELEASE);
        map.put("androidBuildVersion", Build.VERSION.INCREMENTAL);
        map.put("androidApiLevel", String.valueOf(Build.VERSION.SDK_INT));
        map.put("freeDiskSpaceBytes", getFreeDiskSpace());
        map.put("totalDiskSpaceBytes", getTotalDiskSpace());
        map.put("connectionType", getNetworkAccess(context));
        map.put("carrierName", getCarrierName(context));
        map.put("deviceLocale", getLocale());
        map.put(MetricsConfiguration.DEVICE_LANGUAGE, getDeviceLanguage());
        map.put("isRooted", isRooted());
        map.put(DeviceInformationInspector.IS_EMULATOR, String.valueOf(isEmulator()));
        collectBatteryDetails(context, map);
        collectScreenDetails(context, map);
        collectMemoryDetails(context, map);
    }

    private static void collectBatteryDetails(Context context, Map<String, String> map) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                map.put("batteryLevel", getBatteryLevel(intentRegisterReceiver));
                map.put("isCharging", isCharging(intentRegisterReceiver));
            }
        } catch (Exception unused) {
            Log.e(TAG, "Unable to collect Battery details");
        }
    }

    private static void collectMemoryDetails(Context context, Map<String, String> map) {
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    map.put("freeMemoryBytes", Long.toString(memoryInfo.availMem));
                    map.put("totalMemoryBytes", Long.toString(memoryInfo.totalMem));
                    map.put("lowMemory", Boolean.toString(memoryInfo.lowMemory));
                    map.put("memLowThreshold", Long.toString(memoryInfo.threshold));
                }
            } catch (Exception e2) {
                Log.e(TAG, "collectMemoryDetails: " + e2.getMessage());
            }
        }
    }

    private static void collectScreenDetails(Context context, Map<String, String> map) {
        DisplayMetrics displayMetrics;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            map.put("screenDensity", String.valueOf(displayMetrics.density));
            map.put("screenDensityDpi", String.valueOf(displayMetrics.densityDpi));
            map.put("screenResolution", getScreenResolution(displayMetrics));
        }
        map.put("orientation", getDeviceOrientation(context));
    }

    private static String getBatteryLevel(Intent intent) {
        return String.valueOf((int) ((intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1)));
    }

    private static String getCarrierName(Context context) {
        String str = "Unknown";
        try {
            String networkOperatorName = ((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE)).getNetworkOperatorName();
            if (networkOperatorName == null) {
                return networkOperatorName;
            }
            try {
                return networkOperatorName.trim().length() > 0 ? networkOperatorName : "Unknown";
            } catch (Exception unused) {
                str = networkOperatorName;
                Log.w(TAG, "Unable to get carrier name");
                return str;
            }
        } catch (Exception unused2) {
        }
    }

    private static String getDeviceLanguage() {
        return Locale.getDefault().getLanguage();
    }

    private static String getDeviceOrientation(Context context) {
        Resources resources = context.getResources();
        if (resources == null || resources.getConfiguration() == null) {
            return "Unknown";
        }
        return 2 == resources.getConfiguration().orientation ? "landscape" : "portrait";
    }

    private static String getFreeDiskSpace() {
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Exception e2) {
            Log.e(TAG, "Unable to get available disk space", e2);
            availableBlocks = -1;
        }
        return Long.toString(availableBlocks);
    }

    private static String getLocale() {
        return Locale.getDefault().toString();
    }

    private static String getNetworkAccess(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                return "Unknown";
            }
            if (activeNetworkInfo.getType() == 1) {
                return "wifi";
            }
            return activeNetworkInfo.getType() == 9 ? "ethernet" : "cellular";
        } catch (Exception unused) {
            Log.w(TAG, "Unable to get network access information check for 'android.permission.ACCESS_NETWORK_STATE' permission");
            return "Unknown";
        }
    }

    private static String getScreenResolution(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return "Unknown";
        }
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        Locale locale = Locale.US;
        return Transition$$ExternalSyntheticLambda6.m(iMax, iMin, "x");
    }

    private static String getTotalDiskSpace() {
        long blockCount;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Exception e2) {
            Log.e(TAG, "Unable to get total disk space", e2);
            blockCount = -1;
        }
        return Long.toString(blockCount);
    }

    private static String isCharging(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return String.valueOf(intExtra == 2 || intExtra == 5);
    }

    private static boolean isEmulator() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT);
    }

    private static String isRooted() {
        String str = Build.TAGS;
        boolean z2 = false;
        boolean z3 = str != null && str.contains("test-keys");
        try {
            for (String str2 : ROOT_INDICATORS) {
                if (new File(str2).exists()) {
                    z3 = true;
                }
            }
            z2 = z3;
        } catch (Exception unused) {
        }
        return String.valueOf(z2);
    }
}
