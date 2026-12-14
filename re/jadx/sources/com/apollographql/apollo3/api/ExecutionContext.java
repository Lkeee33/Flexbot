package com.apollographql.apollo3.api;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExecutionContext.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface ExecutionContext {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ExecutionContext Empty = EmptyExecutionContext.INSTANCE;

    /* JADX INFO: compiled from: ExecutionContext.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, d2 = {"Lcom/apollographql/apollo3/api/ExecutionContext$Companion;", "", "()V", "Empty", "Lcom/apollographql/apollo3/api/ExecutionContext;", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ExecutionContext.kt */
    public static final class DefaultImpls {
        public static ExecutionContext plus(ExecutionContext executionContext, ExecutionContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context == EmptyExecutionContext.INSTANCE ? executionContext : (ExecutionContext) context.fold(executionContext, new Function2<ExecutionContext, Element, ExecutionContext>() { // from class: com.apollographql.apollo3.api.ExecutionContext.plus.1
                @Override // kotlin.jvm.functions.Function2
                public final ExecutionContext invoke(ExecutionContext executionContext2, Element element) {
                    ExecutionContext acc = executionContext2;
                    Element element2 = element;
                    Intrinsics.checkNotNullParameter(acc, "acc");
                    Intrinsics.checkNotNullParameter(element2, "element");
                    ExecutionContext executionContextMinusKey = acc.minusKey(element2.getKey());
                    return executionContextMinusKey == EmptyExecutionContext.INSTANCE ? element2 : new CombinedExecutionContext(element2, executionContextMinusKey);
                }
            });
        }
    }

    /* JADX INFO: compiled from: ExecutionContext.kt */
    public interface Element extends ExecutionContext {

        /* JADX INFO: compiled from: ExecutionContext.kt */
        public static final class DefaultImpls {
            public static <R> R fold(Element element, R r2, Function2<? super R, ? super Element, ? extends R> operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                return operation.invoke(r2, element);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends Element> E get(Element element, Key<E> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(element.getKey(), key)) {
                    return null;
                }
                Intrinsics.checkNotNull(element, "null cannot be cast to non-null type E of com.apollographql.apollo3.api.ExecutionContext.Element.get");
                return element;
            }

            public static ExecutionContext minusKey(Element element, Key<?> key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Intrinsics.areEqual(element.getKey(), key) ? EmptyExecutionContext.INSTANCE : element;
            }

            public static ExecutionContext plus(Element element, ExecutionContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return DefaultImpls.plus(element, context);
            }
        }

        Key<?> getKey();
    }

    /* JADX INFO: compiled from: ExecutionContext.kt */
    public interface Key<E extends Element> {
    }

    <R> R fold(R r2, Function2<? super R, ? super Element, ? extends R> function2);

    <E extends Element> E get(Key<E> key);

    ExecutionContext minusKey(Key<?> key);

    ExecutionContext plus(ExecutionContext executionContext);
}
