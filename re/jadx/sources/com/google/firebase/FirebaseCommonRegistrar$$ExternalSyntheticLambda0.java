package com.google.firebase;

import android.content.Context;
import android.view.inputmethod.SelectGesture;
import androidx.compose.ui.internal.InlineClassHelperKt;
import aws.smithy.kotlin.runtime.http.operation.SdkHttpOperation;
import aws.smithy.kotlin.runtime.http.operation.SdkHttpOperationBuilder;
import aws.smithy.kotlin.runtime.http.operation.SdkOperationExecution;
import com.amazon.geostudiogam.DefaultGeoStudioGamClient;
import com.amazon.lastmile.rabbitmetricsmodule.NativeRabbitMetricsModulePackage;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.security.Key;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class FirebaseCommonRegistrar$$ExternalSyntheticLambda0 implements NativeRabbitMetricsModulePackage.ModuleFactory, LibraryVersionComponent.VersionExtractor {
    public static int m(int i2, int i3, byte[] bArr) {
        return (Arrays.hashCode(bArr) + i2) * i3;
    }

    public static /* bridge */ /* synthetic */ SelectGesture m(Object obj) {
        return (SelectGesture) obj;
    }

    public static SdkHttpOperation m(DefaultGeoStudioGamClient defaultGeoStudioGamClient, SdkOperationExecution sdkOperationExecution, SdkHttpOperationBuilder sdkHttpOperationBuilder) {
        sdkOperationExecution.setRetryStrategy(defaultGeoStudioGamClient.getConfig().getRetryStrategy());
        sdkOperationExecution.setRetryPolicy(defaultGeoStudioGamClient.getConfig().getRetryPolicy());
        return sdkHttpOperationBuilder.build();
    }

    public static String m(String str, String str2, boolean z2) {
        return str + z2 + str2;
    }

    public static String m(Key key, StringBuilder sb, String str) {
        sb.append(key.getClass());
        sb.append(str);
        return sb.toString();
    }

    public static Iterator m(Sequence sequence, String str, Function1 function1, String str2) {
        Intrinsics.checkNotNullParameter(sequence, str);
        Intrinsics.checkNotNullParameter(function1, str2);
        return sequence.iterator();
    }

    public static KotlinNothingValueException m(String str) {
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(str);
        return new KotlinNothingValueException();
    }

    public static void m(Exception exc, String str, String str2, String str3) {
        RLog.e(str3, str + str2, exc);
    }

    @Override // com.amazon.lastmile.rabbitmetricsmodule.NativeRabbitMetricsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$4(reactApplicationContext);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Context context) {
        return FirebaseCommonRegistrar.lambda$getComponents$0(context);
    }
}
