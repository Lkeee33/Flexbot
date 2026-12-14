package com.amazon.rabbit.business.processrearrivalqrcodescan;

import com.amazon.rabbit.android.thirdpartylockers.model.hes.HesValidateErrorCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ProcessReArrivalQRCodeScanContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/QRCodeFailureModes;", "", "<init>", "(Ljava/lang/String;I)V", "INCORRECT_LOCATION", HesValidateErrorCode.INVALID_QR_CODE, "GENERIC_FAILURE", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QRCodeFailureModes {
    INCORRECT_LOCATION,
    INVALID_QR_CODE,
    GENERIC_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<QRCodeFailureModes> getEntries() {
        return $ENTRIES;
    }
}
