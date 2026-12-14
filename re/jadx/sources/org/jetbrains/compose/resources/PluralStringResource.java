package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluralStringResources.kt */
/* JADX INFO: loaded from: classes21.dex */
@Immutable
public final class PluralStringResource extends Resource {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluralStringResource(String id, String key, Set<ResourceItem> items) {
        super(id, items);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(items, "items");
    }
}
