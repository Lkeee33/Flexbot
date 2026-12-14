package com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4595b;

    public c(Rect margins, List anchors) {
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        Intrinsics.checkNotNullParameter(margins, "margins");
        this.f4594a = anchors;
        this.f4595b = margins;
    }
}
