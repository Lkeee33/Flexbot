package com.apollographql.apollo3.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompiledGraphQL.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class ObjectType extends CompiledNamedType {
    public final List<String> embeddedFields;

    /* JADX INFO: renamed from: implements, reason: not valid java name */
    public final List<InterfaceType> f153implements;
    public final List<String> keyFields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectType(String name, List<String> keyFields, List<InterfaceType> list, List<String> embeddedFields) {
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(keyFields, "keyFields");
        Intrinsics.checkNotNullParameter(list, "implements");
        Intrinsics.checkNotNullParameter(embeddedFields, "embeddedFields");
        this.keyFields = keyFields;
        this.f153implements = list;
        this.embeddedFields = embeddedFields;
    }
}
