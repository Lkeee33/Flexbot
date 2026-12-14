package com.citibox.devices.domain.models;

import com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OperationState.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/citibox/devices/domain/models/OperationState;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "READY", MultiCyclePickupMetricsDelegate.METRICS_DESCRIPTION_TYPE.STARTED, "SETTING_TIME", "OBTAINING_DEVINFO", "CHECKING_OPEN_TABLE", "CHECKING_RESET_TABLE", "SENDING_OPEN_TABLE", "SENDING_RESET_TABLE", "OPENING", "GOING_HIBERNATING", "SETTING_INSTALLATION_MODE", "SETTING_ACTIVATION_MODE", "CHECKING_DEVINFO", "SYNCHRONIZING", "COMPLETED", "HIBERNATING", "WAITING_CLOSE", "CLOSING_FAILED", "INITIALIZING_OPENING", "OPENING_FAILED", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum OperationState {
    UNKNOWN,
    READY,
    STARTED,
    SETTING_TIME,
    OBTAINING_DEVINFO,
    CHECKING_OPEN_TABLE,
    CHECKING_RESET_TABLE,
    SENDING_OPEN_TABLE,
    SENDING_RESET_TABLE,
    OPENING,
    GOING_HIBERNATING,
    SETTING_INSTALLATION_MODE,
    SETTING_ACTIVATION_MODE,
    CHECKING_DEVINFO,
    SYNCHRONIZING,
    COMPLETED,
    HIBERNATING,
    WAITING_CLOSE,
    CLOSING_FAILED,
    INITIALIZING_OPENING,
    OPENING_FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<OperationState> getEntries() {
        return $ENTRIES;
    }
}
