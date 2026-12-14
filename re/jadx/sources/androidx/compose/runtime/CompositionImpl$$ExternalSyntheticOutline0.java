package androidx.compose.runtime;

import androidx.camera.core.impl.SurfaceCombination;
import com.amazon.lastmile.dvicpersistencemodule.NativeDvicPersistenceModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class CompositionImpl$$ExternalSyntheticOutline0 implements NativeDvicPersistenceModulePackage.ModuleFactory {
    public static SurfaceCombination m(ArrayList arrayList, SurfaceCombination surfaceCombination) {
        arrayList.add(surfaceCombination);
        return new SurfaceCombination();
    }

    public static StringBuilder m(String str, String str2, String str3, List list, List list2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(list);
        sb.append(str2);
        sb.append(list2);
        sb.append(str3);
        return sb;
    }

    public static KotlinNothingValueException m(String str) {
        ComposerKt.composeRuntimeError(str);
        return new KotlinNothingValueException();
    }

    @Override // com.amazon.lastmile.dvicpersistencemodule.NativeDvicPersistenceModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerDvicModules$lambda$0(reactApplicationContext);
    }
}
