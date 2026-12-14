package com.amazon.rabbitjjandroid.interfaces.handoff;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: HandoffStateContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffStateContract;", "", "protocolVersion", "", "getProtocolVersion", "()I", "stopId", "", "getStopId", "()Ljava/lang/String;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()J", "scannedBarcodes", "", "getScannedBarcodes", "()Ljava/util/List;", "completedSubstopIds", "getCompletedSubstopIds", "pendingActions", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/PendingDeliveryAction;", "getPendingActions", "scanEvents", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/ScanEventContract;", "getScanEvents", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffStateContract {
    List<String> getCompletedSubstopIds();

    List<PendingDeliveryAction> getPendingActions();

    int getProtocolVersion();

    List<ScanEventContract> getScanEvents();

    List<String> getScannedBarcodes();

    String getStopId();

    long getTimestamp();
}
