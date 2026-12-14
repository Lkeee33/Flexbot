package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageResources.kt */
/* JADX INFO: loaded from: classes21.dex */
@Immutable
public final class DrawableResource extends Resource {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawableResource(String id, Set<ResourceItem> items) {
        super(id, items);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
    }
}
