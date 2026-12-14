package com.google.android.datatransport.runtime;

import aws.sdk.kotlin.runtime.http.middleware.RecursionDetection;
import aws.sdk.kotlin.runtime.http.middleware.UserAgent;
import aws.smithy.kotlin.runtime.http.operation.SdkHttpOperation;
import com.amazon.ion.BufferConfiguration;
import com.amazon.ion.IonBufferConfiguration;
import com.amazon.lastmile.assignworkflowdatamodule.NativeAssignWorkflowDataModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class TransportImpl$$ExternalSyntheticLambda0 implements BufferConfiguration.OversizedValueHandler, NativeAssignWorkflowDataModulePackage.ModuleFactory {
    public static int m(CharSequence charSequence, String str, Function1 function1, String str2) {
        Intrinsics.checkNotNullParameter(charSequence, str);
        Intrinsics.checkNotNullParameter(function1, str2);
        return charSequence.length();
    }

    public static RecursionDetection m(UserAgent userAgent, String str, SdkHttpOperation sdkHttpOperation, int i2, String str2) {
        Intrinsics.checkNotNullParameter(userAgent, str);
        userAgent.install(sdkHttpOperation);
        RecursionDetection recursionDetection = new RecursionDetection(i2);
        Intrinsics.checkNotNullParameter(recursionDetection, str2);
        return recursionDetection;
    }

    public static void m(Integer num, String str, String str2, String str3, StringBuilder sb) {
        sb.append(num);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    @Override // com.amazon.lastmile.assignworkflowdatamodule.NativeAssignWorkflowDataModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$20(reactApplicationContext);
    }

    @Override // com.amazon.ion.BufferConfiguration.OversizedValueHandler
    public void onOversizedValue() {
        IonBufferConfiguration.Builder.throwDueToUnexpectedOversizedValue();
    }
}
