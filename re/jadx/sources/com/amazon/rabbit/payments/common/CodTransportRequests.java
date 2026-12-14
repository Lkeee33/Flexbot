package com.amazon.rabbit.payments.common;

import com.amazon.rabbit.android.data.ptrs.model.MutableItem;
import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public interface CodTransportRequests {
    List<MutableItem> getAcceptedItems(List<MutableItem> list);

    void updateCODTRs(List<TRandItems> list);
}
