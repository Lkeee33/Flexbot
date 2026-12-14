package com.amazon.weblab.mobile.experimental;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes18.dex */
public enum PlatformWeblabs {
    MBM_MINERVA("WEBLAB_MWC_DROID_MINERVA_628822", "C", false),
    MBM_V2_CLIENT("MBM_ANDROID_V2_CLIENT_1083093", "C", false),
    MBM_AUTOMATION("MWC_UI_AUTOMATION_522952", C_CLIENT, false);

    public static final String C = "C";
    public static final String C_CLIENT = "C_Client";
    public static final String T1 = "T1";
    public static final String T2 = "T2";
    public static final String T3 = "T3";
    public static final String T4 = "T4";
    public static final String T5 = "T5";
    private static final Set<String> mWeblabNames = new HashSet();
    private String mDefaultTreatment;
    private final boolean mUpdateOnlyOnce;
    private String mWeblabName;

    static {
        for (PlatformWeblabs platformWeblabs : values()) {
            mWeblabNames.add(platformWeblabs.getWeblabName());
        }
    }

    PlatformWeblabs(String str, String str2, boolean z2) {
        this.mWeblabName = str;
        this.mDefaultTreatment = str2;
        this.mUpdateOnlyOnce = z2;
    }

    public static boolean contains(String str) {
        return mWeblabNames.contains(str);
    }

    public String getDefaultTreatment() {
        return this.mDefaultTreatment;
    }

    public String getWeblabName() {
        return this.mWeblabName;
    }

    public boolean isUpdateOnlyOnce() {
        return this.mUpdateOnlyOnce;
    }
}
