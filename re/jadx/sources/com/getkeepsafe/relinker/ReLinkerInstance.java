package com.getkeepsafe.relinker;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.getkeepsafe.relinker.elf.ElfParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes5.dex */
public class ReLinkerInstance {
    private static final String LIB_DIR = "lib";
    public boolean force;
    public final ApkLibraryInstaller libraryInstaller;
    public final SystemLibraryLoader libraryLoader;
    public final HashSet loadedLibraries;
    public boolean recursive;

    public ReLinkerInstance() {
        SystemLibraryLoader systemLibraryLoader = new SystemLibraryLoader();
        ApkLibraryInstaller apkLibraryInstaller = new ApkLibraryInstaller();
        this.loadedLibraries = new HashSet();
        this.libraryLoader = systemLibraryLoader;
        this.libraryInstaller = apkLibraryInstaller;
    }

    public static void log(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public final File getWorkaroundLibFile(Context context, String str, String str2) {
        String strMapLibraryName = this.libraryLoader.mapLibraryName(str);
        return TextUtils.isEmpty(str2) ? new File(context.getDir(LIB_DIR, 0), strMapLibraryName) : new File(context.getDir(LIB_DIR, 0), Exif$$ExternalSyntheticOutline0.m(strMapLibraryName, InstructionFileId.DOT, str2));
    }

    public final void loadLibrary(Context context, String str, String str2) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        log("Beginning load of %s...", str);
        loadLibraryInternal(context, str, str2);
    }

