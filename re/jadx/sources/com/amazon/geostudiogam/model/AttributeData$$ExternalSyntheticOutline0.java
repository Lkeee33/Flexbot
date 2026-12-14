package com.amazon.geostudiogam.model;

import com.amazon.lastmile.indigotabbar.NativeIndigoTabBarPackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.amazon.rabbit.platform.logging.Logger;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.jcajce.provider.snova.SnovaKeyFactorySpi;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AttributeData$$ExternalSyntheticOutline0 implements NativeIndigoTabBarPackage.ModuleFactory {
    public static double m(double d2, double d3, double d4, double d5) {
        return ((d2 - d3) * d4) + d5;
    }

    public static void m(String str, Object obj, Logger logger, String str2, Throwable th) {
        logger.i(str2, str + obj, th);
    }

    public static void m(String str, String str2, StringBuilder sb, List list) {
        sb.append(str + list + str2);
    }

    public static void m(BouncyCastleProvider bouncyCastleProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        bouncyCastleProvider.addKeyInfoConverter(aSN1ObjectIdentifier, new SnovaKeyFactorySpi());
    }

    @Override // com.amazon.lastmile.indigotabbar.NativeIndigoTabBarPackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerHomescreenModules$lambda$0(reactApplicationContext);
    }
}
