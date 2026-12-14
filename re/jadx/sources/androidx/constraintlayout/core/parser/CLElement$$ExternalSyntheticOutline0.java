package androidx.constraintlayout.core.parser;

import androidx.camera.core.impl.SurfaceCombination;
import androidx.camera.core.impl.SurfaceConfig;
import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import com.amazon.lastmile.healthmodule.NativeHealthModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class CLElement$$ExternalSyntheticOutline0 implements NativeHealthModulePackage.ModuleFactory {
    public static SurfaceCombination m(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize, SurfaceCombination surfaceCombination, ArrayList arrayList, SurfaceCombination surfaceCombination2) {
        surfaceCombination.addSurfaceConfig(SurfaceConfig.create(configType, configSize));
        arrayList.add(surfaceCombination2);
        return new SurfaceCombination();
    }

    public static SdkObjectDescriptor.Builder m(SdkFieldDescriptor sdkFieldDescriptor) {
        SdkObjectDescriptor.Builder builder = new SdkObjectDescriptor.Builder();
        builder.field(sdkFieldDescriptor);
        return builder;
    }

    public static void m(long j2, String str, String str2, StringBuilder sb) {
        sb.append(j2);
        sb.append(str);
        sb.append(str2);
    }

    public static void m(Boolean bool, String str, String str2, String str3, StringBuilder sb) {
        sb.append(bool);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    @Override // com.amazon.lastmile.healthmodule.NativeHealthModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$9(reactApplicationContext);
    }
}
