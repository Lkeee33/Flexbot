package com.amazon.rabbit.android.motivation.data.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterMotivationalContentDataModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/Query;", "", "queryName", "", "queryParams", "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getQueryName", "()Ljava/lang/String;", "getQueryParams", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Query {
    private final String queryName;
    private final Map<String, List<String>> queryParams;

    /* JADX WARN: Multi-variable type inference failed */
    public Query(String queryName, Map<String, ? extends List<String>> queryParams) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.queryName = queryName;
        this.queryParams = queryParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Query copy$default(Query query, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = query.queryName;
        }
        if ((i2 & 2) != 0) {
            map = query.queryParams;
        }
        return query.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueryName() {
        return this.queryName;
    }

    public final Map<String, List<String>> component2() {
        return this.queryParams;
    }

    public final Query copy(String queryName, Map<String, ? extends List<String>> queryParams) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return new Query(queryName, queryParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Query)) {
            return false;
        }
        Query query = (Query) other;
        return Intrinsics.areEqual(this.queryName, query.queryName) && Intrinsics.areEqual(this.queryParams, query.queryParams);
    }

    public final String getQueryName() {
        return this.queryName;
    }

    public final Map<String, List<String>> getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        return this.queryParams.hashCode() + (this.queryName.hashCode() * 31);
    }

    public String toString() {
        return "Query(queryName=" + this.queryName + ", queryParams=" + this.queryParams + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
