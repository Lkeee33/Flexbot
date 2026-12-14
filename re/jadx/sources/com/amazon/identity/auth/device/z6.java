package com.amazon.identity.auth.device;

import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class z6 {
    public static String a() {
        return Locale.getDefault().toString();
    }

    public static String a(Locale locale) {
        return locale.toString().replace("_", "-");
    }
}
