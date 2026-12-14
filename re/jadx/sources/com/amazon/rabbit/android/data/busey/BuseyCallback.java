package com.amazon.rabbit.android.data.busey;

/* JADX INFO: loaded from: classes3.dex */
public interface BuseyCallback {
    void fetchResults(boolean z2);

    BuseyAsyncTask.BuseySyncTypes getId();

    boolean isEqual(BuseyAsyncTask.BuseySyncTypes buseySyncTypes);
}
