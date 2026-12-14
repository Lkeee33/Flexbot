package androidx.media3.common.audio;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.View;
import com.google.android.material.internal.MultiViewUpdateListener;
import java.util.ArrayList;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DefaultGainProvider$$ExternalSyntheticLambda3 implements DefaultGainProvider.FadeProvider, MultiViewUpdateListener.Listener {
    public static int m(int i2, ArrayList arrayList, int i3, int i4) {
        arrayList.add(Integer.valueOf(i2));
        return i3 + i4;
    }

    public static String m(Class cls, String str) {
        return str + cls;
    }

    public static StringBuilder m(String str, String str2, String str3, StringBuilder sb, ConfigurableProvider configurableProvider) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        return sb2;
    }

    public static void m(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j2, long j3) {
        return DefaultGainProvider.lambda$static$3(j2, j3);
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        MultiViewUpdateListener.setScale(valueAnimator, view);
    }
}
