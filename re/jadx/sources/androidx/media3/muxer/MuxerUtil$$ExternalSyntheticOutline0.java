package androidx.media3.muxer;

import android.app.Activity;
import android.content.Intent;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.amazon.lastmile.dvicflowmodule.NativeDvicFlowLauncher;
import com.amazon.rabbit.android.react.NativeModuleInitializer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class MuxerUtil$$ExternalSyntheticOutline0 implements Interpolator, NativeDvicFlowLauncher.DvicIntentFactory {
    public static String m(long j2, String str, String str2) {
        return str + j2 + str2;
    }

    public static StringBuilder m(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j2);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    @Override // com.amazon.lastmile.dvicflowmodule.NativeDvicFlowLauncher.DvicIntentFactory
    public Intent createDvicIntent(Activity activity, String str) {
        return NativeModuleInitializer.registerDvicModules$lambda$4(activity, str);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$4(f2);
    }
}
