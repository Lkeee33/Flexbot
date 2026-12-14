package androidx.compose.foundation;

import android.view.inputmethod.DeleteRangeGesture;
import androidx.compose.ui.unit.Dp;
import com.amazon.lastmile.colorschememodule.NativeColorSchemeModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.crypto.tink.shaded.protobuf.CodedOutputStream;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnifierElement$$ExternalSyntheticOutline1 implements NativeColorSchemeModulePackage.ModuleFactory {
    public static int m(float f2, int i2, int i3) {
        return (Dp.m9511hashCodeimpl(f2) + i2) * i3;
    }

    public static int m(int i2, int i3, int i4, int i5) {
        return CodedOutputStream.computeUInt32SizeNoTag(i2) + i3 + i4 + i5;
    }

    public static String m(Class cls, String str) {
        return (str + cls).toString();
    }

    public static String m(String str, AlgorithmParameterSpec algorithmParameterSpec) {
        return str + algorithmParameterSpec;
    }

    public static String m(StringBuilder sb, Integer num, char c2) {
        sb.append(num);
        sb.append(c2);
        return sb.toString();
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj) {
        return obj instanceof DeleteRangeGesture;
    }

    @Override // com.amazon.lastmile.colorschememodule.NativeColorSchemeModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$13(reactApplicationContext);
    }
}
