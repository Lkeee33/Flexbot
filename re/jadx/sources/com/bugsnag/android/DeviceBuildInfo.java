package com.bugsnag.android;

/* JADX INFO: compiled from: DeviceBuildInfo.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class DeviceBuildInfo {
    public static final Companion Companion = new Companion(0);
    public final Integer apiLevel;
    public final String brand;
    public final String[] cpuAbis;
    public final String fingerprint;
    public final String manufacturer;
    public final String model;
    public final String osBuild;
    public final String osVersion;
    public final String tags;

    /* JADX INFO: compiled from: DeviceBuildInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/DeviceBuildInfo$Companion;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DeviceBuildInfo(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String[] strArr) {
        this.manufacturer = str;
        this.model = str2;
        this.osVersion = str3;
        this.apiLevel = num;
        this.osBuild = str4;
        this.fingerprint = str5;
        this.tags = str6;
        this.brand = str7;
        this.cpuAbis = strArr;
    }
}
