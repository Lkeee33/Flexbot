package com.apollographql.apollo3.api;

import com.apollographql.apollo3.api.Operation.Data;
import com.apollographql.apollo3.api.http.HttpHeader;
import com.apollographql.apollo3.api.http.HttpMethod;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApolloRequest.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class ApolloRequest<D extends Operation.Data> {
    public final Boolean canBeBatched;
    public final Boolean enableAutoPersistedQueries;
    public final ExecutionContext executionContext;
    public final List<HttpHeader> httpHeaders;
    public final HttpMethod httpMethod;
    public final Operation<D> operation;
    public final UUID requestUuid;
    public final Boolean sendApqExtensions;
    public final Boolean sendDocument;

    /* JADX INFO: compiled from: ApolloRequest.kt */
    public static final class Builder<D extends Operation.Data> {
        public Boolean canBeBatched;
        public Boolean enableAutoPersistedQueries;
        public ExecutionContext executionContext;
        public List<HttpHeader> httpHeaders;
        public HttpMethod httpMethod;
        public final Operation<D> operation;
        public UUID requestUuid;
        public Boolean sendApqExtensions;
        public Boolean sendDocument;

        public Builder(Operation<D> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            this.requestUuid = uuidRandomUUID;
            this.executionContext = ExecutionContext.Empty;
        }

        public final ApolloRequest<D> build() {
            return new ApolloRequest<>(this.operation, this.requestUuid, this.executionContext, this.httpMethod, this.httpHeaders, this.sendApqExtensions, this.sendDocument, this.enableAutoPersistedQueries, this.canBeBatched);
        }
    }

    public ApolloRequest(Operation operation, UUID uuid, ExecutionContext executionContext, HttpMethod httpMethod, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.operation = operation;
        this.requestUuid = uuid;
        this.executionContext = executionContext;
        this.httpMethod = httpMethod;
        this.httpHeaders = list;
        this.sendApqExtensions = bool;
        this.sendDocument = bool2;
        this.enableAutoPersistedQueries = bool3;
        this.canBeBatched = bool4;
    }

    public final Builder<D> newBuilder() {
        Operation<D> operation = this.operation;
        Intrinsics.checkNotNullParameter(operation, "operation");
        Builder<D> builder = new Builder<>(operation);
        UUID requestUuid = this.requestUuid;
        Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
        builder.requestUuid = requestUuid;
        ExecutionContext executionContext = this.executionContext;
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        Intrinsics.checkNotNullParameter(executionContext, "<set-?>");
        builder.executionContext = executionContext;
        builder.httpMethod = this.httpMethod;
        builder.httpHeaders = this.httpHeaders;
        builder.sendApqExtensions = this.sendApqExtensions;
        builder.sendDocument = this.sendDocument;
        builder.enableAutoPersistedQueries = this.enableAutoPersistedQueries;
        builder.canBeBatched = this.canBeBatched;
        return builder;
    }
}
