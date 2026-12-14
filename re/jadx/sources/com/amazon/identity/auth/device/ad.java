package com.amazon.identity.auth.device;

import java.net.URL;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f1099a = new HashSet(Collections.singletonList("https"));

    public static boolean a(URL url) {
        if (url == null || url.getProtocol() == null) {
            return false;
        }
        return f1099a.contains(url.getProtocol().toLowerCase(Locale.US));
    }
}
