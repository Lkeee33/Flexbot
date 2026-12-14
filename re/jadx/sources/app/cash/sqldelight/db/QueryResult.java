package app.cash.sqldelight.db;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QueryResult.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface QueryResult<T> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: QueryResult.kt */
    @JvmInline
    public static final class AsyncValue<T> implements QueryResult<T> {
        public final Function1<Continuation<? super T>, Object> getter;

        public /* synthetic */ AsyncValue(Function1 function1) {
            this.getter = function1;
        }

        /* JADX INFO: renamed from: await-impl, reason: not valid java name */
        public static Object m10370awaitimpl(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
            return function1.invoke(continuation);
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ AsyncValue m10371boximpl(Function1 function1) {
            return new AsyncValue(function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> Function1<Continuation<? super T>, Object> m10372constructorimpl(Function1<? super Continuation<? super T>, ? extends Object> getter) {
            Intrinsics.checkNotNullParameter(getter, "getter");
            return getter;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m10373equalsimpl(Function1<? super Continuation<? super T>, ? extends Object> function1, Object obj) {
            return (obj instanceof AsyncValue) && Intrinsics.areEqual(function1, ((AsyncValue) obj).getter);
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m10374equalsimpl0(Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super Continuation<? super T>, ? extends Object> function2) {
            return Intrinsics.areEqual(function1, function2);
        }

        /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
        public static T m10375getValueimpl(Function1<? super Continuation<? super T>, ? extends Object> function1) {
            AsyncValue asyncValueM10371boximpl = m10371boximpl(function1);
            asyncValueM10371boximpl.getClass();
            return (T) DefaultImpls.getValue(asyncValueM10371boximpl);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m10376hashCodeimpl(Function1<? super Continuation<? super T>, ? extends Object> function1) {
            return function1.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m10377toStringimpl(Function1<? super Continuation<? super T>, ? extends Object> function1) {
            return "AsyncValue(getter=" + function1 + ')';
        }

        @Override // app.cash.sqldelight.db.QueryResult
        public final Object await(Continuation<? super T> continuation) {
            return m10370awaitimpl(this.getter, continuation);
        }

        public final boolean equals(Object obj) {
            return m10373equalsimpl(this.getter, obj);
        }

        @Override // app.cash.sqldelight.db.QueryResult
        public final T getValue() {
            return (T) DefaultImpls.getValue(this);
        }

        public final int hashCode() {
            return m10376hashCodeimpl(this.getter);
        }

        public final String toString() {
            return m10377toStringimpl(this.getter);
        }
    }

    /* JADX INFO: compiled from: QueryResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lapp/cash/sqldelight/db/QueryResult$Companion;", "", "<init>", "()V", "Unit", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "getUnit-mlR-ZEE", "()Ljava/lang/Object;", "Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Object Unit = Value.m10381constructorimpl(Unit.INSTANCE);

        private Companion() {
        }

        /* JADX INFO: renamed from: getUnit-mlR-ZEE, reason: not valid java name */
        public static Object m10378getUnitmlRZEE() {
            return Unit;
        }
    }

    /* JADX INFO: compiled from: QueryResult.kt */
    public static final class DefaultImpls {
        public static <T> T getValue(QueryResult<T> queryResult) {
            throw new IllegalStateException("The driver used with SQLDelight is asynchronous, so SQLDelight should be configured for\nasynchronous usage:\n\nsqldelight {\n  databases {\n    MyDatabase {\n      generateAsync = true\n    }\n  }\n}");
        }
    }

    /* JADX INFO: compiled from: QueryResult.kt */
    @JvmInline
    public static final class Value<T> implements QueryResult<T> {
        public final T value;

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Value(Object obj) {
            this.value = obj;
        }

        /* JADX INFO: renamed from: await-impl, reason: not valid java name */
        public static Object m10379awaitimpl(Object obj, Continuation<? super T> continuation) {
            return obj;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Value m10380boximpl(Object obj) {
            return new Value(obj);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> Object m10381constructorimpl(T t2) {
            return t2;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m10382equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof Value) && Intrinsics.areEqual(obj, ((Value) obj2).value);
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m10383equalsimpl0(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m10384hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m10385toStringimpl(Object obj) {
            return "Value(value=" + obj + ')';
        }

        @Override // app.cash.sqldelight.db.QueryResult
        public final Object await(Continuation<? super T> continuation) {
            return m10379awaitimpl(this.value, continuation);
        }

        public final boolean equals(Object obj) {
            return m10382equalsimpl(this.value, obj);
        }

        @Override // app.cash.sqldelight.db.QueryResult
        public final T getValue() {
            return this.value;
        }

        public final int hashCode() {
            return m10384hashCodeimpl(this.value);
        }

        public final String toString() {
            return m10385toStringimpl(this.value);
        }
    }

    Object await(Continuation<? super T> continuation);

    T getValue();
}
