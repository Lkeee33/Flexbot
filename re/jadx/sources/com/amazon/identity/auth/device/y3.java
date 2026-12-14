package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3018a;

    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0022, B:14:0x002b, B:15:0x0038, B:17:0x003e, B:19:0x005b, B:20:0x0063, B:22:0x0069, B:61:0x00ff, B:23:0x006d, B:25:0x0074, B:26:0x007e, B:28:0x0084, B:46:0x00c3, B:48:0x00c9, B:31:0x0095, B:32:0x0099, B:34:0x009f, B:37:0x00aa, B:39:0x00b0, B:42:0x00b7, B:49:0x00cc, B:51:0x00d4, B:52:0x00d9, B:54:0x00e1, B:55:0x00e6, B:57:0x00ee, B:58:0x00f3, B:60:0x00fb, B:45:0x00bc), top: B:68:0x0003, inners: #0 }] */
    public static synchronized String a(Context context) {
        try {
            String str = f3018a;
            if (str != null) {
                return str;
            }
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.amazon-customtabtest.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            String str2 = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                Intent intent2 = new Intent();
                intent2.setAction(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                if (packageManager.resolveService(intent2, 0) != null) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
            if (arrayList.isEmpty()) {
                f3018a = null;
            } else if (arrayList.size() == 1) {
                f3018a = (String) arrayList.get(0);
            } else if (!TextUtils.isEmpty(str2)) {
                try {
                    List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                    if (listQueryIntentActivities2.size() != 0) {
                        Iterator<ResolveInfo> it = listQueryIntentActivities2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ResolveInfo next = it.next();
                                IntentFilter intentFilter = next.filter;
                                if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && next.activityInfo != null) {
                                    if (arrayList.contains("com.android.chrome")) {
                                        f3018a = "com.android.chrome";
                                    } else if (arrayList.contains("com.chrome.beta")) {
                                        f3018a = "com.chrome.beta";
                                    } else if (arrayList.contains("com.chrome.dev")) {
                                        f3018a = "com.chrome.dev";
                                    } else if (arrayList.contains("com.google.android.apps.chrome")) {
                                        f3018a = "com.google.android.apps.chrome";
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                    o7.a("CustomTabsHelper", "Exception while getting specialized handlers");
                }
                if (arrayList.contains(str2)) {
                    f3018a = str2;
                } else if (arrayList.contains("com.android.chrome")) {
                    f3018a = "com.android.chrome";
                } else if (arrayList.contains("com.chrome.beta")) {
                    f3018a = "com.chrome.beta";
                } else if (arrayList.contains("com.chrome.dev")) {
                    f3018a = "com.chrome.dev";
                } else if (arrayList.contains("com.google.android.apps.chrome")) {
                    f3018a = "com.google.android.apps.chrome";
                }
            } else if (arrayList.contains("com.android.chrome")) {
                f3018a = "com.android.chrome";
            } else if (arrayList.contains("com.chrome.beta")) {
                f3018a = "com.chrome.beta";
            } else if (arrayList.contains("com.chrome.dev")) {
                f3018a = "com.chrome.dev";
            } else if (arrayList.contains("com.google.android.apps.chrome")) {
                f3018a = "com.google.android.apps.chrome";
            }
            return f3018a;
        } catch (Throwable th) {
            throw th;
        }
    }
}
