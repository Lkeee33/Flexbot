package com.amplifyframework.core.store;

import kotlin.Metadata;

/* JADX INFO: compiled from: KeyValueRepository.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/store/KeyValueRepository;", "", "put", "", "dataKey", "", "value", "get", "remove", "removeAll", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KeyValueRepository {

    /* JADX INFO: compiled from: KeyValueRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void removeAll(KeyValueRepository keyValueRepository) {
            KeyValueRepository.super.removeAll();
        }
    }

    String get(String dataKey);

    void put(String dataKey, String value);

    void remove(String dataKey);

    default void removeAll() {
    }
}
