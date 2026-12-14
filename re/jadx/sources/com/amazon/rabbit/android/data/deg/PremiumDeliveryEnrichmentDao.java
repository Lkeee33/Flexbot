package com.amazon.rabbit.android.data.deg;

import com.amazon.rabbit.android.data.model.PremiumDeliveryEnrichment;
import kotlin.Metadata;

/* JADX INFO: compiled from: PremiumDeliveryEnrichmentDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/PremiumDeliveryEnrichmentDao;", "", "upsertPremiumDeliveryData", "", "dataBlob", "", "getPremiumDeliveryEnrichment", "Lcom/amazon/rabbit/android/data/model/PremiumDeliveryEnrichment;", "clearPremiumDeliveryEnrichments", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PremiumDeliveryEnrichmentDao {
    void clearPremiumDeliveryEnrichments();

    PremiumDeliveryEnrichment getPremiumDeliveryEnrichment();

    void upsertPremiumDeliveryData(String dataBlob);
}
