package a;

import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I extends TransacterImpl {
    public static final H a(String serialNumber, String packet, String customerSystemId) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        return new H(serialNumber, packet, customerSystemId);
    }

    public static final Object a(Function3 function3, SqlCursor sqlCursor) {
        String strA = AbstractC0735a.a(sqlCursor, "cursor", 0);
        String string = sqlCursor.getString(1);
        return function3.invoke(strA, string, I$$ExternalSyntheticOutline0.m(sqlCursor, string, 2));
    }

    public static final Unit a(H h2, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, h2.f187a);
        execute.bindString(1, h2.f188b);
        execute.bindString(2, h2.f189c);
        return Unit.INSTANCE;
    }

    public static final Unit a(String str, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        return Unit.INSTANCE;
    }

    public static final Unit a(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LockProgrammingAckDataEntity");
        return Unit.INSTANCE;
    }

    public static final Unit b(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LockProgrammingAckDataEntity");
        return Unit.INSTANCE;
    }
}
