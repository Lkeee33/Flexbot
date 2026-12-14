package androidx.media3.muxer;

import androidx.camera.core.impl.SurfaceCombination;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import aws.smithy.kotlin.runtime.net.url.UrlPath;
import com.amazon.accesspointdx.common.odin.model.OdinMetricEventModel;
import com.amazon.lastmile.dvicphotomodule.NativeDvicPhotoModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.internal.mlkit_vision_face.zzcp;
import com.google.android.gms.internal.mlkit_vision_face.zzcq;
import com.google.firebase.encoders.FieldDescriptor;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ByteBufferAllocator$$ExternalSyntheticLambda0 implements Interpolator, ByteBufferAllocator, NativeDvicPhotoModulePackage.ModuleFactory {
    public static int m(double d2, int i2, int i3) {
        return (Double.hashCode(d2) + i2) * i3;
    }

    public static OdinMetricEventModel m(String str, String str2) {
        return OdinMetricEventModel.builder().eventName(str).actionType(str2).build();
    }

    public static FieldDescriptor m(zzcq zzcqVar, FieldDescriptor.Builder builder) {
        builder.withProperty(new zzcp(zzcqVar.zza, zzcqVar.zzb));
        return builder.build();
    }

    public static StringBuilder m(String str, int i2, String str2, String str3, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z2);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void m(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize, SurfaceCombination surfaceCombination, SurfaceConfig.ConfigType configType2, SurfaceConfig.ConfigSize configSize2) {
        surfaceCombination.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        surfaceCombination.addSurfaceConfig(SurfaceConfig.create(configType2, configSize2));
    }

    public static void m(UrlPath.Builder builder, String str, String str2, String str3) {
        builder.getClass();
        Intrinsics.checkNotNullParameter(str, str2);
        builder.parseEncoded$runtime_core(str3);
    }

    @Override // androidx.media3.muxer.ByteBufferAllocator
    public ByteBuffer allocate(int i2) {
        return ByteBuffer.allocateDirect(i2);
    }

    @Override // com.amazon.lastmile.dvicphotomodule.NativeDvicPhotoModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerDvicModules$lambda$1(reactApplicationContext);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$1(f2);
    }
}
