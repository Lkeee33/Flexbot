package com.amplifyframework.core.model;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPropertyPath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"includes", "", "Lcom/amplifyframework/core/model/PropertyContainerPath;", "relationships", "", "([Lcom/amplifyframework/core/model/PropertyContainerPath;)Ljava/util/List;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ModelPropertyPathKt {
    public static final List<PropertyContainerPath> includes(PropertyContainerPath... relationships) {
        Intrinsics.checkNotNullParameter(relationships, "relationships");
        return CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(relationships, relationships.length));
    }
}
