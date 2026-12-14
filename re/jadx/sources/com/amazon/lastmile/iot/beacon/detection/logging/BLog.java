package com.amazon.lastmile.iot.beacon.detection.logging;

import a.C0742g$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes25.dex */
public class BLog {
    public static final String TAG = "BLog";
    private static File mFile;
    private static EnumSet<LogMethod> mLogMethods = EnumSet.of(LogMethod.LogCat);
    private static FileOutputStream mOutputStream;

    public enum LogLevel {
        Info(0, "I"),
        Warning(1, "W"),
        Debug(2, "D"),
        Error(3, "E"),
        Verbose(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);

        private int mCode;
        private String mShortName;

        LogLevel(int i2, String str) {
            this.mCode = i2;
            this.mShortName = str;
        }

        public String getShortName() {
            return this.mShortName;
        }
    }

    public enum LogMethod {
        LogCat,
        FileSystem
    }

    public static int d(String str, String str2) {
        mLogMethods.contains(LogMethod.LogCat);
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Debug, str, str2, null);
        return 0;
    }

    public static int d(String str, String str2, Throwable th) {
        mLogMethods.contains(LogMethod.LogCat);
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Debug, str, str2, th);
        return 0;
    }

    public static int e(String str, String str2) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.e(str, str2);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Error, str, str2, null);
        return 0;
    }

    public static int e(String str, String str2, Throwable th) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.e(str, str2, th);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Error, str, str2, th);
        return 0;
    }

    public static int i(String str, String str2) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.i(str, str2);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Info, str, str2, null);
        return 0;
    }

    public static int i(String str, String str2, Throwable th) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.i(str, str2, th);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Info, str, str2, th);
        return 0;
    }

    private static void logToFile(LogLevel logLevel, String str, String str2, Throwable th) {
        if (mOutputStream == null) {
            return;
        }
        String strM = MetricSchema$$ExternalSyntheticOutline1.m(C0742g$$ExternalSyntheticOutline0.m(new SimpleDateFormat("yyyyMMdd HH:mm:ss").format(new Date()), " "), logLevel.getShortName(), "/", str);
        if (str2 != null) {
            strM = Exif$$ExternalSyntheticOutline0.m(strM, " ", str2);
        }
        if (th != null) {
            StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(strM, " Exception: ");
            sbM.append(th.toString());
            strM = sbM.toString();
        }
        try {
            mOutputStream.write(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, "\n").getBytes(Charset.forName("UTF-8")));
        } catch (IOException unused) {
        }
    }

    public static void setFile(File file) {
        if (file == null) {
            return;
        }
        mFile = file;
        try {
            mOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e2) {
            mFile = null;
            mOutputStream = null;
            Log.e(TAG, "Failed to create file: " + file.getAbsolutePath() + "Exception: " + e2.toString());
        }
    }

    public static void setLogMethods(EnumSet<LogMethod> enumSet) {
        if (enumSet == null) {
            return;
        }
        mLogMethods = enumSet;
    }

    public static int v(String str, String str2) {
        mLogMethods.contains(LogMethod.LogCat);
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Verbose, str, str2, null);
        return 0;
    }

    public static int v(String str, String str2, Throwable th) {
        mLogMethods.contains(LogMethod.LogCat);
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Verbose, str, str2, th);
        return 0;
    }

    public static int w(String str, String str2) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.w(str, str2, null);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Warning, str, str2, null);
        return 0;
    }

    public static int w(String str, String str2, Throwable th) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.w(str, str2, th);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Warning, str, str2, th);
        return 0;
    }

    public static int w(String str, Throwable th) {
        if (mLogMethods.contains(LogMethod.LogCat)) {
            Log.w(str, th);
        }
        if (!mLogMethods.contains(LogMethod.FileSystem)) {
            return 0;
        }
        logToFile(LogLevel.Warning, str, null, th);
        return 0;
    }
}
