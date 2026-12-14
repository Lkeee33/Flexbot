package com.amazon.rabbit.android.data.deg;

import com.amazon.rabbit.android.data.model.PickupScanConstraintsEnrichment;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickupScanConstraintsDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/PickupScanConstraintsDao;", "", "upsertPickupScanConstraintsData", "", "stopId", "", "dataBlob", "getPickupScanConstraintsForStop", "Lcom/amazon/rabbit/android/data/model/PickupScanConstraintsEnrichment;", "clearPickupScanConstraints", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PickupScanConstraintsDao {
    void clearPickupScanConstraints();

    PickupScanConstraintsEnrichment getPickupScanConstraintsForStop(String stopId);

    void upsertPickupScanConstraintsData(String stopId, String dataBlob);
}
