package i;

import app.cash.sqldelight.ColumnAdapter;

/* JADX INFO: renamed from: i.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3414p implements ColumnAdapter {
    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object decode(Object obj) {
        return new d.t((int) ((Number) obj).longValue());
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object encode(Object obj) {
        return Long.valueOf(((d.t) obj).f7815a);
    }
}
