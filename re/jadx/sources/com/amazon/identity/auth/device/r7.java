package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class r7 {
    public static Boolean a(Context context, String str, String str2) {
        Bundle bundle = null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo == null) {
                o7.d("MetaDataUtils", "Could not get application meta data for installed package.");
            } else {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            o7.a("MetaDataUtils", "Could not get meta data for the application", e2);
        }
        return bundle == null ? Boolean.FALSE : Boolean.valueOf(bundle.getBoolean(str2, false));
    }

    public static String b(Context context, String str, String str2) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo == null) {
                o7.d("MetaDataUtils", "Could not get application meta data for installed package.");
                bundle = null;
            } else {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            o7.a("MetaDataUtils", "Could not get meta data for the application", e2);
        }
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str2);
    }
}
