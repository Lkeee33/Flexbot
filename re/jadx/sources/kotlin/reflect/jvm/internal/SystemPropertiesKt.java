package kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: SystemProperties.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SystemPropertiesKt {
    private static final boolean loadMetadataDirectly;
    private static final boolean newFakeOverridesImplementation;
    private static final boolean useK1Implementation;

    static {
        Object objM21538constructorimpl;
        Object objM21538constructorimpl2;
        Object objM21538constructorimpl3;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(System.getProperty("kotlin.reflect.jvm.useK1Implementation"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = null;
        }
        String str = (String) objM21538constructorimpl;
        boolean z2 = false;
        useK1Implementation = str != null && Boolean.parseBoolean(str);
        try {
            objM21538constructorimpl2 = Result.m21538constructorimpl(System.getProperty("kotlin.reflect.jvm.newFakeOverridesImplementation"));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM21538constructorimpl2 = Result.m21538constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl2)) {
            objM21538constructorimpl2 = null;
        }
        String str2 = (String) objM21538constructorimpl2;
        newFakeOverridesImplementation = str2 != null && Boolean.parseBoolean(str2);
        try {
            objM21538constructorimpl3 = Result.m21538constructorimpl(System.getProperty("kotlin.reflect.jvm.loadMetadataDirectly"));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            objM21538constructorimpl3 = Result.m21538constructorimpl(ResultKt.createFailure(th3));
        }
        String str3 = (String) (Result.m21544isFailureimpl(objM21538constructorimpl3) ? null : objM21538constructorimpl3);
        if (str3 != null && Boolean.parseBoolean(str3)) {
            z2 = true;
        }
        loadMetadataDirectly = z2;
    }

    public static final boolean getLoadMetadataDirectly() {
        return loadMetadataDirectly;
    }

    public static final boolean getNewFakeOverridesImplementation() {
        return newFakeOverridesImplementation;
    }

    public static final boolean getUseK1Implementation() {
        return useK1Implementation;
    }
}
