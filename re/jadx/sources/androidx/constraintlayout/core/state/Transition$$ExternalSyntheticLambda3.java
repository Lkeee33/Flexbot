package androidx.constraintlayout.core.state;

import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import com.amazon.lastmile.dvicflowmodule.NativeDvicFlowModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda3 implements Interpolator, NativeDvicFlowModulePackage.ModuleFactory {
    public static SdkObjectDescriptor.Builder m(SdkFieldDescriptor sdkFieldDescriptor, SdkFieldDescriptor sdkFieldDescriptor2, SdkFieldDescriptor sdkFieldDescriptor3, SdkFieldDescriptor sdkFieldDescriptor4) {
        SdkObjectDescriptor.Builder builder = new SdkObjectDescriptor.Builder();
        builder.field(sdkFieldDescriptor);
        builder.field(sdkFieldDescriptor2);
        builder.field(sdkFieldDescriptor3);
        builder.field(sdkFieldDescriptor4);
        return builder;
    }

    public static Object m(int i2, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i2);
    }

    @Override // com.amazon.lastmile.dvicflowmodule.NativeDvicFlowModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerDvicModules$lambda$3(reactApplicationContext);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$3(f2);
    }
}
