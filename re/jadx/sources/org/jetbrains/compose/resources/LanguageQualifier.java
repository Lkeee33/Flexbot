package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Qualifier.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 1)
public final class LanguageQualifier implements Qualifier {
    public static final int $stable = 0;
    public final String language;

    public LanguageQualifier(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.language = language;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LanguageQualifier.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.language, ((LanguageQualifier) obj).language);
    }

    public final int hashCode() {
        return this.language.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LanguageQualifier(language='", this.language, "')");
    }
}
