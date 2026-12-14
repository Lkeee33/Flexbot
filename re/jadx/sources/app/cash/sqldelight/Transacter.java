package app.cash.sqldelight;

import androidx.compose.material3.ToggleableAppBarItem$$ExternalSyntheticLambda0;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.internal.CurrentThreadIdKt;
import aws.sdk.kotlin.runtime.config.imds.ImdsRetryPolicy$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transacter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Transacter {

    /* JADX INFO: compiled from: Transacter.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ void transaction$default(Transacter transacter, boolean z2, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transaction");
            }
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            transacter.transaction(z2, function1);
        }

        public static /* synthetic */ Object transactionWithResult$default(Transacter transacter, boolean z2, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transactionWithResult");
            }
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            return transacter.transactionWithResult(z2, function1);
        }
    }

    /* JADX INFO: compiled from: Transacter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lapp/cash/sqldelight/Transacter$Transaction;", "Lapp/cash/sqldelight/TransactionCallbacks;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Transaction implements TransactionCallbacks {
        public boolean successful;
        public final long ownerThreadId = CurrentThreadIdKt.currentThreadId();
        public final ArrayList postCommitHooks = new ArrayList();
        public final ArrayList postRollbackHooks = new ArrayList();
        public final LinkedHashSet registeredQueries = new LinkedHashSet();
        public final LinkedHashSet pendingTables = new LinkedHashSet();
        public boolean childrenSuccessful = true;

        @Override // app.cash.sqldelight.TransactionCallbacks
        public final void afterCommit(ToggleableAppBarItem$$ExternalSyntheticLambda0 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            checkThreadConfinement$runtime();
            this.postCommitHooks.add(function);
        }

        @Override // app.cash.sqldelight.TransactionCallbacks
        public final void afterRollback(ImdsRetryPolicy$$ExternalSyntheticLambda0 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            checkThreadConfinement$runtime();
            this.postRollbackHooks.add(function);
        }

        public final void checkThreadConfinement$runtime() {
            if (this.ownerThreadId != CurrentThreadIdKt.currentThreadId()) {
                throw new IllegalStateException("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            }
        }

        public abstract QueryResult.Value endTransaction(boolean z2);

        public abstract Transaction getEnclosingTransaction();
    }

    void transaction(boolean z2, Function1<? super TransactionWithoutReturn, Unit> function1);

    <R> R transactionWithResult(boolean z2, Function1<? super TransactionWithReturn<R>, ? extends R> function1);
}
