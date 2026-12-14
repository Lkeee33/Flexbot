package com.amazon.rabbit.platform.context;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataStoreResourceProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/context/QueryModel;", "", "name", "", "query", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getName", "()Ljava/lang/String;", "getQuery", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryModel {
    public static final int $stable = 8;

    @SerializedName("name")
    private final String name;

    @SerializedName("query")
    private final JsonElement query;

    public QueryModel(String name, JsonElement query) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(query, "query");
        this.name = name;
        this.query = query;
    }

    public static /* synthetic */ QueryModel copy$default(QueryModel queryModel, String str, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = queryModel.name;
        }
        if ((i2 & 2) != 0) {
            jsonElement = queryModel.query;
        }
        return queryModel.copy(str, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getQuery() {
        return this.query;
    }

    public final QueryModel copy(String name, JsonElement query) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(query, "query");
        return new QueryModel(name, query);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryModel)) {
            return false;
        }
        QueryModel queryModel = (QueryModel) other;
        return Intrinsics.areEqual(this.name, queryModel.name) && Intrinsics.areEqual(this.query, queryModel.query);
    }

    public final String getName() {
        return this.name;
    }

    public final JsonElement getQuery() {
        return this.query;
    }

    public int hashCode() {
        return this.query.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "QueryModel(name=" + this.name + ", query=" + this.query + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
