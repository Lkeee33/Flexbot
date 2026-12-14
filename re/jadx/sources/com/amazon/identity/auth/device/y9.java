package com.amazon.identity.auth.device;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3028a = Pattern.compile("((.*[^0-9])|(^))([0-9]{4,6})[^0-9].*[a-zA-Z0-9+\\\\/]{11}", 32);

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f3028a.matcher(str);
        if (matcher.matches()) {
            return matcher.group(4);
        }
        return null;
    }
}
