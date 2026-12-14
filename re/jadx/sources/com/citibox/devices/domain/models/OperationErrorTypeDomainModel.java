package com.citibox.devices.domain.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OperationErrorTypeDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/models/OperationErrorTypeDomainModel;", "", "(Ljava/lang/String;I)V", "ERROR_FRAME", "INVALID_FRAME", "MAX_ATTEMPTS", "INVALID_ACTION", "CLOSING_TIMEOUT", "OPEN_LATCH_OUTSIDE_WHILE_OPENING", "OPEN_MOTION_NOT_DETECTED", "CLOSING_HIT_NOT_DETECTED", "CLOSING_SLIP_NOT_DETECTED", "SEVERAL_LOCKS_WITH_SHARED_DATA_MATRIX", "UNKNOWN_ERROR_WHILE_OPENING", "OPEN_SLIP_REMAINED_INSIDE", "UNKNOWN", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum OperationErrorTypeDomainModel {
    ERROR_FRAME,
    INVALID_FRAME,
    MAX_ATTEMPTS,
    INVALID_ACTION,
    CLOSING_TIMEOUT,
    OPEN_LATCH_OUTSIDE_WHILE_OPENING,
    OPEN_MOTION_NOT_DETECTED,
    CLOSING_HIT_NOT_DETECTED,
    CLOSING_SLIP_NOT_DETECTED,
    SEVERAL_LOCKS_WITH_SHARED_DATA_MATRIX,
    UNKNOWN_ERROR_WHILE_OPENING,
    OPEN_SLIP_REMAINED_INSIDE,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<OperationErrorTypeDomainModel> getEntries() {
        return $ENTRIES;
    }
}
