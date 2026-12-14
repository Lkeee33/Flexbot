package com.amplifyframework.api.aws;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphQLRequestVariable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amplifyframework/api/aws/GraphQLRequestVariable;", "", "key", "", "value", "type", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "aws-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GraphQLRequestVariable {
    private final String key;
    private final String type;
    private final Object value;

    public GraphQLRequestVariable(String key, Object value, String type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.key = key;
        this.value = value;
        this.type = type;
    }

    public static /* synthetic */ GraphQLRequestVariable copy$default(GraphQLRequestVariable graphQLRequestVariable, String str, Object obj, String str2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = graphQLRequestVariable.key;
        }
        if ((i2 & 2) != 0) {
            obj = graphQLRequestVariable.value;
        }
        if ((i2 & 4) != 0) {
            str2 = graphQLRequestVariable.type;
        }
        return graphQLRequestVariable.copy(str, obj, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final GraphQLRequestVariable copy(String key, Object value, String type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GraphQLRequestVariable(key, value, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQLRequestVariable)) {
            return false;
        }
        GraphQLRequestVariable graphQLRequestVariable = (GraphQLRequestVariable) other;
        return Intrinsics.areEqual(this.key, graphQLRequestVariable.key) && Intrinsics.areEqual(this.value, graphQLRequestVariable.value) && Intrinsics.areEqual(this.type, graphQLRequestVariable.type);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.type.hashCode() + ((this.value.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.key;
        Object obj = this.value;
        String str2 = this.type;
        StringBuilder sb = new StringBuilder("GraphQLRequestVariable(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(obj);
        sb.append(", type=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
