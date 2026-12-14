package com.apollographql.apollo3.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompiledGraphQL.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class CompiledField extends CompiledSelection {
    public final List<CompiledArgument> arguments;
    public final List<Object> condition;
    public final List<CompiledSelection> selections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompiledField(String name, CompiledType type, List condition, List arguments, List selections) {
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.condition = condition;
        this.arguments = arguments;
        this.selections = selections;
    }
}
