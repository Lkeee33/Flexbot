package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SelectClause2Impl<P, Q> implements SelectClause {
    public final Object clauseObject;
    public final Function3<SelectInstance<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onCancellationConstructor;
    public final Function3<Object, Object, Object, Object> processResFunc;
    public final Function3<Object, SelectInstance<?>, Object, Unit> regFunc;

    public SelectClause2Impl(Object obj, Function3 function3, Function3 function4, Function3 function5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        function5 = (i2 & 8) != 0 ? null : function5;
        this.clauseObject = obj;
        this.regFunc = function3;
        this.processResFunc = function4;
        this.onCancellationConstructor = function5;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3<Object, Object, Object, Object> getProcessResFunc() {
        return this.processResFunc;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3<Object, SelectInstance<?>, Object, Unit> getRegFunc() {
        return this.regFunc;
    }
}
