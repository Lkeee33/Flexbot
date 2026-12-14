package com.scandit.datacapture.core.internal.module.source.dynamicresolution;

import com.scandit.datacapture.core.source.FrameSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameSource f6691a;

    public p(FrameSource frameSource) {
        Intrinsics.checkNotNullParameter(frameSource, "frameSource");
        this.f6691a = frameSource;
    }

    @Override // com.scandit.datacapture.core.internal.module.source.dynamicresolution.q
    public final FrameSource a() {
        return this.f6691a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.areEqual(this.f6691a, ((p) obj).f6691a);
    }

    public final int hashCode() {
        return this.f6691a.hashCode();
    }

    public final String toString() {
        return "Stopped(frameSource=" + this.f6691a + ')';
    }
}
