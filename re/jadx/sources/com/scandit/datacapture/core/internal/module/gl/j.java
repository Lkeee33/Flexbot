package com.scandit.datacapture.core.internal.module.gl;

import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeTextureBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NativeTextureBinding f6283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size2 f6284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6285d;

    public j(ArrayList textureTransformation, NativeTextureBinding sourceFrame, Size2 frameSize, boolean z2) {
        Intrinsics.checkNotNullParameter(textureTransformation, "textureTransformation");
        Intrinsics.checkNotNullParameter(sourceFrame, "sourceFrame");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        this.f6282a = textureTransformation;
        this.f6283b = sourceFrame;
        this.f6284c = frameSize;
        this.f6285d = z2;
    }
}
