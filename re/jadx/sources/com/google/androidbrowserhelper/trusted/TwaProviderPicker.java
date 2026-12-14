package com.google.androidbrowserhelper.trusted;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsService;
import com.facebook.common.util.UriUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class TwaProviderPicker {
    private static final String TAG = "TWAProviderPicker";
    private static String sPackageNameForTesting;

    public static class Action {
        public final int launchMode;

        @Nullable
        public final String provider;

        public Action(int i2, @Nullable String str) {
            this.launchMode = i2;
            this.provider = str;
        }
    }

    private static Map<String, Integer> getLaunchModesForCustomTabsServices(PackageManager packageManager) {
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 64);
        HashMap map = new HashMap();
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            int i2 = 0;
            if (ChromeLegacyUtils.supportsTrustedWebActivities(packageManager, str)) {
                map.put(str, 0);
            } else {
                IntentFilter intentFilter = resolveInfo.filter;
                if (intentFilter != null && intentFilter.hasCategory(CustomTabsService.TRUSTED_WEB_ACTIVITY_CATEGORY)) {
                    i2 = 1;
                }
                map.put(str, Integer.valueOf(i2 ^ 1));
            }
        }
        return map;
    }

    public static Action pickProvider(PackageManager packageManager) {
        String str = null;
        Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts(UriUtil.HTTP_SCHEME, "", null));
        String str2 = sPackageNameForTesting;
        if (str2 != null) {
            data.setPackage(str2);
        }
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(data, 65536);
        listQueryIntentActivities.addAll(packageManager.queryIntentActivities(data, 131072));
        Map<String, Integer> launchModesForCustomTabsServices = getLaunchModesForCustomTabsServices(packageManager);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        String str3 = null;
        while (it.hasNext()) {
            String str4 = it.next().activityInfo.packageName;
            int iIntValue = launchModesForCustomTabsServices.containsKey(str4) ? launchModesForCustomTabsServices.get(str4).intValue() : 2;
            if (iIntValue == 0) {
                return new Action(0, str4);
            }
            if (iIntValue != 1) {
                if (iIntValue == 2 && str3 == null) {
                    str3 = str4;
                }
            } else if (str == null) {
                str = str4;
            }
        }
        return str != null ? new Action(1, str) : new Action(2, str3);
    }

    public static void restrictToPackageForTesting(@Nullable String str) {
        sPackageNameForTesting = str;
    }
}
