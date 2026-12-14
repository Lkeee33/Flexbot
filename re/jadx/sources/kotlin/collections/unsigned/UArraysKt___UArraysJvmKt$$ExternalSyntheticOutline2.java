package kotlin.collections.unsigned;

import android.view.inputmethod.JoinOrSplitGesture;
import com.amazon.lastmile.indigowidgetregistry.NativeIndigoWidgetRegistryPackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2 implements NativeIndigoWidgetRegistryPackage.ModuleFactory {
    public static /* bridge */ /* synthetic */ JoinOrSplitGesture m(Object obj) {
        return (JoinOrSplitGesture) obj;
    }

    public static Object m(int[] iArr, int i2, Function1 function1) {
        return function1.invoke(UInt.m21619boximpl(UIntArray.m21683getpVg5ArA(iArr, i2)));
    }

    public static String m(Object[] objArr, int i2, Locale locale, String str, String str2) {
        String str3 = String.format(locale, str, Arrays.copyOf(objArr, i2));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static StringBuilder m(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.addAlgorithm(str, str2);
        return new StringBuilder(str3);
    }

    @Override // com.amazon.lastmile.indigowidgetregistry.NativeIndigoWidgetRegistryPackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$16(reactApplicationContext);
    }
}
