package com.bugsnag.android;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RootDetector.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bugsnag/android/RootDetector;", "", "", "performNativeRootChecks", "()Z", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RootDetector {
    private static final long PROCESS_POLL_DELAY = 50;
    private static final long PROCESS_TIMEOUT = 250;
    public final File buildProps;
    public final DeviceBuildInfo deviceBuildInfo;
    public volatile boolean libraryLoaded;
    public final Logger logger;
    public final List<String> rootBinaryLocations;
    private static final File BUILD_PROP_FILE = new File("/system/build.prop");
    private static final List<String> ROOT_INDICATORS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/system/xbin/su", "/system/bin/su", "/system/app/Superuser.apk", "/system/app/SuperSU.apk", "/system/app/Superuser", "/system/app/SuperSU", "/system/xbin/daemonsu", "/su/bin"});

    public RootDetector(DeviceBuildInfo deviceBuildInfo, Logger logger) {
        List<String> list = ROOT_INDICATORS;
        File file = BUILD_PROP_FILE;
        this.deviceBuildInfo = deviceBuildInfo;
        this.rootBinaryLocations = list;
        this.buildProps = file;
        this.logger = logger;
        try {
            System.loadLibrary("bugsnag-root-detection");
            this.libraryLoaded = true;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068 A[PHI: r2
      0x0068: PHI (r2v8 java.lang.Process) = (r2v7 java.lang.Process), (r2v9 java.lang.Process) binds: [B:32:0x0073, B:29:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean checkSuExists() throws Throwable {
        boolean z2;
        ProcessBuilder processBuilder = new ProcessBuilder(new String[0]);
        processBuilder.command(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"which", "su"}));
        Process process = null;
        try {
            try {
                Process processStart = processBuilder.start();
                try {
                    if (!processStart.waitFor(250L, TimeUnit.MILLISECONDS)) {
                        processStart.destroy();
                        return false;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), Charsets.UTF_8), 8192);
                    while (true) {
                        try {
                            int i2 = bufferedReader.read();
                            if (i2 == -1) {
                                z2 = false;
                                break;
                            }
                            if (!CharsKt__CharJVMKt.isWhitespace((char) i2)) {
                                z2 = true;
                                break;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                    processStart.destroy();
                    return z2;
                } catch (IOException unused) {
                    process = processStart;
                    if (process != null) {
                        process.destroy();
                    }
                    return false;
                } catch (InterruptedException unused2) {
                    process = processStart;
                    java.lang.Thread.currentThread().interrupt();
                    if (process != null) {
                        process.destroy();
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    process = processStart;
                    if (process != null) {
                        process.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException unused3) {
        } catch (InterruptedException unused4) {
        }
    }

    private final native boolean performNativeRootChecks();

    public final boolean checkBuildProps$bugsnag_android_core_release() {
        try {
            Result.Companion companion = Result.Companion;
            File file = this.buildProps;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
            try {
                boolean zAny = SequencesKt___SequencesKt.any(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(TextStreamsKt.lineSequence(bufferedReader), new Function1<String, String>() { // from class: com.bugsnag.android.RootDetector$checkBuildProps$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(String str) {
                        return ExternalValue$$ExternalSyntheticOutline0.m("\\s", str, "");
                    }
                }), new Function1<String, Boolean>() { // from class: com.bugsnag.android.RootDetector$checkBuildProps$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(String str) {
                        String str2 = str;
                        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(str2, "ro.debuggable=[1]", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str2, "ro.secure=[0]", false, 2, null));
                    }
                }));
                CloseableKt.closeFinally(bufferedReader, null);
                return zAny;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th3));
            return false;
        }
    }

    public final boolean isRooted() {
        try {
            String str = this.deviceBuildInfo.tags;
            if ((str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null)) && !checkSuExists() && !checkBuildProps$bugsnag_android_core_release()) {
                try {
                    Result.Companion companion = Result.Companion;
                    Iterator<String> it = this.rootBinaryLocations.iterator();
                    while (it.hasNext()) {
                        if (new File(it.next()).exists()) {
                        }
                    }
                    Result.m21538constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m21538constructorimpl(ResultKt.createFailure(th));
                }
                if (!(this.libraryLoaded ? performNativeRootChecks() : false)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            this.logger.w("Root detection failed", th2);
            return false;
        }
    }
}
