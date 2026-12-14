package com.amazon.rabbit.android.presentation.core;

import com.amazon.rabbit.android.data.stops.model.Substop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface HelpOptionAtStop {
    static List<String> collectScannableIds(List<? extends Substop> list) {
        List<String> scannableIds;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Substop substop : list) {
                if (substop != null && (scannableIds = substop.getScannableIds()) != null) {
                    arrayList.addAll(scannableIds);
                }
            }
        }
        return arrayList;
    }

    static List<String> collectTransportRequestIds(List<? extends Substop> list) {
        List<String> trIds;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Substop substop : list) {
                if (substop != null && (trIds = substop.getTrIds()) != null) {
                    arrayList.addAll(trIds);
                }
            }
        }
        return arrayList;
    }

    default List<String> getScannableIds() {
        return Collections.EMPTY_LIST;
    }

    List<String> getSubStopKeys();

    default List<String> getTransportRequestIds() {
        return Collections.EMPTY_LIST;
    }
}
