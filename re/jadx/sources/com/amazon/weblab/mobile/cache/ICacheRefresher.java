package com.amazon.weblab.mobile.cache;

import com.amazon.weblab.mobile.model.TreatmentAssignment;
import java.util.Collection;

/* JADX INFO: loaded from: classes18.dex */
public interface ICacheRefresher {
    void refresh();

    void refreshTreatment(TreatmentAssignment treatmentAssignment);

    void refreshTreatment(Collection<TreatmentAssignment> collection);
}
