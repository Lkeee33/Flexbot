package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes21.dex */
@Immutable
public abstract class Resource {
    public static final int $stable = 0;
    public final String id;
    public final Set<ResourceItem> items;

    public Resource() {
        throw null;
    }

    public Resource(String str, Set set) {
        this.id = str;
        this.items = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.id, ((Resource) obj).id);
    }

    public final int hashCode() {
        return this.id.hashCode();
    }
}
