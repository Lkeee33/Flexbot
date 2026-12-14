package com.amazon.rabbit.remoteconfig.dao;

import a.G$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: CachedRawRuleEntity.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/CachedRawRuleEntity;", "", "id", "", "rules", "Lkotlinx/serialization/json/JsonElement;", "version", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRules", "()Lkotlinx/serialization/json/JsonElement;", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachedRawRuleEntity {
    private final String id;
    private final JsonElement rules;
    private final String version;

    /* JADX INFO: compiled from: CachedRawRuleEntity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/CachedRawRuleEntity$Adapter;", "", "rulesAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lkotlinx/serialization/json/JsonElement;", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getRulesAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<JsonElement, String> rulesAdapter;

        public Adapter(ColumnAdapter<JsonElement, String> rulesAdapter) {
            Intrinsics.checkNotNullParameter(rulesAdapter, "rulesAdapter");
            this.rulesAdapter = rulesAdapter;
        }

        public final ColumnAdapter<JsonElement, String> getRulesAdapter() {
            return this.rulesAdapter;
        }
    }

    public CachedRawRuleEntity(String id, JsonElement rules, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.id = id;
        this.rules = rules;
        this.version = str;
    }

    public static /* synthetic */ CachedRawRuleEntity copy$default(CachedRawRuleEntity cachedRawRuleEntity, String str, JsonElement jsonElement, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cachedRawRuleEntity.id;
        }
        if ((i2 & 2) != 0) {
            jsonElement = cachedRawRuleEntity.rules;
        }
        if ((i2 & 4) != 0) {
            str2 = cachedRawRuleEntity.version;
        }
        return cachedRawRuleEntity.copy(str, jsonElement, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getRules() {
        return this.rules;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CachedRawRuleEntity copy(String id, JsonElement rules, String version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new CachedRawRuleEntity(id, rules, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedRawRuleEntity)) {
            return false;
        }
        CachedRawRuleEntity cachedRawRuleEntity = (CachedRawRuleEntity) other;
        return Intrinsics.areEqual(this.id, cachedRawRuleEntity.id) && Intrinsics.areEqual(this.rules, cachedRawRuleEntity.rules) && Intrinsics.areEqual(this.version, cachedRawRuleEntity.version);
    }

    public final String getId() {
        return this.id;
    }

    public final JsonElement getRules() {
        return this.rules;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = (this.rules.hashCode() + (this.id.hashCode() * 31)) * 31;
        String str = this.version;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.id;
        JsonElement jsonElement = this.rules;
        String str2 = this.version;
        StringBuilder sb = new StringBuilder("CachedRawRuleEntity(id=");
        sb.append(str);
        sb.append(", rules=");
        sb.append(jsonElement);
        sb.append(", version=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
