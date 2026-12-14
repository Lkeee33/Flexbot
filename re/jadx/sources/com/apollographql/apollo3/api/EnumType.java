package com.apollographql.apollo3.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompiledGraphQL.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class EnumType extends CompiledNamedType {
    public final List<String> values;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumType(String name, List<String> values) {
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }
}
