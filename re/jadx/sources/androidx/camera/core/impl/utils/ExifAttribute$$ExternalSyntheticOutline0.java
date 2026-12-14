package androidx.camera.core.impl.utils;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.compose.runtime.collection.MutableVector;
import androidx.media3.common.audio.DefaultGainProvider;
import com.amazon.lastmile.pioneerslice.NativePioneerSlicePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.material.internal.MultiViewUpdateListener;
import java.lang.reflect.Type;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExifAttribute$$ExternalSyntheticOutline0 implements DefaultGainProvider.FadeProvider, NativePioneerSlicePackage.ModuleFactory, MultiViewUpdateListener.Listener {
    public static Object m(MutableVector mutableVector, int i2) {
        return mutableVector.removeAt(mutableVector.getSize() - i2);
    }

    public static String m(String str, char c2) {
        return str + c2;
    }

    public static String m(String str, String str2, String str3, String str4, ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm(str, str2);
        return str3 + str4;
    }

    public static String m(String str, Type type) {
        return str + type;
    }

    @Override // com.amazon.lastmile.pioneerslice.NativePioneerSlicePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerPioneerSliceModule$lambda$0(reactApplicationContext);
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j2, long j3) {
        return DefaultGainProvider.lambda$static$2(j2, j3);
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        MultiViewUpdateListener.setTranslationX(valueAnimator, view);
    }
}
