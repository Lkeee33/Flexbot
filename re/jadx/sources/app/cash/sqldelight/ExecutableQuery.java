package app.cash.sqldelight;

import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Query.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b&\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0001\u0010\f2\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u000b0\u0004H&J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u000b\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\r\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0010R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lapp/cash/sqldelight/ExecutableQuery;", "RowType", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getMapper", "()Lkotlin/jvm/functions/Function1;", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "executeAsList", "", "executeAsOne", "()Ljava/lang/Object;", "executeAsOneOrNull", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ExecutableQuery<RowType> {
    private final Function1<SqlCursor, RowType> mapper;

    /* JADX WARN: Multi-variable type inference failed */
    public ExecutableQuery(Function1<? super SqlCursor, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.mapper = mapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final QueryResult executeAsList$lambda$0(ExecutableQuery executableQuery, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ArrayList arrayList = new ArrayList();
        while (((Boolean) cursor.next().value).booleanValue()) {
            arrayList.add(executableQuery.mapper.invoke(cursor));
        }
        return QueryResult.Value.m10380boximpl(QueryResult.Value.m10381constructorimpl(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final QueryResult executeAsOneOrNull$lambda$2(ExecutableQuery executableQuery, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (!((Boolean) cursor.next().value).booleanValue()) {
            return QueryResult.Value.m10380boximpl(QueryResult.Value.m10381constructorimpl(null));
        }
        RowType rowtypeInvoke = executableQuery.mapper.invoke(cursor);
        if (!((Boolean) cursor.next().value).booleanValue()) {
            return QueryResult.Value.m10380boximpl(QueryResult.Value.m10381constructorimpl(rowtypeInvoke));
        }
        throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery).toString());
    }

    public abstract <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper);

    public final List<RowType> executeAsList() {
        return (List) execute(new ExecutableQuery$$ExternalSyntheticLambda0(this, 0)).getValue();
    }

    public final RowType executeAsOne() {
        RowType rowtypeExecuteAsOneOrNull = executeAsOneOrNull();
        if (rowtypeExecuteAsOneOrNull != null) {
            return rowtypeExecuteAsOneOrNull;
        }
        throw new NullPointerException("ResultSet returned null for " + this);
    }

    public final RowType executeAsOneOrNull() {
        return (RowType) execute(new ExecutableQuery$$ExternalSyntheticLambda1(this, 0)).getValue();
    }

    public final Function1<SqlCursor, RowType> getMapper() {
        return this.mapper;
    }
}
