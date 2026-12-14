package a;

import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class P extends TransacterImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f204a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(SqlDriver driver, K LockProgrammingDataEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(LockProgrammingDataEntityAdapter, "LockProgrammingDataEntityAdapter");
        this.f204a = LockProgrammingDataEntityAdapter;
    }

    public static final L a(String serialNumber, Integer num, String str, String str2, boolean z2, String customerSystemId_) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(customerSystemId_, "customerSystemId_");
        return new L(serialNumber, num, str, str2, z2, customerSystemId_);
    }

    public static final Object a(Function2 function2, SqlCursor sqlCursor) {
        String strA = AbstractC0735a.a(sqlCursor, "cursor", 0);
        String string = sqlCursor.getString(1);
        Intrinsics.checkNotNull(string);
        return function2.invoke(strA, string);
    }

    public static final Object a(Function6 function6, P p2, SqlCursor sqlCursor) {
        Integer numValueOf;
        String strA = AbstractC0735a.a(sqlCursor, "cursor", 0);
        Long l2 = sqlCursor.getLong(1);
        if (l2 != null) {
            numValueOf = Integer.valueOf(((Number) p2.f204a.f190a.decode(Long.valueOf(l2.longValue()))).intValue());
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        String string = sqlCursor.getString(2);
        String string2 = sqlCursor.getString(3);
        Boolean bool = sqlCursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string3 = sqlCursor.getString(5);
        Intrinsics.checkNotNull(string3);
        return function6.invoke(strA, num, string, string2, bool, string3);
    }

    public static final Unit a(L l2, P p2, SqlPreparedStatement execute) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, l2.f191a);
        Integer num = l2.f192b;
        if (num != null) {
            lValueOf = Long.valueOf(((Number) p2.f204a.f190a.encode(Integer.valueOf(num.intValue()))).longValue());
        } else {
            lValueOf = null;
        }
        execute.bindLong(1, lValueOf);
        execute.bindString(2, l2.f193c);
        execute.bindString(3, l2.f194d);
        execute.bindBoolean(4, Boolean.valueOf(l2.f195e));
        execute.bindString(5, l2.f196f);
        return Unit.INSTANCE;
    }

    public static final Unit a(Q q2, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, q2.f205a);
        execute.bindString(1, q2.f206b);
        return Unit.INSTANCE;
    }

    public static final Unit a(String str, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        return Unit.INSTANCE;
    }

    public static final Unit a(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LockProgrammingDataEntity");
        return Unit.INSTANCE;
    }

    public static final L b(String serialNumber_, Integer num, String str, String str2, boolean z2, String customerSystemId_) {
        Intrinsics.checkNotNullParameter(serialNumber_, "serialNumber_");
        Intrinsics.checkNotNullParameter(customerSystemId_, "customerSystemId_");
        return new L(serialNumber_, num, str, str2, z2, customerSystemId_);
    }

    public static final Q b(String packetData, String customerSystemId_) {
        Intrinsics.checkNotNullParameter(packetData, "packetData");
        Intrinsics.checkNotNullParameter(customerSystemId_, "customerSystemId_");
        return new Q(packetData, customerSystemId_);
    }

    public static final Object b(Function6 function6, P p2, SqlCursor sqlCursor) {
        Integer numValueOf;
        String strA = AbstractC0735a.a(sqlCursor, "cursor", 0);
        Long l2 = sqlCursor.getLong(1);
        if (l2 != null) {
            numValueOf = Integer.valueOf(((Number) p2.f204a.f190a.decode(Long.valueOf(l2.longValue()))).intValue());
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        String string = sqlCursor.getString(2);
        String string2 = sqlCursor.getString(3);
        Boolean bool = sqlCursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string3 = sqlCursor.getString(5);
        Intrinsics.checkNotNull(string3);
        return function6.invoke(strA, num, string, string2, bool, string3);
    }

    public static final Unit b(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LockProgrammingDataEntity");
        return Unit.INSTANCE;
    }

    public static final Unit c(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LockReadAuditTrailDataEntity");
        return Unit.INSTANCE;
    }

    public final N a(String customerSystemId, String serialNumber) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        P$$ExternalSyntheticLambda7 mapper = new P$$ExternalSyntheticLambda7();
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new N(this, customerSystemId, serialNumber, new P$$ExternalSyntheticLambda8(0, mapper, this));
    }

    public final void a(String serialNumber) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        getDriver().execute(329895956, "DELETE FROM LockProgrammingDataEntity WHERE serialNumber = ?", 1, new P$$ExternalSyntheticLambda0(serialNumber, 0));
        notifyQueries(329895956, new P$$ExternalSyntheticLambda1(0));
    }

    public final O c(String customerSystemId) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        P$$ExternalSyntheticLambda2 mapper = new P$$ExternalSyntheticLambda2(0);
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new O(this, customerSystemId, new P$$ExternalSyntheticLambda9(mapper, 0));
    }
}
