package com.amazon.identity.auth.device;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.api.WebViewHelper;
import com.amazon.identity.mobi.common.utils.UrlCommonUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class h4 {
    public static void a() {
        g();
    }

    public static boolean a(String str, @NonNull Bundle bundle) {
        URL urlCreateUrl = UrlCommonUtils.createUrl(str);
        if (urlCreateUrl == null) {
            return false;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(WebViewHelper.PASSKEY_OPTION_BUNDLE_KEY_ALLOWED_SUBDOMAIN);
        String host = urlCreateUrl.getHost();
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return UrlCommonUtils.AMAZON_HOST_PATTERN.matcher(host).find();
        }
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            try {
                if (Pattern.compile(it.next()).matcher(host).find()) {
                    return true;
                }
            } catch (PatternSyntaxException unused) {
            }
        }
        return false;
    }

    public static void b() {
        g();
    }

    public static boolean b(String str, @NonNull Bundle bundle) {
        boolean zFind;
        boolean z2;
        URL urlCreateUrl = UrlCommonUtils.createUrl(str);
        if (urlCreateUrl == null) {
            return false;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(WebViewHelper.PASSKEY_OPTION_BUNDLE_KEY_ALLOWED_SUBDOMAIN);
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(WebViewHelper.PASSKEY_OPTION_BUNDLE_KEY_ALLOWED_PATHS);
        if (stringArrayList2 == null || stringArrayList2.isEmpty()) {
            stringArrayList2 = new ArrayList<>(Arrays.asList("^/ap(/.*)?$", "^/ax(/.*)?$"));
        }
        String host = urlCreateUrl.getHost();
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            if (!TextUtils.isEmpty(host)) {
                Iterator<String> it = stringArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zFind = false;
                        break;
                    }
                    try {
                        if (Pattern.compile(it.next()).matcher(host).find()) {
                            zFind = true;
                            break;
                        }
                    } catch (PatternSyntaxException unused) {
                    }
                }
            } else {
                zFind = false;
                break;
            }
        } else {
            zFind = UrlCommonUtils.AMAZON_HOST_PATTERN.matcher(host).find();
        }
        if (!zFind) {
            return false;
        }
        String path = urlCreateUrl.getPath();
        if (TextUtils.isEmpty(path)) {
            z2 = false;
        } else {
            Iterator<String> it2 = stringArrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    if (Pattern.compile(it2.next()).matcher(path).find()) {
                        z2 = true;
                    }
                } catch (PatternSyntaxException unused2) {
                }
            }
            z2 = false;
        }
        return z2;
    }

    public static void c() {
        g();
    }

    public static void d() {
        g();
    }

    public static void e() {
        g();
    }

    public static void f() {
        g();
    }

    private static void g() {
        "user".equalsIgnoreCase(Build.TYPE);
    }
}
