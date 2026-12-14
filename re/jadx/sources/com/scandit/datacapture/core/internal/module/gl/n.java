package com.scandit.datacapture.core.internal.module.gl;

import com.scandit.datacapture.core.internal.module.ui.video.NativeCopiedCameraTexture;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NativeCopiedCameraTexture f6319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NativeCopiedCameraTexture f6320e;

    public n() {
        m textureProducer = m.f6315a;
        Intrinsics.checkNotNullParameter(textureProducer, "textureProducer");
        this.f6316a = textureProducer;
        this.f6317b = new ArrayList();
        this.f6318c = new ArrayList();
    }
}
