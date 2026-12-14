package com.amazon.rabbit.android.react;

import aws.smithy.kotlin.runtime.serde.Deserializer;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import aws.smithy.kotlin.runtime.serde.json.JsonDeserializer;
import com.amazon.lastmile.transportrequestoperationsmodule.NativeTransportRequestOperationsModulePackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeModuleInitializer$$ExternalSyntheticLambda54 implements NativeTransportRequestOperationsModulePackage.ModuleFactory {
    public static Deserializer.FieldIterator m(SdkObjectDescriptor.Builder builder, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer.deserializeStruct(new SdkObjectDescriptor(builder));
    }

    public static JsonAdapter m(Moshi moshi, Class cls, String str, String str2) {
        JsonAdapter jsonAdapterAdapter = moshi.adapter(cls, SetsKt__SetsKt.emptySet(), str);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, str2);
        return jsonAdapterAdapter;
    }

    public static JsonAdapter m(Moshi moshi, ParameterizedType parameterizedType, String str, String str2) {
        JsonAdapter jsonAdapterAdapter = moshi.adapter(parameterizedType, SetsKt__SetsKt.emptySet(), str);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, str2);
        return jsonAdapterAdapter;
    }

    public static String m(int i2, String str, String str2, String str3) {
        return str + str2 + i2 + str3;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, Map map) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(map);
        sb.append(str4);
        return sb;
    }

    @Override // com.amazon.lastmile.transportrequestoperationsmodule.NativeTransportRequestOperationsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$8(reactApplicationContext);
    }
}
