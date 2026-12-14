package i;

import a.P$$ExternalSyntheticLambda6;
import app.cash.sqldelight.TransactionWithoutReturn;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes19.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f8771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineDispatcher f8772b;

    public Q(W database) {
        CoroutineDispatcher backgroundDispatcher = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f8771a = database;
        this.f8772b = backgroundDispatcher;
    }

    public static final Unit a(Q q2, a.Q LockReadAuditTrailDataEntity, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        a.P p2 = ((j.c) q2.f8771a).f8907d;
        p2.getClass();
        Intrinsics.checkNotNullParameter(LockReadAuditTrailDataEntity, "LockReadAuditTrailDataEntity");
        p2.getDriver().execute(760177363, "INSERT OR REPLACE INTO LockReadAuditTrailDataEntity(packetData, customerSystemId) VALUES (?, ?)", 2, new a.P$$ExternalSyntheticLambda5(LockReadAuditTrailDataEntity, 0));
        p2.notifyQueries(760177363, new P$$ExternalSyntheticLambda6(0));
        return Unit.INSTANCE;
    }

    public static final Unit a(Q q2, String str, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        ((j.c) q2.f8771a).f8907d.a(str);
        return Unit.INSTANCE;
    }

    public static final Unit a(List list, Q q2, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((j.c) q2.f8771a).f8907d.a((String) it.next());
        }
        return Unit.INSTANCE;
    }

    public static final Unit b(List list, Q q2, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a.L LockProgrammingDataEntity = (a.L) it.next();
            a.P p2 = ((j.c) q2.f8771a).f8907d;
            p2.getClass();
            Intrinsics.checkNotNullParameter(LockProgrammingDataEntity, "LockProgrammingDataEntity");
            p2.getDriver().execute(798287376, "INSERT OR REPLACE INTO LockProgrammingDataEntity(serialNumber, versionNumber, packetData, lLockId, readAuditTrail, customerSystemId) VALUES (?, ?, ?, ?, ?, ?)", 6, new a.P$$ExternalSyntheticLambda3(0, LockProgrammingDataEntity, p2));
            p2.notifyQueries(798287376, new a.P$$ExternalSyntheticLambda4(0));
        }
        return Unit.INSTANCE;
    }
}
