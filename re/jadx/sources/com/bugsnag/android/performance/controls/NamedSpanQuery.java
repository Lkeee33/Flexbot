package com.bugsnag.android.performance.controls;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.bugsnag.android.performance.Span;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NamedSpanQuery.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class NamedSpanQuery implements SpanQuery<Span> {
    public final String name;

    public NamedSpanQuery(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static NamedSpanQuery copy$default(NamedSpanQuery namedSpanQuery, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = namedSpanQuery.name;
        }
        namedSpanQuery.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new NamedSpanQuery(name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NamedSpanQuery) && Intrinsics.areEqual(this.name, ((NamedSpanQuery) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("NamedSpanQuery(name="));
    }
}
