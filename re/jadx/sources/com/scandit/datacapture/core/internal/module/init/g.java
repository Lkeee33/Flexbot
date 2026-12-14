package com.scandit.datacapture.core.internal.module.init;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes19.dex */
public abstract class g {
    public static final boolean a(File apkBaseDir, File file, String str, List list, d storeLog) throws IOException {
        int i2;
        int i3;
        Throwable th;
        File extractionDir = file;
        String fullSoFilename = str;
        List<String> archs = list;
        Intrinsics.checkNotNullParameter(apkBaseDir, "apkBaseDir");
        Intrinsics.checkNotNullParameter(extractionDir, "extractionDir");
        Intrinsics.checkNotNullParameter(fullSoFilename, "fullSoFilename");
        Intrinsics.checkNotNullParameter(archs, "archs");
        Intrinsics.checkNotNullParameter(storeLog, "storeLog");
        File[] fileArrListFiles = apkBaseDir.listFiles(new g$$ExternalSyntheticLambda0());
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            storeLog.invoke("\t\tNo \"*.apk\" files in " + apkBaseDir.getAbsolutePath());
            return false;
        }
        Intrinsics.checkNotNull(fileArrListFiles);
        int length = fileArrListFiles.length;
        int i4 = 0;
        while (i4 < length) {
            ZipFile zipFile = new ZipFile(fileArrListFiles[i4]);
            if (!(archs instanceof Collection) || !archs.isEmpty()) {
                for (String str2 : archs) {
                    StringBuilder sb = new StringBuilder("lib");
                    String str3 = File.separator;
                    String strM = C0742g$$ExternalSyntheticOutline0.m(sb, str3, str2, str3, fullSoFilename);
                    ZipEntry entry = zipFile.getEntry(strM);
                    if (entry == null) {
                        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t\tCannot find \"", strM, "\" inside ");
                        sbM.append(zipFile.getName());
                        storeLog.invoke(sbM.toString());
                    } else {
                        StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t\tFound \"", strM, "\" inside ");
                        sbM2.append(zipFile.getName());
                        storeLog.invoke(sbM2.toString());
                        if (extractionDir.exists() || extractionDir.mkdirs()) {
                            File file2 = new File(extractionDir, fullSoFilename);
                            if (file2.exists()) {
                                FilesKt__UtilsKt.deleteRecursively(file2);
                            }
                            file2.createNewFile();
                            String fullSoPath = file2.getAbsolutePath();
                            try {
                                InputStream inputStream = zipFile.getInputStream(entry);
                                try {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            Intrinsics.checkNotNull(inputStream);
                                            i3 = length;
                                            i2 = i4;
                                            try {
                                                long jCopyTo$default = ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                                                fileOutputStream.flush();
                                                Unit unit = Unit.INSTANCE;
                                                CloseableKt.closeFinally(fileOutputStream, null);
                                                CloseableKt.closeFinally(inputStream, null);
                                                storeLog.invoke("\t\t\tExtracted " + entry.getName() + " into \"" + fullSoPath + "\", " + jCopyTo$default + " bytes");
                                                try {
                                                    Intrinsics.checkNotNull(fullSoPath);
                                                    Intrinsics.checkNotNullParameter(fullSoPath, "fullSoPath");
                                                    System.load(fullSoPath);
                                                    storeLog.invoke("\t\t\tSystem.load(" + fullSoPath + ") successful");
                                                    try {
                                                        file2.delete();
                                                    } catch (IOException unused) {
                                                        storeLog.invoke("\t\t\tError deleting extracted cache file \"" + fullSoPath + '\"');
                                                    }
                                                    return true;
                                                } catch (Throwable th2) {
                                                    StringBuilder sbM3 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t\t\tSystem.load(", fullSoPath, ") failed with message: ");
                                                    sbM3.append(th2.getMessage());
                                                    storeLog.invoke(sbM3.toString());
                                                    extractionDir = file;
                                                    fullSoFilename = str;
                                                    length = i3;
                                                    i4 = i2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                Throwable th4 = th;
                                                try {
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    CloseableKt.closeFinally(fileOutputStream, th4);
                                                    throw th5;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i3 = length;
                                            i2 = i4;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        th = th;
                                        try {
                                            try {
                                                throw th;
                                            } catch (Throwable th8) {
                                                CloseableKt.closeFinally(inputStream, th);
                                                throw th8;
                                            }
                                        } catch (IOException e2) {
                                            e = e2;
                                            storeLog.invoke("\t\t\tError extracting " + entry.getName() + " into \"" + fullSoPath + "\" -> " + e.getMessage());
                                            extractionDir = file;
                                            fullSoFilename = str;
                                            length = i3;
                                            i4 = i2;
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    i3 = length;
                                    i2 = i4;
                                    th = th;
                                    throw th;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                i3 = length;
                                i2 = i4;
                            }
                        } else {
                            storeLog.invoke("\t\t\tCannot create " + extractionDir);
                        }
                    }
                }
            }
            i3 = length;
            i2 = i4;
            i4 = i2 + 1;
            extractionDir = file;
            fullSoFilename = str;
            archs = list;
            length = i3;
        }
        return false;
    }

    public static final boolean a(File file, String str) {
        Intrinsics.checkNotNull(str);
        return StringsKt__StringsJVMKt.endsWith$default(str, MadsConstants.APK_EXTENSION, false, 2, null);
    }
}
