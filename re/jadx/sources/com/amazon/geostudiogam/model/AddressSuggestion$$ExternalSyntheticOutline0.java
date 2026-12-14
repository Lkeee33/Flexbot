package com.amazon.geostudiogam.model;

import android.animation.ValueAnimator;
import android.view.View;
import com.amazon.lastmile.robotflowmodule.NativeRobotFlowModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.material.internal.MultiViewUpdateListener;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AddressSuggestion$$ExternalSyntheticOutline0 implements NativeRobotFlowModulePackage.ModuleFactory, MultiViewUpdateListener.Listener {
    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 / i3) * i4) + i5;
    }

    public static StringBuilder m(String str, String str2, StringBuilder sb, ASN1ObjectIdentifier aSN1ObjectIdentifier, ConfigurableProvider configurableProvider) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, aSN1ObjectIdentifier, sb.toString());
        return new StringBuilder();
    }

    public static void m(String str, Boolean bool, String str2, StringBuilder sb) {
        sb.append(str + bool + str2);
    }

    @Override // com.amazon.lastmile.robotflowmodule.NativeRobotFlowModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerRobotModules$lambda$0(reactApplicationContext);
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        MultiViewUpdateListener.setAlpha(valueAnimator, view);
    }
}
