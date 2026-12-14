package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system;

import java.util.Locale;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface DeviceDetails {
    String carrier();

    Locale locale();

    String manufacturer();

    String model();

    String platform();

    String platformVersion();
}
