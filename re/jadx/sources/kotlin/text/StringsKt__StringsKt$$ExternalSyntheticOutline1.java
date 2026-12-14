package kotlin.text;

import aws.smithy.kotlin.runtime.collections.AttributesBuilder;
import aws.smithy.kotlin.runtime.http.operation.OperationMetrics;
import aws.smithy.kotlin.runtime.http.operation.SdkOperationTelemetry;
import com.amazon.ion.IonBufferConfiguration;
import com.amazon.lastmile.assignworkflowmessagebusmodule.NativeAssignWorkflowMessageBusModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class StringsKt__StringsKt$$ExternalSyntheticOutline1 implements IonBufferConfiguration.OversizedSymbolTableHandler, NativeAssignWorkflowMessageBusModulePackage.ModuleFactory {
    public static AttributesBuilder m(SdkOperationTelemetry sdkOperationTelemetry, OperationMetrics operationMetrics, String str, String str2) {
        sdkOperationTelemetry.setMetrics(operationMetrics);
        AttributesBuilder attributesBuilder = new AttributesBuilder();
        attributesBuilder.to(str, str2);
        return attributesBuilder;
    }

    public static Object m(CharSequence charSequence, int i2, Function1 function1) {
        return function1.invoke(Character.valueOf(charSequence.charAt(i2)));
    }

    public static void m(StringBuilder sb, Long l2, String str, String str2, String str3) {
        sb.append(l2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void m(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    @Override // com.amazon.lastmile.assignworkflowmessagebusmodule.NativeAssignWorkflowMessageBusModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$21(reactApplicationContext);
    }

    @Override // com.amazon.ion.IonBufferConfiguration.OversizedSymbolTableHandler
    public void onOversizedSymbolTable() {
        IonBufferConfiguration.Builder.throwDueToUnexpectedOversizedValue();
    }
}
