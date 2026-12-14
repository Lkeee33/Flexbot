package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\t*\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0007H\u0086\u0004J\n\u0010\u000b\u001a\u00060\u0001j\u0002`\u0007R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0001j\u0002`\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/JsonObjectBuilder;", "", "<init>", "()V", "members", "", "", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonElement;", TypedValues.TransitionType.S_TO, "", "value", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JsonObjectBuilder {
    public static final int $stable = 8;
    private final Map<String, Object> members = new LinkedHashMap();

    public final Object build() {
        return JsonElementKt.obj((Map<String, ? extends Object>) this.members);
    }

    public final void to(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Map<String, Object> map = this.members;
        if (obj == null) {
            obj = JsonElementKt.m13608null();
        }
        map.put(str, obj);
    }
}
