package androidx.media3.common;

import android.view.SurfaceView;
import androidx.compose.runtime.Composer;
import com.google.gson.stream.JsonWriter;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DebugViewProvider$$ExternalSyntheticLambda0 implements DebugViewProvider {
    public static NoWhenBranchMatchedException m(Composer composer, int i2) {
        composer.startReplaceGroup(i2);
        composer.endReplaceGroup();
        return new NoWhenBranchMatchedException();
    }

    public static void m(int i2, JsonWriter jsonWriter, String str) {
        jsonWriter.value(Integer.valueOf(i2));
        jsonWriter.name(str);
    }

    @Override // androidx.media3.common.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i2, int i3) {
        return DebugViewProvider.lambda$static$0(i2, i3);
    }
}
