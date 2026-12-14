package com.amazon.rabbitjj.common.graphql;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphQLRequest.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbitjj/common/graphql/GraphQLRequest;", "", "query", "", "variables", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getQuery", "()Ljava/lang/String;", "getVariables", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GraphQLRequest {
    private final String query;
    private final Map<String, Object> variables;

    public GraphQLRequest(String query, Map<String, ? extends Object> variables) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(variables, "variables");
        this.query = query;
        this.variables = variables;
    }

    public /* synthetic */ GraphQLRequest(String str, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphQLRequest copy$default(GraphQLRequest graphQLRequest, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = graphQLRequest.query;
        }
        if ((i2 & 2) != 0) {
            map = graphQLRequest.variables;
        }
        return graphQLRequest.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final Map<String, Object> component2() {
        return this.variables;
    }

    public final GraphQLRequest copy(String query, Map<String, ? extends Object> variables) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(variables, "variables");
        return new GraphQLRequest(query, variables);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQLRequest)) {
            return false;
        }
        GraphQLRequest graphQLRequest = (GraphQLRequest) other;
        return Intrinsics.areEqual(this.query, graphQLRequest.query) && Intrinsics.areEqual(this.variables, graphQLRequest.variables);
    }

    public final String getQuery() {
        return this.query;
    }

    public final Map<String, Object> getVariables() {
        return this.variables;
    }

    public int hashCode() {
        return this.variables.hashCode() + (this.query.hashCode() * 31);
    }

    public String toString() {
        return "GraphQLRequest(query=" + this.query + ", variables=" + this.variables + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
