package com.amazon.lastmile.mobile.data.driver;

import app.cash.sqldelight.db.SqlDriver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformDatabaseDrivers.android.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/data/driver/PlatformDatabaseDrivers;", "", "sqlDriver", "Lapp/cash/sqldelight/db/SqlDriver;", "sqlSupportDriver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Ljava/lang/Object;)V", "getSqlDriver", "()Lapp/cash/sqldelight/db/SqlDriver;", "supportDriver", "getSupportDriver", "()Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlatformDatabaseDrivers {
    private final SqlDriver sqlDriver;
    private final Object supportDriver;

    public PlatformDatabaseDrivers(SqlDriver sqlDriver, Object obj) {
        Intrinsics.checkNotNullParameter(sqlDriver, "sqlDriver");
        this.sqlDriver = sqlDriver;
        this.supportDriver = obj;
    }

    public /* synthetic */ PlatformDatabaseDrivers(SqlDriver sqlDriver, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sqlDriver, (i2 & 2) != 0 ? null : obj);
    }

    public final SqlDriver getSqlDriver() {
        return this.sqlDriver;
    }

    public final Object getSupportDriver() {
        return this.supportDriver;
    }
}
