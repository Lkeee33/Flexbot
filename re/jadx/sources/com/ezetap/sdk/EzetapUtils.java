package com.ezetap.sdk;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Handler;
import com.eze.api.EzetapUserConfig;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class EzetapUtils {
    private static final String DEBUG_TAG = "EzeUtils";
    public static final String EZETAP_PACKAGE_ACTION = ".EZESERV";
    private static Handler eventHandler;

    public static String findTargetAppPackage(Intent intent, Activity activity) {
        List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            if (AppConstants.BASE_PACKAGE.equals(str) || AppConstants.BASE_PACKAGE_PLAY_STORE.equals(str)) {
                return str;
            }
        }
        return null;
    }

    private static String getBasewinDeviceName() {
        return Build.MODEL.equalsIgnoreCase("P2000L") ? "P2000L" : "";
    }

    public static String getDeviceType() {
        if (isPAXSoloDevice()) {
            return getPaxDeviceName();
        }
        if (isBasewinSoloDevice()) {
            return getBasewinDeviceName();
        }
        String str = Build.MODEL;
        if (str.equalsIgnoreCase("TPS900")) {
            return "TPS900";
        }
        return str.equalsIgnoreCase("P2lite") ? "P2lite" : "";
    }

    public static Handler getHandler() {
        return eventHandler;
    }

    private static String getPaxDeviceName() {
        String str = Build.MODEL;
        if (str.equalsIgnoreCase("A910")) {
            return "A910";
        }
        return str.equalsIgnoreCase("A920") ? "A920" : "";
    }

    public static int getVersionCode(Activity activity) {
        if (activity != null) {
            try {
                PackageInfo packageInfo = activity.getApplicationContext().getPackageManager().getPackageInfo(activity.getPackageName(), 0);
                if (packageInfo != null) {
                    return packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return 0;
    }

    public static String getVersionName(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = activity.getApplicationContext().getPackageManager().getPackageInfo(activity.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static boolean isAisinoSoloDevice() {
        String str = Build.MODEL;
        return str.equalsIgnoreCase("A90") || str.equalsIgnoreCase("A80");
    }

    private static boolean isBasewinSoloDevice() {
        return Build.MANUFACTURER.equalsIgnoreCase("basewin");
    }

    public static boolean isEzetapApplicationInstalled(Activity activity) {
        Intent intent = new Intent();
        if (!EzetapUserConfig.getPlayStoreHosting().booleanValue() || isSoloDevice()) {
            intent.setAction(AppConstants.BASE_PACKAGE + ".EZESERV");
        } else {
            intent.setAction(AppConstants.BASE_PACKAGE_PLAY_STORE + ".EZESERV");
        }
        intent.addCategory("android.intent.category.DEFAULT");
        return findTargetAppPackage(intent, activity) != null;
    }

    private static boolean isPAXSoloDevice() {
        return Build.MANUFACTURER.equalsIgnoreCase("PAX");
    }

    public static boolean isSoloDevice() {
        return isPAXSoloDevice() || isBasewinSoloDevice() || isTelpoSoloDevice() || isAisinoSoloDevice() || isVerifoneSoloDevice();
    }

    private static boolean isTelpoSoloDevice() {
        return Build.MODEL.equalsIgnoreCase("TPS900");
    }

    private static boolean isVerifoneSoloDevice() {
        return Build.MODEL.equalsIgnoreCase("X990");
    }

    public static void setHandler(Handler handler) {
        eventHandler = handler;
    }
}
