package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import kotlin.Metadata;

/* JADX INFO: compiled from: HesReasonCodes.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/HesSlotAccessErrorCode;", "", "<init>", "()V", HesSlotAccessErrorCode.OPERATION_NOT_INITIALIZED, "", "CUSTOMER_PICKED_UP", "LOCKER_UNAVAILABLE", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HesSlotAccessErrorCode {
    public static final String CUSTOMER_PICKED_UP = "CUSTOMER_PICKED_UP";
    public static final HesSlotAccessErrorCode INSTANCE = new HesSlotAccessErrorCode();
    public static final String LOCKER_UNAVAILABLE = "LOCKER_UNAVAILABLE";
    public static final String OPERATION_NOT_INITIALIZED = "OPERATION_NOT_INITIALIZED";

    private HesSlotAccessErrorCode() {
    }
}
