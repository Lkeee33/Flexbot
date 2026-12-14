package com.amazon.minerva.client.common.api;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.minerva.client.common.internal.util.DevicePlatformIdentifierUtil;

/* JADX INFO: loaded from: classes26.dex */
public class MinervaVersionChecker {
    private static volatile MinervaVersionChecker sMinervaVersionCheckerInstance;
    private DevicePlatformIdentifierUtil mDevicePlatformIdentifierUtil = DevicePlatformIdentifierUtil.getInstance();
    private PackageManager mPackageManager;

    private MinervaVersionChecker(Context context) {
        this.mPackageManager = context.getPackageManager();
    }

    public static MinervaVersionChecker getInstance(Context context) {
        if (sMinervaVersionCheckerInstance == null) {
            synchronized (MinervaVersionChecker.class) {
                try {
                    if (sMinervaVersionCheckerInstance == null) {
                        sMinervaVersionCheckerInstance = new MinervaVersionChecker(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sMinervaVersionCheckerInstance;
    }

    public boolean isVersionSupported(MinervaVersion minervaVersion) {
        if (this.mDevicePlatformIdentifierUtil.isDevicePlatformFireOS()) {
            return this.mPackageManager.hasSystemFeature("com.fireos.sdk.minerva") && this.mPackageManager.hasSystemFeature("com.fireos.sdk.minerva", minervaVersion.getVersionNumber());
        }
        return true;
    }
}
