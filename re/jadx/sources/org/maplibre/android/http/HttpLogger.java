package org.maplibre.android.http;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import org.maplibre.android.log.Logger;

/* JADX INFO: loaded from: classes21.dex */
public class HttpLogger {
    private static final String TAG = "Mbgl-HttpRequest";
    public static boolean logEnabled = true;
    public static boolean logRequestUrl;

    private HttpLogger() {
    }

    public static void log(int i2, String str) {
        if (logEnabled) {
            Logger.log(i2, TAG, str);
        }
    }

    public static void logFailure(int i2, String str, String str2) {
        int i3;
        String str3;
        if (i2 == 1) {
            i3 = 3;
        } else {
            i3 = i2 == 0 ? 4 : 5;
        }
        if (i2 == 1) {
            str3 = "temporary";
        } else {
            str3 = i2 == 0 ? "connection" : "permanent";
        }
        if (!logRequestUrl) {
            str2 = "";
        }
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Request failed due to a ", str3, " error: ", str, " ");
        sbM.append(str2);
        log(i3, sbM.toString());
    }
}
