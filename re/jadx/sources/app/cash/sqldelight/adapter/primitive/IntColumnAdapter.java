package app.cash.sqldelight.adapter.primitive;

import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntColumnAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lapp/cash/sqldelight/adapter/primitive/IntColumnAdapter;", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "()V", "sqldelight-primitive-adapters"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IntColumnAdapter implements ColumnAdapter<Integer, Long> {
    public static final IntColumnAdapter INSTANCE = new IntColumnAdapter();

    private IntColumnAdapter() {
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public final Integer decode(Long l2) {
        return Integer.valueOf((int) l2.longValue());
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public final Long encode(Integer num) {
        return Long.valueOf(num.intValue());
    }
}
