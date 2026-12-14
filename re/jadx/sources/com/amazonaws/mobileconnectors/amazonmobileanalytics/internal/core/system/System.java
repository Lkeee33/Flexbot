package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface System {
    AppDetails getAppDetails();

    Connectivity getConnectivity();

    DeviceDetails getDeviceDetails();

    FileManager getFileManager();

    Preferences getPreferences();
}
