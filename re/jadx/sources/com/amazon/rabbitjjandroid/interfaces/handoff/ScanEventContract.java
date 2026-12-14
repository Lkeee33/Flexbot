package com.amazon.rabbitjjandroid.interfaces.handoff;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: HandoffStateContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/ScanEventContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbitjjandroid/interfaces/handoff/ScanEventType;", "getEventType", "()Lcom/amazon/rabbitjjandroid/interfaces/handoff/ScanEventType;", OptionalModuleUtils.BARCODE, "", "getBarcode", "()Ljava/lang/String;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()J", "deviceId", "getDeviceId", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanEventContract {
    String getBarcode();

    String getDeviceId();

    ScanEventType getEventType();

    long getTimestamp();
}
