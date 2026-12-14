package i;

import a.C0762x;
import a.x$$ExternalSyntheticLambda59;
import a.x$$ExternalSyntheticLambda60;
import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.db.SqlPreparedStatement;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import w.f$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes19.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f8773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineDispatcher f8774b;

    public S(W database) {
        CoroutineDispatcher backgroundDispatcher = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f8773a = database;
        this.f8774b = backgroundDispatcher;
    }

    public static final Unit a(S s2, a.V v2, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        final C0762x c0762x = ((j.c) s2.f8773a).f8905b;
        final String premisesId = v2.f219a;
        final List users = v2.f220b;
        final int i2 = v2.f221c;
        final String customerSystemId = v2.f222d;
        c0762x.getClass();
        Intrinsics.checkNotNullParameter(premisesId, "premisesId");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        c0762x.getDriver().execute(-1918320261, "INSERT OR REPLACE INTO PremisesUsersEntity(premisesId, users, keySharingQuotaRemaining, customerSystemId) VALUES (?, ?, ?,?)", 4, new Function1() { // from class: a.x$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0762x.a(premisesId, c0762x, users, i2, customerSystemId, (SqlPreparedStatement) obj);
            }
        });
        c0762x.notifyQueries(-1918320261, new f$$ExternalSyntheticLambda0(1));
        return Unit.INSTANCE;
    }

    public static final Unit a(List list, S s2, TransactionWithoutReturn transactionWithContext) {
        Intrinsics.checkNotNullParameter(transactionWithContext, "$this$transactionWithContext");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String premisesId = (String) it.next();
            C0762x c0762x = ((j.c) s2.f8773a).f8905b;
            c0762x.getClass();
            Intrinsics.checkNotNullParameter(premisesId, "premisesId");
            c0762x.getDriver().execute(-1757913985, "DELETE FROM PremisesUsersEntity WHERE premisesId = ?", 1, new x$$ExternalSyntheticLambda59(premisesId, 0));
            c0762x.notifyQueries(-1757913985, new x$$ExternalSyntheticLambda60(0));
        }
        return Unit.INSTANCE;
    }
}
