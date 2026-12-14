package a;

import app.cash.sqldelight.EnumColumnAdapter;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import d.EnumC3282d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0736b extends TransacterImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0738d f238a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0736b(SqlDriver driver, C0738d AuditTrailEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(AuditTrailEntityAdapter, "AuditTrailEntityAdapter");
        this.f238a = AuditTrailEntityAdapter;
    }

    public static final C0739e a(String serialNumber, String packet, String customerSystemId, EnumC3282d type) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(type, "type");
        return new C0739e(serialNumber, packet, customerSystemId, type);
    }

    public static final Object a(Function4 function4, C0736b c0736b, SqlCursor sqlCursor) {
        String strA = AbstractC0735a.a(sqlCursor, "cursor", 0);
        String string = sqlCursor.getString(1);
        String strM = I$$ExternalSyntheticOutline0.m(sqlCursor, string, 2);
        EnumColumnAdapter enumColumnAdapter = (EnumColumnAdapter) c0736b.f238a.f248a;
        String string2 = sqlCursor.getString(3);
        Intrinsics.checkNotNull(string2);
        return function4.invoke(strA, string, strM, enumColumnAdapter.decode(string2));
    }

    public static final Unit a(C0739e c0739e, C0736b c0736b, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, c0739e.f249a);
        execute.bindString(1, c0739e.f250b);
        execute.bindString(2, c0739e.f251c);
        execute.bindString(3, (String) ((EnumColumnAdapter) c0736b.f238a.f248a).encode(c0739e.f252d));
        return Unit.INSTANCE;
    }

    public static final Unit a(String str, SqlPreparedStatement execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        return Unit.INSTANCE;
    }

    public static final Unit a(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("AuditTrailEntity");
        return Unit.INSTANCE;
    }

    public static final Unit b(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("AuditTrailEntity");
        return Unit.INSTANCE;
    }
}
