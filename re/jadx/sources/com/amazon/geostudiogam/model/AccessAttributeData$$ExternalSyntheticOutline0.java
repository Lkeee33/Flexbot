package com.amazon.geostudiogam.model;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.compose.ui.layout.Measurable;
import com.amazon.lastmile.journeyidentitymodule.NativeJourneyIdentityModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.material.internal.MultiViewUpdateListener;
import java.util.ArrayList;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AccessAttributeData$$ExternalSyntheticOutline0 implements NativeJourneyIdentityModulePackage.ModuleFactory, MultiViewUpdateListener.Listener {
    public static int m(Measurable measurable, long j2, ArrayList arrayList, int i2, int i3) {
        arrayList.add(measurable.mo8081measureBRTryo0(j2));
        return i2 + i3;
    }

    public static String m(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str + str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm(str, str2);
        configurableProvider.addAlgorithm(str3, str4);
        return new StringBuilder();
    }

    public static void m(Class cls, StringBuilder sb, String str) {
        sb.append(cls.getName());
        sb.append(str);
    }

    @Override // com.amazon.lastmile.journeyidentitymodule.NativeJourneyIdentityModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerJourneyIdentityModule$lambda$0(reactApplicationContext);
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        MultiViewUpdateListener.setTranslationY(valueAnimator, view);
    }
}
