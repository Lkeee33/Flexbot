package com.scandit.datacapture.core.internal.module.source.dynamicresolution;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class w implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6696a;

    public w(m settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.f6696a = settings;
    }

    @Override // com.scandit.datacapture.core.internal.module.source.dynamicresolution.y
    public final m a() {
        return this.f6696a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.areEqual(this.f6696a, ((w) obj).f6696a);
    }

    public final int hashCode() {
        return this.f6696a.hashCode();
    }

    public final String toString() {
        return "Enabled(settings=" + this.f6696a + ')';
    }
}
