package androidx.compose.animation.core;

import android.util.Log;
import com.amazon.bivis.middleware.utils.Logger;
import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CubicBezierEasing$$ExternalSyntheticOutline0 {
    public static StringBuilder m(String str, float f2, String str2, float f3, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f2);
        sb.append(str2);
        sb.append(f3);
        sb.append(str3);
        return sb;
    }

    public static void m(String str, Logger logger, String str2, String str3) {
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, str);
        Log.e(str3, logger.format(clsLookupClass, str2));
    }
}
