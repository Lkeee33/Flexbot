package com.amazon.rabbit.offlinesupportservice.storage;

/* JADX INFO: loaded from: classes16.dex */
public interface KeyProvider<KeyType> {
    void clear();

    KeyType retrieveKey();

    void saveKey(KeyType keytype);
}
