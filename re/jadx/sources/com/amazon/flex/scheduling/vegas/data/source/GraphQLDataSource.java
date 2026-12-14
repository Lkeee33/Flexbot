package com.amazon.flex.scheduling.vegas.data.source;

import com.amazon.flex.scheduling.shared.models.Either;
import com.amazonaws.services.s3.internal.Constants;
import com.apollographql.apollo3.api.Query;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GraphQLDataSource.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J>\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u0002H\n0\u0007\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\n0\rH¦@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/source/GraphQLDataSource;", "", "statusCodeExtension", "", "getStatusCodeExtension", "()Ljava/lang/String;", "query", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "D", "Lcom/apollographql/apollo3/api/Query$Data;", Constants.URL_ENCODING, "Lcom/apollographql/apollo3/api/Query;", "(Ljava/lang/String;Lcom/apollographql/apollo3/api/Query;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GraphQLDataSource {

    /* JADX INFO: compiled from: GraphQLDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getStatusCodeExtension(GraphQLDataSource graphQLDataSource) {
            return GraphQLDataSource.super.getStatusCodeExtension();
        }
    }

    default String getStatusCodeExtension() {
        return "statusCode";
    }

    <D extends Query.Data> Object query(String str, Query<D> query, Continuation<? super Either<? extends Exception, ? extends D>> continuation);
}
