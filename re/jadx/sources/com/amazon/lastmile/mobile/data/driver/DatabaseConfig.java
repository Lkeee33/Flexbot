package com.amazon.lastmile.mobile.data.driver;

import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlSchema;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseConfig.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/data/driver/DatabaseConfig;", "", "schema", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "encrypt", "", "<init>", "(Lapp/cash/sqldelight/db/SqlSchema;Z)V", "getSchema", "()Lapp/cash/sqldelight/db/SqlSchema;", "getEncrypt", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DatabaseConfig {
    private final boolean encrypt;
    private final SqlSchema<QueryResult.Value<Unit>> schema;

    public DatabaseConfig(SqlSchema<QueryResult.Value<Unit>> schema, boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
        this.encrypt = z2;
    }

    public /* synthetic */ DatabaseConfig(SqlSchema sqlSchema, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sqlSchema, (i2 & 2) != 0 ? true : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DatabaseConfig copy$default(DatabaseConfig databaseConfig, SqlSchema sqlSchema, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sqlSchema = databaseConfig.schema;
        }
        if ((i2 & 2) != 0) {
            z2 = databaseConfig.encrypt;
        }
        return databaseConfig.copy(sqlSchema, z2);
    }

    public final SqlSchema<QueryResult.Value<Unit>> component1() {
        return this.schema;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEncrypt() {
        return this.encrypt;
    }

    public final DatabaseConfig copy(SqlSchema<QueryResult.Value<Unit>> schema, boolean encrypt) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new DatabaseConfig(schema, encrypt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConfig)) {
            return false;
        }
        DatabaseConfig databaseConfig = (DatabaseConfig) other;
        return Intrinsics.areEqual(this.schema, databaseConfig.schema) && this.encrypt == databaseConfig.encrypt;
    }

    public final boolean getEncrypt() {
        return this.encrypt;
    }

    public final SqlSchema<QueryResult.Value<Unit>> getSchema() {
        return this.schema;
    }

    public int hashCode() {
        return Boolean.hashCode(this.encrypt) + (this.schema.hashCode() * 31);
    }

    public String toString() {
        return "DatabaseConfig(schema=" + this.schema + ", encrypt=" + this.encrypt + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
