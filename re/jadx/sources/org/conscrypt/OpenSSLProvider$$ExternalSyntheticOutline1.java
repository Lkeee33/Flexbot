package org.conscrypt;

import android.content.Context;
import android.content.Intent;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import com.amazon.lastmile.surveyflowmodule.NativeSurveyFlowModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.HashMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class OpenSSLProvider$$ExternalSyntheticOutline1 implements DoubleFunction, NativeSurveyFlowModulePackage.ModuleFactory {
    public static Intent m(Context context, Class cls, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra(str, str2);
        return intent;
    }

    public static void m(int i2, Integer num, String str, String str2, HashMap map) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i2));
    }

    public static void m(StringBuilder sb, String str, String str2, OpenSSLProvider openSSLProvider, String str3) {
        sb.append(str);
        sb.append(str2);
        openSSLProvider.put(str3, sb.toString());
    }

    @Override // com.amazon.lastmile.surveyflowmodule.NativeSurveyFlowModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerSurveyModules$lambda$0(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return ColorSpaces.Bt2020Pq$lambda$0(d2);
    }
}
