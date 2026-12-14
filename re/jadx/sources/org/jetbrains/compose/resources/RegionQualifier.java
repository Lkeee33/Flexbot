package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Qualifier.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 1)
public final class RegionQualifier implements Qualifier {
    public static final int $stable = 0;
    public final String region;

    public RegionQualifier(String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.region = region;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RegionQualifier.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.region, ((RegionQualifier) obj).region);
    }

    public final int hashCode() {
        return this.region.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RegionQualifier(region='", this.region, "')");
    }
}
