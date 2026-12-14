package com.amazon.rabbit.android.updater.profiles;

import android.text.TextUtils;
import android.util.Pair;
import com.amazon.rabbit.android.log.RLog;
import java.io.InputStream;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class DownloadProfile {
    public static final String TAG = "DownloadProfile";

    public boolean compareVersion(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.equals(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            String[] strArrSplit = str.split("(\\.)|(_)");
            String[] strArrSplit2 = str2.split("(\\.)|(_)");
            if (strArrSplit.length != strArrSplit2.length) {
                RLog.w(TAG, "Version lengths differ. Updating Apk version with the one on server");
                return true;
            }
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                int i3 = Integer.parseInt(strArrSplit[i2]);
                int i4 = Integer.parseInt(strArrSplit2[i2]);
                if (i3 != i4) {
                    return i3 <= i4;
                }
            }
            return false;
        } catch (NumberFormatException | PatternSyntaxException unused) {
            RLog.w(TAG, "Exception while comparing versions. Updating Apk version with the one on server");
            return true;
        }
    }

    public abstract Pair<InputStream, Long> getInputStream();

    public abstract String getLatestVersionName();

    public abstract boolean isDownloadInterruptible();

    public abstract boolean isNewVersionAvailable();
}
