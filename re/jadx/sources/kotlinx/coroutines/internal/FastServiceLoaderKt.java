package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: FastServiceLoader.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FastServiceLoaderKt {
    private static final boolean ANDROID_DETECTED = false;

    static {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Result.m21545isSuccessimpl(objM21538constructorimpl);
    }

    public static final boolean getANDROID_DETECTED() {
        return true;
    }
}
