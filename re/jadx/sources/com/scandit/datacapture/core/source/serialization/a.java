package com.scandit.datacapture.core.source.serialization;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7384a;

    public a(FrameSourceDeserializer owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f7384a = new WeakReference(owner);
    }
}
