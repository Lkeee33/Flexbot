package com.amazon.identity.auth.device.token;

import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import com.amazon.lastmile.safetyenforcementmodule.NativeSafetyEnforcementModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.IOException;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class j$a$$ExternalSyntheticOutline0 implements DoubleFunction, NativeSafetyEnforcementModulePackage.ModuleFactory {
    public static String m(IOException iOException, StringBuilder sb) {
        sb.append(iOException.getMessage());
        return sb.toString();
    }

    public static String m(StringBuilder sb, Long l2, String str) {
        sb.append(l2);
        sb.append(str);
        return sb.toString();
    }

    public static CoroutineScope m(CompletableJob completableJob) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(completableJob));
    }

    @Override // com.amazon.lastmile.safetyenforcementmodule.NativeSafetyEnforcementModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$18(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return Rgb.DoubleIdentity$lambda$0(d2);
    }
}
