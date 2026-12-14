package androidx.activity;

import androidx.compose.runtime.Composer;
import com.amazon.ion.BufferConfiguration;
import com.amazon.ion.IonBufferConfiguration;
import com.amazon.lastmile.helpercheckinflowmodule.NativeHelperCheckinFlowModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BackEventCompat$$ExternalSyntheticOutline3 implements BufferConfiguration.DataHandler, NativeHelperCheckinFlowModulePackage.ModuleFactory {
    public static String m(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
        return sb.toString();
    }

    public static String m(StringBuilder sb, long j2, char c2) {
        sb.append(j2);
        sb.append(c2);
        return sb.toString();
    }

    public static ArrayList m(LinkedHashMap linkedHashMap, String str) {
        ArrayList arrayList = new ArrayList();
        linkedHashMap.put(str, arrayList);
        return arrayList;
    }

    public static void m(StringBuilder sb, Boolean bool, String str, Boolean bool2, String str2) {
        sb.append(bool);
        sb.append(str);
        sb.append(bool2);
        sb.append(str2);
    }

    public static void m(Function2 function2, int i2, Composer composer, int i3) {
        composer.updateRememberedValue(Integer.valueOf(i2));
        composer.apply(Integer.valueOf(i3), function2);
    }

    @Override // com.amazon.lastmile.helpercheckinflowmodule.NativeHelperCheckinFlowModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$3(reactApplicationContext);
    }

    @Override // com.amazon.ion.BufferConfiguration.DataHandler
    public void onData(int i2) {
        IonBufferConfiguration.Builder.lambda$static$1(i2);
    }
}
