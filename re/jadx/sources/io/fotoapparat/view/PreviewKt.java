package io.fotoapparat.view;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Preview.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PreviewKt {
    public static final Preview.Surface toPreview(SurfaceHolder receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return new Preview.Surface(receiver$0);
    }

    public static final Preview.Texture toPreview(SurfaceTexture receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return new Preview.Texture(receiver$0);
    }
}
