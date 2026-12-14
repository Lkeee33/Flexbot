package org.conscrypt;

import android.content.SharedPreferences;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import com.amazon.lastmile.pickupsummarymodule.NativePickupSummaryModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.HashMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class OpenSSLProvider$$ExternalSyntheticOutline0 implements DoubleFunction, NativePickupSummaryModulePackage.ModuleFactory {
    public static long m(long j2, long j3, long j4, long j5) {
        return (j2 * j3) + j4 + j5;
    }

    public static StringBuilder m(OpenSSLProvider openSSLProvider, String str, String str2, String str3, String str4) {
        openSSLProvider.put(str, str2);
        openSSLProvider.put(str3, str4);
        return new StringBuilder();
    }

    public static void m(int i2, int i3, String str, String str2, HashMap map) {
        map.put(str, Integer.valueOf(i2));
        map.put(str2, Integer.valueOf(i3));
    }

    public static void m(SharedPreferences sharedPreferences, String str, boolean z2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(str, z2);
        editorEdit.apply();
    }

    @Override // com.amazon.lastmile.pickupsummarymodule.NativePickupSummaryModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$14(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return ColorSpaces.Bt2020Hlg$lambda$1(d2);
    }
}
