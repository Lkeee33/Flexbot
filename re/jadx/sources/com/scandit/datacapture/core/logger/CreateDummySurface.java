package com.scandit.datacapture.core.logger;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class CreateDummySurface extends Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7336e;

    public CreateDummySurface(List eglClientApis, List eglExtensions) {
        Intrinsics.checkNotNullParameter(eglClientApis, "eglClientApis");
        Intrinsics.checkNotNullParameter(eglExtensions, "eglExtensions");
        this.f7335d = eglClientApis;
        this.f7336e = eglExtensions;
    }
}
