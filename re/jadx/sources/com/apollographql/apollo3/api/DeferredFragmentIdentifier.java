package com.apollographql.apollo3.api;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeferredFragmentIdentifier.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class DeferredFragmentIdentifier {
    public final String label;
    public final List<Object> path;

    public DeferredFragmentIdentifier(List<? extends Object> path, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.label = str;
    }

    public static DeferredFragmentIdentifier copy$default(DeferredFragmentIdentifier deferredFragmentIdentifier, List path, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            path = deferredFragmentIdentifier.path;
        }
        if ((i2 & 2) != 0) {
            str = deferredFragmentIdentifier.label;
        }
        deferredFragmentIdentifier.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        return new DeferredFragmentIdentifier(path, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeferredFragmentIdentifier)) {
            return false;
        }
        DeferredFragmentIdentifier deferredFragmentIdentifier = (DeferredFragmentIdentifier) obj;
        return Intrinsics.areEqual(this.path, deferredFragmentIdentifier.path) && Intrinsics.areEqual(this.label, deferredFragmentIdentifier.label);
    }

    public final int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        String str = this.label;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeferredFragmentIdentifier(path=");
        sb.append(this.path);
        sb.append(", label=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.label, sb);
    }
}
