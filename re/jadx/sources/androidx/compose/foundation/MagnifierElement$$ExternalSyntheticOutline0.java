package androidx.compose.foundation;

import android.view.inputmethod.SelectGesture;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElementSequence;
import androidx.compose.ui.unit.Dp;
import com.amazon.lastmile.toolbarmodule.NativeToolbarModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnifierElement$$ExternalSyntheticOutline0 implements NativeToolbarModulePackage.ModuleFactory {
    public static ValueElementSequence m(float f2, ValueElementSequence valueElementSequence, String str, InspectorInfo inspectorInfo) {
        valueElementSequence.set(str, Dp.m9503boximpl(f2));
        return inspectorInfo.getProperties();
    }

    public static FieldDescriptor m(zzfa zzfaVar, FieldDescriptor.Builder builder) {
        builder.withProperty(zzfaVar.zzb());
        return builder.build();
    }

    public static String m(String str, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return str + aSN1ObjectIdentifier;
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj) {
        return obj instanceof SelectGesture;
    }

    @Override // com.amazon.lastmile.toolbarmodule.NativeToolbarModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$12(reactApplicationContext);
    }
}
