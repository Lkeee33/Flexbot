package com.amazon.device.crashmanager.ndk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes23.dex */
public class NDKCrashDetector {
    private static final String REVISION_PLACEHOLDER = "X";
    private static final String TAG = "NDKCrashDetector";
    private boolean isEnabled = false;

    public NDKCrashDetector() {
        System.loadLibrary("crashmanager-ndk");
    }

    private SystemProps getSystemProperties(Context context) {
        SystemProps systemProps = new SystemProps();
        systemProps.setBuildFingerPrint(Build.FINGERPRINT);
        systemProps.setOsBuildNumber(Build.VERSION.INCREMENTAL);
        systemProps.setHardware(Build.BOARD);
        systemProps.setRevision(REVISION_PLACEHOLDER);
        systemProps.setBootLoader(Build.BOOTLOADER);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w(TAG, "Package manager was null.");
                return null;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                systemProps.setVersion(packageInfo.versionName);
                return systemProps;
            }
            Log.w(TAG, "Package info was null for package: " + context.getPackageName());
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Error while capturing package details", e2);
            return systemProps;
        }
    }

    public static native void setupNDKCrash(String str, SystemProps systemProps);

    public void enableNDKCrash(Context context) {
        if (this.isEnabled) {
            return;
        }
        setupNDKCrash(context.getApplicationInfo().dataDir + "/files", getSystemProperties(context));
        this.isEnabled = true;
    }
}
