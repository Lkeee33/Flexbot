package com.amazon.rabbit.business.nfcscan.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: NFCScanStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/util/NFCScanStore;", "", "setUserDidScanNFC", "", "didNFCScanned", "", "removeDidNFCScanned", "setRecoverableError", "count", "", "setNonRecoverableError", "getRecoverableErrorCount", "getNonRecoverableErrorCount", "removeErrorCounts", "setFailureReason", "reason", "Lcom/amazon/rabbit/business/nfcscan/util/NFCScanFailureReason;", "getFailureReason", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NFCScanStore {
    boolean didNFCScanned();

    String getFailureReason();

    int getNonRecoverableErrorCount();

    int getRecoverableErrorCount();

    void removeDidNFCScanned();

    void removeErrorCounts();

    void setFailureReason(NFCScanFailureReason reason);

    void setNonRecoverableError(int count);

    void setRecoverableError(int count);

    void setUserDidScanNFC();
}
