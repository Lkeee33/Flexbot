package com.amazon.lastmile.mobile.workflow.migration;

import kotlin.Metadata;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00060\u0001j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\u0007J$\u0010\b\u001a\u00060\u0001j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u00032\n\u0010\t\u001a\u00060\u0001j\u0002`\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/JsonPath;", "", "get", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonElement;", "document", "relaxed", "", "(Ljava/lang/Object;Ljava/lang/Boolean;)Ljava/lang/Object;", "set", "value", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface JsonPath {

    /* JADX INFO: compiled from: JsonPath.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object get$default(JsonPath jsonPath, Object obj, Boolean bool, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
        }
        if ((i2 & 2) != 0) {
            bool = Boolean.TRUE;
        }
        return jsonPath.get(obj, bool);
    }

    Object get(Object document, Boolean relaxed);

    Object set(Object document, Object value);
}
