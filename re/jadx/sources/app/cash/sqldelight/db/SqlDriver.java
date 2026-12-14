package app.cash.sqldelight.db;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SqlDriver.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SqlDriver extends Closeable {

    /* JADX INFO: compiled from: SqlDriver.kt */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryResult execute$default(SqlDriver sqlDriver, Integer num, String str, int i2, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i3 & 8) != 0) {
                function1 = null;
            }
            return sqlDriver.execute(num, str, i2, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryResult executeQuery$default(SqlDriver sqlDriver, Integer num, String str, Function1 function1, int i2, Function1 function2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeQuery");
            }
            if ((i3 & 16) != 0) {
                function2 = null;
            }
            return sqlDriver.executeQuery(num, str, function1, i2, function2);
        }
    }

    void addListener(String[] strArr, Query.Listener listener);

    Transacter.Transaction currentTransaction();

    QueryResult<Long> execute(Integer num, String str, int i2, Function1<? super SqlPreparedStatement, Unit> function1);

    <R> QueryResult<R> executeQuery(Integer num, String str, Function1<? super SqlCursor, ? extends QueryResult<R>> function1, int i2, Function1<? super SqlPreparedStatement, Unit> function2);

    QueryResult<Transacter.Transaction> newTransaction();

    void notifyListeners(String... strArr);

    void removeListener(String[] strArr, Query.Listener listener);
}
