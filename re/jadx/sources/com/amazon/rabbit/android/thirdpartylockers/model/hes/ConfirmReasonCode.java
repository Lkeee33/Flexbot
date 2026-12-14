package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import kotlin.Metadata;

/* JADX INFO: compiled from: HesReasonCodes.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ConfirmReasonCode;", "", "<init>", "()V", "DELIVERY", "", "PICKUP", "PACKAGE_DOES_NOT_FIT", ConfirmReasonCode.LOCKER_ISSUE, ConfirmReasonCode.EMPTY_SLOT, "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConfirmReasonCode {
    public static final String DELIVERY = "DELIVERY";
    public static final String EMPTY_SLOT = "EMPTY_SLOT";
    public static final ConfirmReasonCode INSTANCE = new ConfirmReasonCode();
    public static final String LOCKER_ISSUE = "LOCKER_ISSUE";
    public static final String PACKAGE_DOES_NOT_FIT = "PACKAGE_DOES_NOT_FIT";
    public static final String PICKUP = "PICKUP";

    private ConfirmReasonCode() {
    }
}
