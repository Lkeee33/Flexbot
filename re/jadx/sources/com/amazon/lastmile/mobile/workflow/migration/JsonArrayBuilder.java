package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0007\u001a\u00020\b*\u00060\u0001j\u0002`\u0006H\u0086\u0002J\n\u0010\t\u001a\u00060\u0001j\u0002`\u0006R\u0018\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/JsonArrayBuilder;", "", "<init>", "()V", "elements", "", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonElement;", "unaryPlus", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JsonArrayBuilder {
    public static final int $stable = 8;
    private final List<Object> elements = new ArrayList();

    public final Object build() {
        return JsonElementKt.array((List<? extends Object>) this.elements);
    }

    public final void unaryPlus(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        this.elements.add(obj);
    }
}
