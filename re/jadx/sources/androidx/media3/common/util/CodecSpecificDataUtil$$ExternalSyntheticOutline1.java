package androidx.media3.common.util;

import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import com.amazon.lastmile.pickupmodule.NativePickupModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.security.spec.KeySpec;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class CodecSpecificDataUtil$$ExternalSyntheticOutline1 implements DoubleFunction, NativePickupModulePackage.ModuleFactory {
    public static String m(int i2, String str, String str2) {
        return str + str2 + i2;
    }

    public static String m(KeySpec keySpec, StringBuilder sb, String str) {
        sb.append(keySpec.getClass());
        sb.append(str);
        return sb.toString();
    }

    @Override // com.amazon.lastmile.pickupmodule.NativePickupModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$13(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return ColorSpaces.Bt2020Hlg$lambda$0(d2);
    }
}
