package com.amazon.geo.routingv2.util;

import android.view.inputmethod.JoinOrSplitGesture;
import com.amazon.lastmile.scannermodule.NativeScannerModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import java.util.List;
import java.util.UUID;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class WayfindingUtils$$ExternalSyntheticOutline0 implements NativeScannerModulePackage.ViewManagerFactory {
    public static Object m(short[] sArr, int i2, Function1 function1) {
        return function1.invoke(UShort.m21763boximpl(UShortArray.m21825getMh2AYeg(sArr, i2)));
    }

    public static String m(String str, UUID uuid) {
        return str + uuid;
    }

    public static StringBuilder m(String str, String str2, StringBuilder sb, ASN1ObjectIdentifier aSN1ObjectIdentifier, ConfigurableProvider configurableProvider) {
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb.toString(), str);
        return new StringBuilder(str2);
    }

    public static void m(zzfa zzfaVar, FieldDescriptor.Builder builder) {
        builder.withProperty(zzfaVar.zzb());
        builder.build();
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj) {
        return obj instanceof JoinOrSplitGesture;
    }

    @Override // com.amazon.lastmile.scannermodule.NativeScannerModulePackage.ViewManagerFactory
    public List create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$15(reactApplicationContext);
    }
}
