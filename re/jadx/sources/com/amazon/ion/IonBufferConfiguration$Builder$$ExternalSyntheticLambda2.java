package com.amazon.ion;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import aws.sdk.kotlin.runtime.http.interceptors.AwsSpanInterceptor;
import aws.sdk.kotlin.runtime.http.interceptors.businessmetrics.BusinessMetricsInterceptor;
import com.amazon.lastmile.executioneventsmodule.NativeExecutionEventsModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class IonBufferConfiguration$Builder$$ExternalSyntheticLambda2 implements BufferConfiguration.OversizedValueHandler, NativeExecutionEventsModulePackage.ModuleFactory {
    public static String m(StringBuilder sb, Boolean bool, String str) {
        sb.append(bool);
        sb.append(str);
        return sb.toString();
    }

    public static Function2 m(ComposeUiNode.Companion companion, Composer composer, MeasurePolicy measurePolicy, Composer composer2, CompositionLocalMap compositionLocalMap) {
        Updater.m5712setimpl(composer, measurePolicy, companion.getSetMeasurePolicy());
        Updater.m5712setimpl(composer2, compositionLocalMap, companion.getSetResolvedCompositionLocals());
        return companion.getSetCompositeKeyHash();
    }

    public static KMutableProperty1 m(Class cls, String str, String str2, int i2) {
        return Reflection.mutableProperty1(new MutablePropertyReference1Impl(cls, str, str2, i2));
    }

    public static void m(ArrayList arrayList, AwsSpanInterceptor awsSpanInterceptor) {
        arrayList.add(awsSpanInterceptor);
        arrayList.add(new BusinessMetricsInterceptor());
    }

    @Override // com.amazon.lastmile.executioneventsmodule.NativeExecutionEventsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$2(reactApplicationContext);
    }

    @Override // com.amazon.ion.BufferConfiguration.OversizedValueHandler
    public void onOversizedValue() {
        IonBufferConfiguration.Builder.lambda$static$0();
    }
}
