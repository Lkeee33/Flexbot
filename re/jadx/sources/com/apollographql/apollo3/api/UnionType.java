package com.apollographql.apollo3.api;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompiledGraphQL.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class UnionType extends CompiledNamedType {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnionType(String name, ObjectType... members) {
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(members, "members");
    }
}
