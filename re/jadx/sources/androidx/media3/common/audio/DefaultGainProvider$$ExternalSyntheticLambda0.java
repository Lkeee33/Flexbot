package androidx.media3.common.audio;

import android.view.inputmethod.SelectRangeGesture;
import com.amazon.lastmile.timemodule.NativeTimeModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DefaultGainProvider$$ExternalSyntheticLambda0 implements DefaultGainProvider.FadeProvider, NativeTimeModulePackage.ModuleFactory {
    public static /* bridge */ /* synthetic */ SelectRangeGesture m(Object obj) {
        return (SelectRangeGesture) obj;
    }

    public static String m(char c2, StringBuilder sb, boolean z2) {
        sb.append(z2);
        sb.append(c2);
        return sb.toString();
    }

    public static String m(Object obj, String str) {
        return str.concat(obj.getClass().getName());
    }

    public static void m(String str, String str2, String str3, StringBuilder sb, ConfigurableProvider configurableProvider) {
        sb.append(str);
        sb.append(str2);
        configurableProvider.addAlgorithm(str3, sb.toString());
    }

    @Override // com.amazon.lastmile.timemodule.NativeTimeModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$8(reactApplicationContext);
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j2, long j3) {
        return DefaultGainProvider.lambda$static$0(j2, j3);
    }
}
