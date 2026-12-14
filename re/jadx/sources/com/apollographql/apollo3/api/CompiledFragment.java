package com.apollographql.apollo3.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompiledGraphQL.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class CompiledFragment extends CompiledSelection {
    public final List<Object> condition;
    public final List<String> possibleTypes;
    public final List<CompiledSelection> selections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CompiledFragment(String typeCondition, List<String> possibleTypes, List<Object> condition, List<? extends CompiledSelection> selections) {
        super(0);
        Intrinsics.checkNotNullParameter(typeCondition, "typeCondition");
        Intrinsics.checkNotNullParameter(possibleTypes, "possibleTypes");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.possibleTypes = possibleTypes;
        this.condition = condition;
        this.selections = selections;
    }
}
