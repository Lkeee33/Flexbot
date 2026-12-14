package com.amazon.rabbit.android.bunny.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitProfileDelegate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/bunny/data/RabbitProfileDelegate;", "", "getRabbitAppVersion", "", "getRabbitAppFlavor", "getRabbitFlavor", "getRabbitAppLifecycleID", "getDriverType", "getTransporterId", "getDriverName", "getDriverEmailId", "getDriverPhoneNo", "getServiceAreaCode", "getPhoneMake", "getPhoneModel", "getPhoneOs", "getPhoneCarrier", "isDevicePowerSaveModeEnabled", "", "getTransporterCountry", "getVehicleServiceTier", "getRabbitDriverSessionId", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitProfileDelegate {
    String getDriverEmailId();

    String getDriverName();

    String getDriverPhoneNo();

    String getDriverType();

    String getPhoneCarrier();

    String getPhoneMake();

    String getPhoneModel();

    String getPhoneOs();

    String getRabbitAppFlavor();

    String getRabbitAppLifecycleID();

    String getRabbitAppVersion();

    String getRabbitDriverSessionId();

    String getRabbitFlavor();

    String getServiceAreaCode();

    String getTransporterCountry();

    String getTransporterId();

    String getVehicleServiceTier();

    boolean isDevicePowerSaveModeEnabled();
}
