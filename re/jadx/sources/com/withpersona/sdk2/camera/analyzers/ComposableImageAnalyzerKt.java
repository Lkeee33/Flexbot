package com.withpersona.sdk2.camera.analyzers;

import android.graphics.Rect;
import com.withpersona.sdk2.camera.ImageToAnalyze;
import com.withpersona.sdk2.camera.feed.ViewfinderInfoKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposableImageAnalyzer.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ComposableImageAnalyzerKt {
    public static final Rect getBoundingBox(ImageToAnalyze image, Rect rect, boolean z2) {
        Intrinsics.checkNotNullParameter(image, "image");
        return (!z2 || rect == null) ? new Rect(0, 0, image.getInputImage().zzd, image.getInputImage().zze) : ViewfinderInfoKt.transpose(rect, image.getRotationDegrees());
    }
}
