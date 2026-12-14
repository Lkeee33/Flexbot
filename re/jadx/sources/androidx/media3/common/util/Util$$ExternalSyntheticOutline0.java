package androidx.media3.common.util;

import android.app.Activity;
import android.content.Intent;
import com.amazon.lastmile.helpercheckinflowmodule.NativeHelperCheckinFlowLauncher;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Util$$ExternalSyntheticOutline0 implements NativeHelperCheckinFlowLauncher.HelperCheckinIntentFactory {
    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 - i3) * i4) + i5;
    }

    public static String m(String str, int i2, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static StringBuilder m(StringBuilder sb, String str, char c2, StringBuilder sb2, String str2) {
        sb.append(str);
        sb.append(c2);
        sb2.append(sb.toString());
        return new StringBuilder(str2);
    }

    public static void m(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
    }

    public static void m(CancellableContinuation cancellableContinuation, Throwable th) {
        cancellableContinuation.resumeWith(Result.m21538constructorimpl(ResultKt.createFailure(th)));
    }

    @Override // com.amazon.lastmile.helpercheckinflowmodule.NativeHelperCheckinFlowLauncher.HelperCheckinIntentFactory
    public Intent createHelperCheckinIntent(Activity activity, boolean z2, boolean z3) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$4(activity, z2, z3);
    }
}
