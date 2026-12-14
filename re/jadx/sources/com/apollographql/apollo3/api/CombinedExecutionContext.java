package com.apollographql.apollo3.api;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExecutionContext.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class CombinedExecutionContext implements ExecutionContext {
    public final ExecutionContext.Element element;
    public final ExecutionContext left;

    public CombinedExecutionContext(ExecutionContext.Element element, ExecutionContext left) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(element, "element");
        this.left = left;
        this.element = element;
    }

    @Override // com.apollographql.apollo3.api.ExecutionContext
    public final <R> R fold(R r2, Function2<? super R, ? super ExecutionContext.Element, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke((Object) this.left.fold(r2, operation), this.element);
    }

    @Override // com.apollographql.apollo3.api.ExecutionContext
    public final <E extends ExecutionContext.Element> E get(ExecutionContext.Key<E> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        while (true) {
            E e2 = (E) this.element.get(key);
            if (e2 != null) {
                return e2;
            }
            ExecutionContext executionContext = this.left;
            if (!(executionContext instanceof CombinedExecutionContext)) {
                return (E) executionContext.get(key);
            }
            this = (CombinedExecutionContext) executionContext;
        }
    }

    @Override // com.apollographql.apollo3.api.ExecutionContext
    public final ExecutionContext minusKey(ExecutionContext.Key<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ExecutionContext.Element element = this.element;
        ExecutionContext.Element element2 = element.get(key);
        ExecutionContext executionContext = this.left;
        if (element2 != null) {
            return executionContext;
        }
        ExecutionContext executionContextMinusKey = executionContext.minusKey(key);
        if (executionContextMinusKey == executionContext) {
            return this;
        }
        return executionContextMinusKey == EmptyExecutionContext.INSTANCE ? element : new CombinedExecutionContext(element, executionContextMinusKey);
    }

    @Override // com.apollographql.apollo3.api.ExecutionContext
    public final ExecutionContext plus(ExecutionContext executionContext) {
        return ExecutionContext.DefaultImpls.plus(this, executionContext);
    }
}
