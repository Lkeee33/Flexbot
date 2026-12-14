package com.amazon.rabbit.android.business.tasks.getTRGroup;

import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface GetTRGroupRequestCallback {
    void onGetTRGroupRequestFailed(String str, List<TRandItems> list, int i2);

    void onGetTRGroupRequestSucceeded(List<TRandItems> list);

    void onInvalidBarcodeScanned(String str);

    void onNetworkFailure(String str);
}
