package org.jetbrains.compose.resources;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceEnvironment.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 1)
public final class ResourceEnvironment {
    public static final int $stable = 0;
    public final DensityQualifier density;
    public final LanguageQualifier language;
    public final RegionQualifier region;
    public final ThemeQualifier theme;

    public ResourceEnvironment(LanguageQualifier language, RegionQualifier region, ThemeQualifier theme, DensityQualifier density) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(density, "density");
        this.language = language;
        this.region = region;
        this.theme = theme;
        this.density = density;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ResourceEnvironment.class != obj.getClass()) {
            return false;
        }
        ResourceEnvironment resourceEnvironment = (ResourceEnvironment) obj;
        return Intrinsics.areEqual(this.language, resourceEnvironment.language) && Intrinsics.areEqual(this.region, resourceEnvironment.region) && this.theme == resourceEnvironment.theme && this.density == resourceEnvironment.density;
    }

    public final int hashCode() {
        return this.density.hashCode() + ((this.theme.hashCode() + c$$ExternalSyntheticOutline0.m(this.language.language.hashCode() * 31, 31, this.region.region)) * 31);
    }
}
