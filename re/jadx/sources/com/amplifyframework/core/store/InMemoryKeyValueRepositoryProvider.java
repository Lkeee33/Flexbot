package com.amplifyframework.core.store;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InMemoryKeyValueRepositoryProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amplifyframework/core/store/InMemoryKeyValueRepositoryProvider;", "", "<init>", "()V", "inMemoryRepositories", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/amplifyframework/core/store/InMemoryKeyValueRepository;", "getKeyValueRepository", "name", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InMemoryKeyValueRepositoryProvider {
    public static final InMemoryKeyValueRepositoryProvider INSTANCE = new InMemoryKeyValueRepositoryProvider();
    private static final ConcurrentHashMap<String, InMemoryKeyValueRepository> inMemoryRepositories = new ConcurrentHashMap<>();

    private InMemoryKeyValueRepositoryProvider() {
    }

    public final synchronized InMemoryKeyValueRepository getKeyValueRepository(String name) {
        InMemoryKeyValueRepository inMemoryKeyValueRepository;
        InMemoryKeyValueRepository inMemoryKeyValueRepositoryPutIfAbsent;
        try {
            Intrinsics.checkNotNullParameter(name, "name");
            ConcurrentHashMap<String, InMemoryKeyValueRepository> concurrentHashMap = inMemoryRepositories;
            inMemoryKeyValueRepository = concurrentHashMap.get(name);
            if (inMemoryKeyValueRepository == null && (inMemoryKeyValueRepositoryPutIfAbsent = concurrentHashMap.putIfAbsent(name, (inMemoryKeyValueRepository = new InMemoryKeyValueRepository()))) != null) {
                inMemoryKeyValueRepository = inMemoryKeyValueRepositoryPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(inMemoryKeyValueRepository, "getOrPut(...)");
        } catch (Throwable th) {
            throw th;
        }
        return inMemoryKeyValueRepository;
    }
}
