package com.amazon.rabbitjj.common.graphql;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphQLResponse.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J2\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbitjj/common/graphql/GraphQLResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "data", MAPWebViewEventHelper.KEY_ERRORS, "", "Lcom/amazon/rabbitjj/common/graphql/GraphQLError;", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/amazon/rabbitjj/common/graphql/GraphQLResponse;", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GraphQLResponse<T> {
    private final T data;
    private final List<GraphQLError> errors;

    public GraphQLResponse(T t2, List<GraphQLError> list) {
        this.data = t2;
        this.errors = list;
    }

    public /* synthetic */ GraphQLResponse(Object obj, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphQLResponse copy$default(GraphQLResponse graphQLResponse, Object obj, List list, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = graphQLResponse.data;
        }
        if ((i2 & 2) != 0) {
            list = graphQLResponse.errors;
        }
        return graphQLResponse.copy(obj, list);
    }

    public final T component1() {
        return this.data;
    }

    public final List<GraphQLError> component2() {
        return this.errors;
    }

    public final GraphQLResponse<T> copy(T data, List<GraphQLError> errors) {
        return new GraphQLResponse<>(data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQLResponse)) {
            return false;
        }
        GraphQLResponse graphQLResponse = (GraphQLResponse) other;
        return Intrinsics.areEqual(this.data, graphQLResponse.data) && Intrinsics.areEqual(this.errors, graphQLResponse.errors);
    }

    public final T getData() {
        return this.data;
    }

    public final List<GraphQLError> getErrors() {
        return this.errors;
    }

    public int hashCode() {
        T t2 = this.data;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        List<GraphQLError> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GraphQLResponse(data=" + this.data + ", errors=" + this.errors + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
