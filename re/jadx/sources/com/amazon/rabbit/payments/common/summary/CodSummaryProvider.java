package com.amazon.rabbit.payments.common.summary;

import com.amazon.rabbit.payments.common.model.CodSummary;

/* JADX INFO: loaded from: classes16.dex */
public interface CodSummaryProvider {
    CodSummary getCodSummary();

    void updateCodSummaryInfo(CodSummary codSummary);
}
