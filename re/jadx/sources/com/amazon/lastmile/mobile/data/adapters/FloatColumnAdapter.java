package com.amazon.lastmile.mobile.data.adapters;

import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloatColumnAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0006\n\u0002\b\t\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/data/adapters/FloatColumnAdapter;", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "()V", "decode", "databaseValue", "(D)Ljava/lang/Float;", "encode", "value", "(F)Ljava/lang/Double;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatColumnAdapter implements ColumnAdapter<Float, Double> {
    public static final FloatColumnAdapter INSTANCE = new FloatColumnAdapter();

    private FloatColumnAdapter() {
    }

    public Float decode(double databaseValue) {
        return Float.valueOf((float) databaseValue);
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public /* bridge */ /* synthetic */ Float decode(Double d2) {
        return decode(d2.doubleValue());
    }

    public Double encode(float value) {
        return Double.valueOf(value);
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public /* bridge */ /* synthetic */ Double encode(Float f2) {
        return encode(f2.floatValue());
    }
}
