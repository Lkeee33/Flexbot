package com.amazon.geostudiogam.model;

import com.amazon.lastmile.workflowlauncher.NativeWorkflowLauncherPackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyFactorySpi;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AttributeSummary$$ExternalSyntheticOutline0 implements NativeWorkflowLauncherPackage.ModuleFactory {
    public static double m(double d2, double d3, double d4, double d5) {
        return ((d2 * d3) + d4) / d5;
    }

    public static String m(String str, String str2, StringBuilder sb, List list) {
        sb.append(str + list);
        sb.append(str2);
        return sb.toString();
    }

    public static void m(BouncyCastleProvider bouncyCastleProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        bouncyCastleProvider.addKeyInfoConverter(aSN1ObjectIdentifier, new SPHINCSPlusKeyFactorySpi());
    }

    @Override // com.amazon.lastmile.workflowlauncher.NativeWorkflowLauncherPackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerHomescreenModules$lambda$1(reactApplicationContext);
    }
}
