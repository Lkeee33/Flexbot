package com.amazon.rabbitkirchhoff.adapters;

import kotlin.Metadata;

/* JADX INFO: compiled from: UserMetadataAdapter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitkirchhoff/adapters/UserMetadataAdapter;", "", "getDeviceId", "", "getVehicleIdentificationNumber", "getOsVersion", "getPlatform", "getCurrentEnvironment", "getAppVersion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserMetadataAdapter {

    /* JADX INFO: compiled from: UserMetadataAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getAppVersion(UserMetadataAdapter userMetadataAdapter) {
            return UserMetadataAdapter.super.getAppVersion();
        }
    }

    default String getAppVersion() {
        return "DUMMY";
    }

    String getCurrentEnvironment();

    String getDeviceId();

    String getOsVersion();

    String getPlatform();

    String getVehicleIdentificationNumber();
}
