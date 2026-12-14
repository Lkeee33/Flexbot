package com.citibox.devices.domain.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DeviceEventType.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEventType;", "", "(Ljava/lang/String;I)V", "FRAME_ACCEPTED", "FRAME_REJECTED", "INVALID_STATE", "DOOR_OPEN_START", "OPEN_DOOR_SLIP_DETECTED", "DOOR_OPEN_SUCCESS", "LATCH_OUTSIDE_WHILE_OPENING", "OPEN_MOTION_NOT_DETECTED", "DOOR_OPEN_ERROR", "DOOR_CLOSE_SUCCESS", "CLOSE_SLIP_REMAINING_INSIDE", "CLOSE_HIT_NOT_DETECTED", "CLOSE_SLIP_DETECTED", "CLOSE_TIMEOUT", "CLOSE_ERROR", "DOOR_OPEN_INCORRECT", "UNKNOWN", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DeviceEventType {
    FRAME_ACCEPTED,
    FRAME_REJECTED,
    INVALID_STATE,
    DOOR_OPEN_START,
    OPEN_DOOR_SLIP_DETECTED,
    DOOR_OPEN_SUCCESS,
    LATCH_OUTSIDE_WHILE_OPENING,
    OPEN_MOTION_NOT_DETECTED,
    DOOR_OPEN_ERROR,
    DOOR_CLOSE_SUCCESS,
    CLOSE_SLIP_REMAINING_INSIDE,
    CLOSE_HIT_NOT_DETECTED,
    CLOSE_SLIP_DETECTED,
    CLOSE_TIMEOUT,
    CLOSE_ERROR,
    DOOR_OPEN_INCORRECT,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DeviceEventType> getEntries() {
        return $ENTRIES;
    }
}
