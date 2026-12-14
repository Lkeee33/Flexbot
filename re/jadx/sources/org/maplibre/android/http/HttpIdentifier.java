package org.maplibre.android.http;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.maplibre.android.MapLibre;
import org.maplibre.android.MapStrictMode;

/* JADX INFO: loaded from: classes21.dex */
public class HttpIdentifier {
    private HttpIdentifier() {
    }

    public static String getIdentifier() {
        return getIdentifier(MapLibre.getApplicationContext());
    }

    private static String getIdentifier(@NonNull Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return context.getPackageName() + "/" + packageInfo.versionName + " (" + packageInfo.versionCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        } catch (Exception e2) {
            MapStrictMode.strictModeViolation(e2);
            return "";
        }
    }
}