    public final void loadLibraryInternal(Context context, String str, String str2) throws Throwable {
        ApkLibraryInstaller.ZipFileInZipEntry zipFileInZipEntry;
        String[] supportedABIs;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        ElfParser elfParser;
        SystemLibraryLoader systemLibraryLoader = this.libraryLoader;
        HashSet hashSet = this.loadedLibraries;
        if (hashSet.contains(str) && !this.force) {
            log("%s already loaded previously!", str);
            return;
        }
        try {
            systemLibraryLoader.getClass();
            System.loadLibrary(str);
            hashSet.add(str);
            log("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e2) {
            log("Loading the library normally failed: %s", Log.getStackTraceString(e2));
            log("%s (%s) was not loaded normally, re-linking...", str, str2);
            File workaroundLibFile = getWorkaroundLibFile(context, str, str2);
            if (!workaroundLibFile.exists() || this.force) {
                if (this.force) {
                    log("Forcing a re-link of %s (%s)...", str, str2);
                }
                File dir = context.getDir(LIB_DIR, 0);
                File workaroundLibFile2 = getWorkaroundLibFile(context, str, str2);
                final String strMapLibraryName = systemLibraryLoader.mapLibraryName(str);
                File[] fileArrListFiles = dir.listFiles(new FilenameFilter() { // from class: com.getkeepsafe.relinker.ReLinkerInstance.2
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str3) {
                        return str3.startsWith(strMapLibraryName);
                    }
                });
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (this.force || !file.getAbsolutePath().equals(workaroundLibFile2.getAbsolutePath())) {
                            file.delete();
                        }
                    }
                }
                systemLibraryLoader.getClass();
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr.length <= 0) {
                    String str3 = Build.CPU_ABI2;
                    strArr = !TextUtils.isEmpty(str3) ? new String[]{Build.CPU_ABI, str3} : new String[]{Build.CPU_ABI};
                }
                String[] strArr2 = strArr;
                String strMapLibraryName2 = systemLibraryLoader.mapLibraryName(str);
                this.libraryInstaller.getClass();
                try {
                    ApkLibraryInstaller.ZipFileInZipEntry zipFileInZipEntryFindAPKWithLibrary = ApkLibraryInstaller.findAPKWithLibrary(context, strMapLibraryName2, strArr2);
                    try {
                        if (zipFileInZipEntryFindAPKWithLibrary == null) {
                            try {
                                supportedABIs = ApkLibraryInstaller.getSupportedABIs(context, strMapLibraryName2);
                            } catch (Exception e3) {
                                supportedABIs = new String[]{e3.toString()};
                            }
                            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Could not find '", strMapLibraryName2, "'. Looked for: ");
                            sbM.append(Arrays.toString(strArr2));
                            sbM.append(", but only found: ");
                            throw new MissingLibraryException(G$$ExternalSyntheticOutline0.m(sbM, Arrays.toString(supportedABIs), InstructionFileId.DOT));
                        }
                        ZipFile zipFile = zipFileInZipEntryFindAPKWithLibrary.zipFile;
                        int i2 = 0;
                        while (true) {
                            int i3 = i2 + 1;
                            if (i2 >= 5) {
                                break;
                            }
                            log("Found %s! Extracting...", strMapLibraryName2);
                            try {
                                if (workaroundLibFile.exists() || workaroundLibFile.createNewFile()) {
                                    try {
                                        inputStream2 = zipFile.getInputStream(zipFileInZipEntryFindAPKWithLibrary.zipEntry);
                                        try {
                                            fileOutputStream = new FileOutputStream(workaroundLibFile);
                                            try {
                                                byte[] bArr = new byte[4096];
                                                long j2 = 0;
                                                while (true) {
                                                    int i4 = inputStream2.read(bArr);
                                                    if (i4 == -1) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i4);
                                                    j2 += (long) i4;
                                                    inputStream2 = inputStream2;
                                                }
                                                fileOutputStream.flush();
                                                try {
                                                    fileOutputStream.getFD().sync();
                                                    if (j2 == workaroundLibFile.length()) {
                                                        ApkLibraryInstaller.closeSilently(inputStream2);
                                                        ApkLibraryInstaller.closeSilently(fileOutputStream);
                                                        workaroundLibFile.setReadable(true, false);
                                                        workaroundLibFile.setExecutable(true, false);
                                                        workaroundLibFile.setWritable(true);
                                                        break;
                                                    }
                                                } catch (FileNotFoundException | IOException unused) {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    ApkLibraryInstaller.closeSilently(inputStream);
                                                    ApkLibraryInstaller.closeSilently(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused2) {
                                                inputStream2 = inputStream2;
                                            } catch (IOException unused3) {
                                                inputStream2 = inputStream2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                            }
                                        } catch (FileNotFoundException unused4) {
                                            fileOutputStream = null;
                                            ApkLibraryInstaller.closeSilently(inputStream2);
                                            ApkLibraryInstaller.closeSilently(fileOutputStream);
                                            i2 = i3;
                                        } catch (IOException unused5) {
                                            fileOutputStream = null;
                                            ApkLibraryInstaller.closeSilently(inputStream2);
                                            ApkLibraryInstaller.closeSilently(fileOutputStream);
                                            i2 = i3;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = inputStream2;
                                            fileOutputStream = null;
                                            ApkLibraryInstaller.closeSilently(inputStream);
                                            ApkLibraryInstaller.closeSilently(fileOutputStream);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused6) {
                                        inputStream2 = null;
                                    } catch (IOException unused7) {
                                        inputStream2 = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        inputStream = null;
                                    }
                                    ApkLibraryInstaller.closeSilently(inputStream2);
                                    ApkLibraryInstaller.closeSilently(fileOutputStream);
                                }
                            } catch (IOException unused8) {
                            }
                            i2 = i3;
                        }
                        try {
                            zipFile.close();
                        } catch (IOException unused9) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        zipFileInZipEntry = zipFileInZipEntryFindAPKWithLibrary;
                        if (zipFileInZipEntry != null) {
                            try {
                                zipFileInZipEntry.zipFile.close();
                            } catch (IOException unused10) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    zipFileInZipEntry = null;
                }
            }
            try {
                if (this.recursive) {
                    try {
                        elfParser = new ElfParser(workaroundLibFile);
                        try {
                            List<String> neededDependencies = elfParser.parseNeededDependencies();
                            elfParser.close();
                            for (String str4 : neededDependencies) {
                                systemLibraryLoader.getClass();
                                loadLibrary(context, str4.substring(3, str4.length() - 3), null);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            if (elfParser != null) {
                                elfParser.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        elfParser = null;
                    }
                }
            } catch (IOException unused11) {
            }
            String absolutePath = workaroundLibFile.getAbsolutePath();
            systemLibraryLoader.getClass();
            System.load(absolutePath);
            hashSet.add(str);
            log("%s (%s) was re-linked!", str, str2);
        }
    }
}
