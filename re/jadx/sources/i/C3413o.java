package i;

import app.cash.sqldelight.ColumnAdapter;
import d.C3283e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3413o implements ColumnAdapter {
    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object decode(Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(value, "databaseValue");
        Intrinsics.checkNotNullParameter(value, "value");
        return new C3283e(value);
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object encode(Object obj) {
        String value = ((C3283e) obj).f7787a;
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }
}
