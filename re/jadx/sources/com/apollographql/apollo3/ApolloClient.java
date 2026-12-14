package com.apollographql.apollo3;

import com.apollographql.apollo3.api.CustomScalarAdapters;
import com.apollographql.apollo3.api.ExecutionContext;
import com.apollographql.apollo3.api.http.HttpMethod;
import com.apollographql.apollo3.interceptor.ApolloInterceptor;
import com.apollographql.apollo3.interceptor.AutoPersistedQueryInterceptor;
import com.apollographql.apollo3.interceptor.NetworkInterceptor;
import com.apollographql.apollo3.internal.DispatchersKt;
import com.apollographql.apollo3.network.NetworkTransport;
import com.apollographql.apollo3.network.http.BatchingHttpInterceptor;
import com.apollographql.apollo3.network.http.DefaultHttpEngine;
import com.apollographql.apollo3.network.http.HttpNetworkTransport;
import com.apollographql.apollo3.network.ws.DefaultWebSocketEngine;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: ApolloClient.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class ApolloClient implements Closeable {
    public static final Companion Companion = new Companion(0);
    public final ConcurrencyInfo concurrencyInfo;
    public final CustomScalarAdapters customScalarAdapters;
    public final Boolean enableAutoPersistedQueries;
    public final ExecutionContext executionContext;
    public final List<ApolloInterceptor> interceptors;
    public final NetworkInterceptor networkInterceptor;
    public final HttpNetworkTransport networkTransport;
    public final NetworkTransport subscriptionNetworkTransport;

    /* JADX INFO: compiled from: ApolloClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apollographql/apollo3/ApolloClient$Builder;", "", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public AutoPersistedQueryInterceptor apqInterceptor;
        public Boolean enableAutoPersistedQueries;
        public DefaultHttpEngine httpEngine;
        public String httpServerUrl;
        public DefaultWebSocketEngine webSocketEngine;
        public final CustomScalarAdapters.Builder customScalarAdaptersBuilder = new CustomScalarAdapters.Builder();
        public final ArrayList _interceptors = new ArrayList();
        public final ArrayList httpInterceptors = new ArrayList();
        public final ExecutionContext executionContext = ExecutionContext.Empty;

        public Builder() {
            DispatchersKt.failOnNativeIfLegacyMemoryManager();
        }

        public static Builder autoPersistedQueries$default(Builder builder, HttpMethod httpMethodForHashedQueries, HttpMethod httpMethodForDocumentQueries, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                httpMethodForHashedQueries = HttpMethod.Get;
            }
            if ((i2 & 2) != 0) {
                httpMethodForDocumentQueries = HttpMethod.Post;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            builder.getClass();
            Intrinsics.checkNotNullParameter(httpMethodForHashedQueries, "httpMethodForHashedQueries");
            Intrinsics.checkNotNullParameter(httpMethodForDocumentQueries, "httpMethodForDocumentQueries");
            builder.apqInterceptor = new AutoPersistedQueryInterceptor(httpMethodForHashedQueries, httpMethodForDocumentQueries);
            builder.enableAutoPersistedQueries = Boolean.valueOf(z2);
            return builder;
        }

        public static Builder httpBatching$default(Builder builder, long j2, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j2 = 10;
            }
            if ((i3 & 2) != 0) {
                i2 = 10;
            }
            builder.getClass();
            BatchingHttpInterceptor httpInterceptor = new BatchingHttpInterceptor(j2, i2, 4);
            Intrinsics.checkNotNullParameter(httpInterceptor, "httpInterceptor");
            builder.httpInterceptors.add(httpInterceptor);
            return builder;
        }
    }

    /* JADX INFO: compiled from: ApolloClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apollographql/apollo3/ApolloClient$Companion;", "", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ApolloClient() {
        throw null;
    }

    public ApolloClient(HttpNetworkTransport httpNetworkTransport, CustomScalarAdapters customScalarAdapters, NetworkTransport networkTransport, List list, ExecutionContext executionContext, Boolean bool) {
        this.networkTransport = httpNetworkTransport;
        this.customScalarAdapters = customScalarAdapters;
        this.subscriptionNetworkTransport = networkTransport;
        this.interceptors = list;
        this.executionContext = executionContext;
        this.enableAutoPersistedQueries = bool;
        CoroutineDispatcher defaultDispatcher = DispatchersKt.getDefaultDispatcher();
        this.concurrencyInfo = new ConcurrencyInfo(CoroutineScopeKt.CoroutineScope(defaultDispatcher), defaultDispatcher);
        this.networkInterceptor = new NetworkInterceptor(httpNetworkTransport, networkTransport, defaultDispatcher);
    }

    @Deprecated
    @JvmStatic
    public static final Builder builder() {
        Companion.getClass();
        return new Builder();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        CoroutineScopeKt.cancel$default(this.concurrencyInfo.coroutineScope, null, 1, null);
        this.networkTransport.dispose();
        this.subscriptionNetworkTransport.dispose();
    }
}
