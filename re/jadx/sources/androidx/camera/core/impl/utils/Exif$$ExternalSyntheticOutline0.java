package androidx.camera.core.impl.utils;

import androidx.compose.ui.node.LayoutNode;
import androidx.media3.common.audio.DefaultGainProvider;
import com.amazon.lastmile.translationmodule.NativeTranslationModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.internal.mlkit_vision_common.zzad;
import com.google.android.gms.internal.mlkit_vision_common.zzae;
import com.google.firebase.encoders.FieldDescriptor;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Exif$$ExternalSyntheticOutline0 implements DefaultGainProvider.FadeProvider, NativeTranslationModulePackage.ModuleFactory {
    public static float m(float f2, float f3, float f4, float f5) {
        return (f4 - (f2 * f3)) / f5;
    }

    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 * i3) / i4) + i5;
    }

    public static int m(LayoutNode layoutNode) {
        return layoutNode.getNodes().getHead().getAggregateChildKindSet();
    }

    public static FieldDescriptor m(zzae zzaeVar, FieldDescriptor.Builder builder) {
        builder.withProperty(new zzad(zzaeVar.zza, zzaeVar.zzb));
        return builder.build();
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void m(StringBuilder sb, String str, ConfigurableProvider configurableProvider, String str2) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, sb.toString());
    }

    @Override // com.amazon.lastmile.translationmodule.NativeTranslationModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$9(reactApplicationContext);
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j2, long j3) {
        return DefaultGainProvider.lambda$static$1(j2, j3);
    }
}
