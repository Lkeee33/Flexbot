package app.cash.sqldelight;

import app.cash.sqldelight.db.SqlCursor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Query.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u000eB\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\u000f"}, d2 = {"Lapp/cash/sqldelight/Query;", "RowType", "", "Lapp/cash/sqldelight/ExecutableQuery;", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "Listener", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Query<RowType> extends ExecutableQuery<RowType> {

    /* JADX INFO: compiled from: Query.kt */
    public interface Listener {
        void queryResultsChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Query(Function1<? super SqlCursor, ? extends RowType> mapper) {
        super(mapper);
        Intrinsics.checkNotNullParameter(mapper, "mapper");
    }

    public abstract void addListener(Listener listener);

    public abstract void removeListener(Listener listener);
}
