package com.scandit.datacapture.core.common.feedback;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AssetSound extends Sound {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5860a;

    public AssetSound(String assetName) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        this.f5860a = assetName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssetSound)) {
            return false;
        }
        return Intrinsics.areEqual(this.f5860a, ((AssetSound) obj).f5860a);
    }

    public final int hashCode() {
        return this.f5860a.hashCode();
    }
}
