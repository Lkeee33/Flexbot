package com.amazon.lastmile.mobile.data.adapters;

import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShortColumnAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/data/adapters/ShortColumnAdapter;", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "()V", "decode", "databaseValue", "(J)Ljava/lang/Short;", "encode", "value", "(S)Ljava/lang/Long;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShortColumnAdapter implements ColumnAdapter<Short, Long> {
    public static final ShortColumnAdapter INSTANCE = new ShortColumnAdapter();

    private ShortColumnAdapter() {
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public /* bridge */ /* synthetic */ Short decode(Long l2) {
        return decode(l2.longValue());
    }

    public Short decode(long databaseValue) {
        return Short.valueOf((short) databaseValue);
    }

    public Long encode(short value) {
        return Long.valueOf(value);
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public /* bridge */ /* synthetic */ Long encode(Short sh) {
        return encode(sh.shortValue());
    }
}
