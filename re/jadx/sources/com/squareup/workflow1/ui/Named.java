package com.squareup.workflow1.ui;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Named.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Named<W> implements Compatible {
    public final String compatibilityKey;
    public final String name;
    public final W wrapped;

    public Named(W wrapped, String name) {
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(name, "name");
        this.wrapped = wrapped;
        this.name = name;
        if (StringsKt__StringsKt.isBlank(name)) {
            throw new IllegalArgumentException("name must not be blank.");
        }
        Compatible.Companion.getClass();
        this.compatibilityKey = Compatible.Companion.keyFor(wrapped, name);
    }

    public static Named copy$default(Named named, Object wrapped, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wrapped = named.wrapped;
        }
        if ((i2 & 2) != 0) {
            name = named.name;
        }
        named.getClass();
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        Intrinsics.checkNotNullParameter(name, "name");
        return new Named(wrapped, name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Named)) {
            return false;
        }
        Named named = (Named) obj;
        return Intrinsics.areEqual(this.wrapped, named.wrapped) && Intrinsics.areEqual(this.name, named.name);
    }

    @Override // com.squareup.workflow1.ui.Compatible
    public final String getCompatibilityKey() {
        return this.compatibilityKey;
    }

    public final int hashCode() {
        return this.name.hashCode() + (this.wrapped.hashCode() * 31);
    }

    public final String toString() {
        return super.toString() + ": " + this.compatibilityKey;
    }
}
