package com.amazon.geostudiogam.model;

import android.app.Activity;
import android.content.Intent;
import com.amazon.lastmile.robotflowmodule.NativeRobotFlowLauncher;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AddressSuggestion$$ExternalSyntheticOutline1 implements NativeRobotFlowLauncher.RobotIntentFactory, ComponentRegistrarProcessor {
    public static float m(float f2, float f3, float f4, float f5) {
        return (f4 - (f2 * f3)) * f5;
    }

    public static StringBuilder m(ConfigurableProvider configurableProvider, String str, String str2, String str3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        configurableProvider.addAlgorithm(str, aSN1ObjectIdentifier, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void m(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z2 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z2) {
                    executorService.shutdownNow();
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public static void m(String str, Integer num, String str2, StringBuilder sb) {
        sb.append(str + num + str2);
    }

    @Override // com.amazon.lastmile.robotflowmodule.NativeRobotFlowLauncher.RobotIntentFactory
    public Intent createRobotIntent(Activity activity) {
        return NativeModuleInitializer.registerRobotModules$lambda$1(activity);
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List processRegistrar(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }
}
