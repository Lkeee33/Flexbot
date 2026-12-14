package com.scottyab.rootbeer;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scottyab.rootbeer.util.QLog;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes19.dex */
public final class RootBeer {
    public final Context mContext;

    public RootBeer(Context context) {
        this.mContext = context;
    }

    public static boolean checkForDangerousProps() {
        HashMap map = new HashMap();
        map.put("ro.debuggable", "1");
        map.put("ro.secure", WebrtcBuildVersion.maint_version);
        String[] strArrSplit = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream != null) {
                strArrSplit = new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
            }
        } catch (IOException | NoSuchElementException e2) {
            QLog.e(e2);
        }
        if (strArrSplit == null) {
            return false;
        }
        boolean z2 = false;
        for (String str : strArrSplit) {
            for (String str2 : map.keySet()) {
                if (str.contains(str2)) {
                    String strM = GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", (String) map.get(str2), "]");
                    if (str.contains(strM)) {
                        QLog.v(str2 + " = " + strM + " detected!");
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }

    public static boolean checkForRWPaths() {
        String[] strArrSplit = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream != null) {
                strArrSplit = new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
            }
        } catch (IOException | NoSuchElementException e2) {
            QLog.e(e2);
        }
        int i2 = 0;
        if (strArrSplit == null) {
            return false;
        }
        int length = strArrSplit.length;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < length) {
            String str = strArrSplit[i3];
            String[] strArrSplit2 = str.split(" ");
            if (strArrSplit2.length < 6) {
                QLog.e("Error formatting mount line: ".concat(str));
            } else {
                String str2 = strArrSplit2[2];
                String strReplace = strArrSplit2[5];
                String[] strArr = Const.pathsThatShouldNotBeWritable;
                int length2 = strArr.length;
                int i4 = i2;
                while (i4 < length2) {
                    String str3 = strArr[i4];
                    if (str2.equalsIgnoreCase(str3)) {
                        strReplace = strReplace.replace("(", "").replace(CrashDetailKeys.CLOSED_PARENTHESIS, "");
                        String[] strArrSplit3 = strReplace.split(",");
                        int length3 = strArrSplit3.length;
                        for (int i5 = i2; i5 < length3; i5++) {
                            if (strArrSplit3[i5].equalsIgnoreCase("rw")) {
                                QLog.v(str3 + " path is mounted with rw permissions! " + str);
                                z2 = true;
                                break;
                            }
                        }
                    }
                    i4++;
                    i2 = 0;
                }
            }
            i3++;
            i2 = 0;
        }
        return z2;
    }

    public static boolean checkForRootNative() {
        new RootBeerNative();
        if (!RootBeerNative.wasNativeLibraryLoaded()) {
            QLog.e("We could not load the native library to test for root");
            return false;
        }
        String[] paths = Const.getPaths();
        int length = paths.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = G$$ExternalSyntheticOutline0.m(new StringBuilder(), paths[i2], "su");
        }
        RootBeerNative rootBeerNative = new RootBeerNative();
        try {
            rootBeerNative.setLogDebugMessages(true);
            return rootBeerNative.checkForRoot(strArr) > 0;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static boolean checkForSuBinary() {
        boolean z2 = false;
        for (String str : Const.getPaths()) {
            String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "su");
            if (new File(str, "su").exists()) {
                QLog.v(strM + " binary detected!");
                z2 = true;
            }
        }
        return z2;
    }

    public static boolean checkSuExists() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            boolean z2 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
            processExec.destroy();
            return z2;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    public final boolean detectRootCloakingApps() {
        if (isAnyPackageFromListInstalled(new ArrayList(Arrays.asList(Const.knownRootCloakingPackages)))) {
            return true;
        }
        new RootBeerNative();
        if (!RootBeerNative.wasNativeLibraryLoaded()) {
            return false;
        }
        try {
            new RootBeerNative().setLogDebugMessages(true);
            return false;
        } catch (UnsatisfiedLinkError unused) {
            return true;
        }
    }

    public final boolean detectRootManagementApps() {
        return isAnyPackageFromListInstalled(new ArrayList(Arrays.asList(Const.knownRootAppsPackages)));
    }

    public final boolean isAnyPackageFromListInstalled(ArrayList arrayList) {
        PackageManager packageManager = this.mContext.getPackageManager();
        Iterator it = arrayList.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                QLog.e(str + " ROOT management app detected!");
                z2 = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z2;
    }
}
