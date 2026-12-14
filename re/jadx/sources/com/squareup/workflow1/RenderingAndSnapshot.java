package com.squareup.workflow1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenderingAndSnapshot.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RenderingAndSnapshot<RenderingT> {
    public final RenderingT rendering;
    public final TreeSnapshot snapshot;

    public RenderingAndSnapshot(RenderingT renderingt, TreeSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.rendering = renderingt;
        this.snapshot = snapshot;
    }
}
