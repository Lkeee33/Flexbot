package androidx.constraintlayout.core.state;

import androidx.compose.ui.graphics.drawscope.DrawContext;
import aws.smithy.kotlin.runtime.serde.Deserializer;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import com.amazon.lastmile.dvicpreferencesmodule.NativeDvicPreferencesModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda2 implements Interpolator, NativeDvicPreferencesModulePackage.ModuleFactory {
    public static Deserializer.FieldIterator m(SdkObjectDescriptor.Builder builder, Deserializer deserializer) {
        return deserializer.deserializeStruct(new SdkObjectDescriptor(builder));
    }

    public static String m(int i2, String str, String str2) {
        return str + i2 + str2;
    }

    public static String m(StringBuilder sb, Integer num, String str) {
        sb.append(num);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullExpressionValue(str, str2);
        StringBuilder sb = new StringBuilder(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void m(int i2, DrawContext drawContext, long j2, int i3) {
        InlineMarker.finallyStart(i2);
        drawContext.getCanvas().restore();
        drawContext.mo7107setSizeuvyYCjk(j2);
        InlineMarker.finallyEnd(i3);
    }

    @Override // com.amazon.lastmile.dvicpreferencesmodule.NativeDvicPreferencesModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerDvicModules$lambda$2(reactApplicationContext);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$2(f2);
    }
}
