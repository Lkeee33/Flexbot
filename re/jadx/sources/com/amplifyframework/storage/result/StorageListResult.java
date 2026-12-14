package com.amplifyframework.storage.result;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.storage.StorageItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public final class StorageListResult {
    private final List<String> excludedSubpaths;
    private final List<StorageItem> items;
    private final String nextToken;

    private StorageListResult(List<StorageItem> list, String str, List<String> list2) {
        this.items = list;
        this.nextToken = str;
        this.excludedSubpaths = list2;
    }

    @NonNull
    public static StorageListResult fromItems(@Nullable List<StorageItem> list, @Nullable String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        return new StorageListResult(Collections.unmodifiableList(arrayList), str, Collections.EMPTY_LIST);
    }

    public static StorageListResult fromItems(List<StorageItem> list, String str, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        return new StorageListResult(Collections.unmodifiableList(arrayList), str, list2);
    }

    public List<String> getExcludedSubpaths() {
        return this.excludedSubpaths;
    }

    @NonNull
    public List<StorageItem> getItems() {
        return this.items;
    }

    public String getNextToken() {
        return this.nextToken;
    }
}
