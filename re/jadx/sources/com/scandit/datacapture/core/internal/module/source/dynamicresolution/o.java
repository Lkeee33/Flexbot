package com.scandit.datacapture.core.internal.module.source.dynamicresolution;

import com.scandit.datacapture.core.source.FrameSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameSource f6690a;

    public o(FrameSource frameSource) {
        Intrinsics.checkNotNullParameter(frameSource, "frameSource");
        this.f6690a = frameSource;
    }

    @Override // com.scandit.datacapture.core.internal.module.source.dynamicresolution.q
    public final FrameSource a() {
        return this.f6690a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.areEqual(this.f6690a, ((o) obj).f6690a);
    }

    public final int hashCode() {
        return this.f6690a.hashCode();
    }

    public final String toString() {
        return "Started(frameSource=" + this.f6690a + ')';
    }
}
