package com.amazon.rabbit.android.accesspoints.business.elockers.openslot;

import kotlin.Metadata;

/* JADX INFO: compiled from: OpenELockerSlotContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotMetricsConstants;", "", "<init>", "()V", "OPEN_ELOCKER_SLOT", "", "OPEN_ELOCKER_SLOT_OFFLINE", "OPEN_ELOCKER_SLOT_IN_PROGRESS", "PROMPT_IF_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT", "CLOSED_DISCONNECTED_ELOCKER_BUTTON", "YES_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT", "NO_SLOT_DID_NOT_OPEN_AFTER_EARLY_DISCONNECT", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OpenELockerSlotMetricsConstants {
    public static final String CLOSED_DISCONNECTED_ELOCKER_BUTTON = "closed_disconnected_elocker_button";
    public static final OpenELockerSlotMetricsConstants INSTANCE = new OpenELockerSlotMetricsConstants();
    public static final String NO_SLOT_DID_NOT_OPEN_AFTER_EARLY_DISCONNECT = "no_slot_did_not_open_after_early_disconnect";
    public static final String OPEN_ELOCKER_SLOT = "open_elocker_slot";
    public static final String OPEN_ELOCKER_SLOT_IN_PROGRESS = "open_elocker_in_progress";
    public static final String OPEN_ELOCKER_SLOT_OFFLINE = "open_elocker_slot_offline";
    public static final String PROMPT_IF_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT = "prompt_if_fulfillment_completed_after_disconnect";
    public static final String YES_FULFILLMENT_COMPLETED_AFTER_EARLY_DISCONNECT = "yes_fulfillment_completed_after_early_disconnect";

    private OpenELockerSlotMetricsConstants() {
    }
}
