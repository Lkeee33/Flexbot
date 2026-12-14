package com.amazon.switchyard.mads.sdk.downloader;

import android.os.Build;
import com.amazon.switchyard.logging.javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class BuildManufacturerAccessor {
    private static final String SAMSUNG_DEVICE_NAME = "samsung";

    @Inject
    public BuildManufacturerAccessor() {
    }

    public static boolean isDeviceSamsung(BuildManufacturerAccessor buildManufacturerAccessor) {
        return buildManufacturerAccessor.getBuildManufacturer().toLowerCase().contains(SAMSUNG_DEVICE_NAME);
    }

    public String getBuildManufacturer() {
        return Build.MANUFACTURER;
    }
}
