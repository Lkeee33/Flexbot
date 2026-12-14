package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import kotlin.Metadata;

/* JADX INFO: compiled from: HesReasonCodes.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessReasonCode;", "", "<init>", "()V", "DELIVERY", "", "PICKUP", SlotAccessReasonCode.DOOR_DID_NOT_OPEN, SlotAccessReasonCode.DAMAGED_SLOT, "PACKAGE_DOES_NOT_FIT", SlotAccessReasonCode.OPEN_AGAIN, SlotAccessReasonCode.SLOT_OCCUPIED, "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SlotAccessReasonCode {
    public static final String DAMAGED_SLOT = "DAMAGED_SLOT";
    public static final String DELIVERY = "DELIVERY";
    public static final String DOOR_DID_NOT_OPEN = "DOOR_DID_NOT_OPEN";
    public static final SlotAccessReasonCode INSTANCE = new SlotAccessReasonCode();
    public static final String OPEN_AGAIN = "OPEN_AGAIN";
    public static final String PACKAGE_DOES_NOT_FIT = "PACKAGE_DOES_NOT_FIT";
    public static final String PICKUP = "PICKUP";
    public static final String SLOT_OCCUPIED = "SLOT_OCCUPIED";

    private SlotAccessReasonCode() {
    }
}
