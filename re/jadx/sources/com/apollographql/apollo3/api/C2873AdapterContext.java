package com.apollographql.apollo3.api;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.apollographql.apollo3.api.AdapterContext, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterContext.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class C2873AdapterContext {
    public final Set<DeferredFragmentIdentifier> mergedDeferredFragmentIds;
    public final boolean serializeVariablesWithDefaultBooleanValues;
    public final Executable.Variables variables;

    /* JADX INFO: renamed from: com.apollographql.apollo3.api.AdapterContext$Builder */
    /* JADX INFO: compiled from: AdapterContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apollographql/apollo3/api/AdapterContext$Builder;", "", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public Set<DeferredFragmentIdentifier> mergedDeferredFragmentIds;
        public Boolean serializeVariablesWithDefaultBooleanValues;
        public Executable.Variables variables;

        public final C2873AdapterContext build() {
            return new C2873AdapterContext(this.variables, this.mergedDeferredFragmentIds, Intrinsics.areEqual(this.serializeVariablesWithDefaultBooleanValues, Boolean.TRUE));
        }
    }

    public C2873AdapterContext(Executable.Variables variables, Set set, boolean z2) {
        this.variables = variables;
        this.mergedDeferredFragmentIds = set;
        this.serializeVariablesWithDefaultBooleanValues = z2;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.variables = this.variables;
        builder.mergedDeferredFragmentIds = this.mergedDeferredFragmentIds;
        builder.serializeVariablesWithDefaultBooleanValues = Boolean.valueOf(this.serializeVariablesWithDefaultBooleanValues);
        return builder;
    }

    public final Set<String> variables() {
        Executable.Variables variables = this.variables;
        if (variables == null) {
            return SetsKt__SetsKt.emptySet();
        }
        Map<String, Object> map = variables.valueMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), Boolean.FALSE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }
}
