package kotlin.collections.unsigned;

import android.view.inputmethod.InsertGesture;
import com.amazon.lastmile.deviceutilsmodule.NativeDeviceUtilsModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3 implements NativeDeviceUtilsModulePackage.ModuleFactory {
    public static Object m(byte[] bArr, int i2, Function1 function1) {
        return function1.invoke(UByte.m21549boximpl(UByteArray.m21611getw2LRezQ(bArr, i2)));
    }

    public static String m(int i2, String str, String str2) {
        String strSubstring = str.substring(i2, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
        return strSubstring;
    }

    public static KClass m(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, str);
        return Reflection.getOrCreateKotlinClass(obj.getClass());
    }

    public static void m(StringBuilder sb, ASN1ObjectIdentifier aSN1ObjectIdentifier, ConfigurableProvider configurableProvider, String str) {
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb.toString(), str);
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj) {
        return obj instanceof InsertGesture;
    }

    @Override // com.amazon.lastmile.deviceutilsmodule.NativeDeviceUtilsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$1(reactApplicationContext);
    }
}
