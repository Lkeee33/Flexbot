package com.scandit.datacapture.core.internal.module.init;

import android.content.Context;
import android.widget.Toast;
import com.scandit.datacapture.core.R$string;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.init.LibraryLoaderInternal;
import com.scandit.datacapture.core.internal.sdk.init.LoadMethod;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class e implements LibraryLoaderInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f6397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f6398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f6399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f6400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final File f6402h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f6403j;

    public e(Context context, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6395a = context;
        this.f6396b = z2;
        StringBuilder sb = new StringBuilder();
        this.f6397c = sb;
        AppAndroidEnvironment.INSTANCE.getClass();
        List list = ArraysKt___ArraysKt.toList(AppAndroidEnvironment.getSupportedAbis());
        this.f6398d = list;
        String strA = f.a(context);
        File file = new File(strA);
        this.f6399e = file;
        File file2 = new File(file, "lib");
        this.f6400f = file2;
        this.f6401g = file2.getAbsolutePath();
        File fileB = f.b(context);
        this.f6402h = fileB;
        String absolutePath = fileB.getAbsolutePath();
        this.f6403j = new LinkedHashMap();
        a("----------------------------------------");
        a("Base data");
        a("\tarchs -> " + CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        StringBuilder sb2 = new StringBuilder("\tinstaller info -> ");
        Intrinsics.checkNotNullParameter(context, "context");
        sb2.append(context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInitiatingPackageName());
        a(sb2.toString());
        a("\tinstallPath -> " + strA);
        a("\textractionLibPath -> " + absolutePath);
        a("----------------------------------------");
        a("Installation dir content:");
        StringBuilder sbA = h.a(sb, file, 0);
        sbA.append('\n');
        Intrinsics.checkNotNullExpressionValue(sbA, "append(...)");
        a("----------------------------------------");
    }

    public final void a(String str) {
        StringBuilder sb = this.f6397c;
        sb.append(str);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
    }

    public final synchronized LinkedHashMap getLoadedLibs() {
        return this.f6403j;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0335 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x0005, B:6:0x0014, B:8:0x0020, B:11:0x0027, B:12:0x002a, B:16:0x0032, B:68:0x0318, B:70:0x0335, B:73:0x033a, B:74:0x037e, B:75:0x037f, B:19:0x005d, B:20:0x0061, B:22:0x0067, B:24:0x00ac, B:26:0x00b7, B:28:0x0133, B:53:0x0228, B:55:0x024f, B:56:0x0259, B:58:0x029f, B:59:0x02b6, B:61:0x02bc, B:64:0x02ee, B:66:0x02fa, B:29:0x014b, B:31:0x0151, B:32:0x0167, B:34:0x016b, B:37:0x0173, B:38:0x0177, B:40:0x017d, B:42:0x01a7, B:44:0x01c9, B:46:0x01cf, B:49:0x01fd, B:52:0x020a, B:23:0x0095, B:48:0x01e1, B:63:0x02d1), top: B:80:0x0005, inners: #1, #2, #3 }] */
    public final synchronized boolean loadLibsIfNeeded(String... soLibNames) {
        try {
            Intrinsics.checkNotNullParameter(soLibNames, "soLibNames");
            ArrayList<String> arrayList = new ArrayList();
            for (String str : soLibNames) {
                if (!getLoadedLibs().containsKey(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            a("Requested loading of " + CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z2 = true;
            if (!arrayList.isEmpty()) {
                for (String soLibName : arrayList) {
                    a("Loading " + soLibName);
                    a("\tTrying System.loadLibrary");
                    a storeLog = new a(1, this);
                    Intrinsics.checkNotNullParameter(soLibName, "soLibName");
                    Intrinsics.checkNotNullParameter(storeLog, "storeLog");
                    try {
                        System.loadLibrary(soLibName);
                        storeLog.invoke("\t\tSystem.loadLibrary(" + soLibName + ") succeeded");
                        getLoadedLibs().put(soLibName, LoadMethod.BY_SO_NAME);
                    } catch (Throwable th) {
                        storeLog.invoke("\t\tSystem.loadLibrary(" + soLibName + ") failed with message: " + th.getMessage());
                        StringBuilder sb = new StringBuilder("lib");
                        sb.append(soLibName);
                        sb.append(".so");
                        String fullSoFilename = sb.toString();
                        a("\tTrying System.load with path \"" + this.f6401g + "/<arch>/" + fullSoFilename + '\"');
                        File libDirectory = this.f6400f;
                        List archs = this.f6398d;
                        b storeLog2 = new b(1, this);
                        Intrinsics.checkNotNullParameter(libDirectory, "libDirectory");
                        Intrinsics.checkNotNullParameter(fullSoFilename, "fullSoFilename");
                        Intrinsics.checkNotNullParameter(archs, "archs");
                        Intrinsics.checkNotNullParameter(storeLog2, "storeLog");
                        String absolutePath = libDirectory.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        if (!libDirectory.exists()) {
                            storeLog2.invoke("\t\tBase lib path \"" + absolutePath + "\" doesn't exist");
                        } else if (!libDirectory.canRead()) {
                            storeLog2.invoke("\t\tCannot read \"" + absolutePath + '\"');
                        } else if (!(archs instanceof Collection) || !archs.isEmpty()) {
                            Iterator it = archs.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    File file = new File(libDirectory, (String) it.next());
                                    String absolutePath2 = file.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                    File file2 = new File(file, fullSoFilename);
                                    String fullSoPath = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(fullSoPath, "getAbsolutePath(...)");
                                    if (!file2.exists()) {
                                        storeLog2.invoke("\t\tNo \"" + file2.getName() + "\" file found in: \"" + absolutePath2 + '\"');
                                    } else if (file2.canRead()) {
                                        try {
                                            Intrinsics.checkNotNullParameter(fullSoPath, "fullSoPath");
                                            System.load(fullSoPath);
                                            storeLog2.invoke("\t\tSystem.load(" + fullSoPath + ") successful");
                                            getLoadedLibs().put(soLibName, LoadMethod.FROM_LOCAL_LIB_FOLDER);
                                        } catch (Throwable th2) {
                                            storeLog2.invoke("\t\t" + fullSoPath + " exists and can read, but System.load(path) failedwith message: " + th2.getMessage());
                                        }
                                    } else {
                                        storeLog2.invoke("\t\tCannot read local so file: " + fullSoPath);
                                    }
                                }
                            }
                        }
                        a("\tTrying to check for lib/<arch>/" + fullSoFilename + " in local apk file");
                        if (!g.a(this.f6399e, this.f6402h, fullSoFilename, this.f6398d, new d(1, this))) {
                            a("\tTrying System.load with direct " + this.f6401g + "/arm64 path");
                            File libDir = this.f6400f;
                            c storeLog3 = new c(1, this);
                            Intrinsics.checkNotNullParameter(libDir, "libDir");
                            Intrinsics.checkNotNullParameter(fullSoFilename, "fullSoFilename");
                            Intrinsics.checkNotNullParameter(storeLog3, "storeLog");
                            File file3 = new File(libDir, "arm64");
                            File file4 = new File(file3, fullSoFilename);
                            String fullSoPath2 = file4.getAbsolutePath();
                            if (!file4.exists()) {
                                storeLog3.invoke("\t\t\"" + fullSoPath2 + "\" doesn't exist");
                            } else if (file3.canRead()) {
                                try {
                                    Intrinsics.checkNotNull(fullSoPath2);
                                    Intrinsics.checkNotNullParameter(fullSoPath2, "fullSoPath");
                                    System.load(fullSoPath2);
                                    storeLog3.invoke("\t\tLoaded successfully from lib/arm64 path: \"" + fullSoPath2 + '\"');
                                    getLoadedLibs().put(soLibName, LoadMethod.FROM_DIRECT_ARM64_LIB_FOLDER);
                                } catch (Throwable th3) {
                                    storeLog3.invoke("\t\t" + fullSoPath2 + " exists and can be read, but System.load(path) failedwith message: " + th3.getMessage());
                                    z2 = false;
                                    a("Total elapsed time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                    if (!z2) {
                                        Context context = this.f6395a;
                                        Toast.makeText(this.f6395a, context.getString(R$string.sc_try_reinstall, context.getApplicationInfo().loadLabel(context.getPackageManager()).toString()), 0).show();
                                        StringBuilder sb2 = new StringBuilder("Failed to locate and load native libraries. It is likely that they have not been distributed correctly. To resolve this issue try deleting and reinstalling the app.\n");
                                        String string = this.f6397c.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        sb2.append(string);
                                        throw new UnsatisfiedLinkError(sb2.toString());
                                    }
                                    a("----------------------------------------");
                                    return z2;
                                }
                            } else {
                                storeLog3.invoke("\t\tCannot read \"" + fullSoPath2 + '\"');
                            }
                            z2 = false;
                            a("Total elapsed time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                            if (!z2) {
                                Context context2 = this.f6395a;
                                Toast.makeText(this.f6395a, context2.getString(R$string.sc_try_reinstall, context2.getApplicationInfo().loadLabel(context2.getPackageManager()).toString()), 0).show();
                                StringBuilder sb3 = new StringBuilder("Failed to locate and load native libraries. It is likely that they have not been distributed correctly. To resolve this issue try deleting and reinstalling the app.\n");
                                String string2 = this.f6397c.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                sb3.append(string2);
                                throw new UnsatisfiedLinkError(sb3.toString());
                            }
                            a("----------------------------------------");
                            return z2;
                        }
                        getLoadedLibs().put(soLibName, LoadMethod.FROM_APK_EXTRACTION);
                    }
                }
            }
            a("Total elapsed time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            if (!z2 && !this.f6396b) {
                Context context3 = this.f6395a;
                Toast.makeText(this.f6395a, context3.getString(R$string.sc_try_reinstall, context3.getApplicationInfo().loadLabel(context3.getPackageManager()).toString()), 0).show();
                StringBuilder sb4 = new StringBuilder("Failed to locate and load native libraries. It is likely that they have not been distributed correctly. To resolve this issue try deleting and reinstalling the app.\n");
                String string3 = this.f6397c.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                sb4.append(string3);
                throw new UnsatisfiedLinkError(sb4.toString());
            }
            a("----------------------------------------");
            return z2;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
