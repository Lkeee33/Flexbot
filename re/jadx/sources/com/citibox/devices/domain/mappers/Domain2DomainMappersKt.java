package com.citibox.devices.domain.mappers;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.amazon.rabbit.breaks.business.rise.RiseTakeBreaksManagerAdapter;
import com.citibox.common.domain.exceptions.NetworkException;
import com.citibox.devices.domain.exceptions.MalformedFrameException;
import com.citibox.devices.domain.exceptions.MalformedHttpErrorException;
import com.citibox.devices.domain.exceptions.MalformedOperationException;
import com.citibox.devices.domain.exceptions.NoPermissionsException;
import com.citibox.devices.domain.exceptions.OpenException;
import com.citibox.devices.domain.exceptions.OperationException;
import com.citibox.devices.domain.exceptions.ValidationException;
import com.citibox.devices.domain.models.DeviceEventType;
import com.citibox.devices.domain.models.FinishedReason;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Domain2DomainMappers.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0012\n\u0000\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {RiseTakeBreaksManagerAdapter.UNKNOWN_ERROR, "", "deviceEventTypeFromEvent", "Lcom/citibox/devices/domain/models/DeviceEventType;", "event", "", "toFinishReason", "Lcom/citibox/devices/domain/models/FinishedReason;", "", "toHex", "", "android-lib-devices-domain"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Domain2DomainMappersKt {
    private static final String UNKNOWN_ERROR = "Unknown error";

    /* JADX WARN: Code duplicated, block: B:20:0x001e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0027  */
    public static final DeviceEventType deviceEventTypeFromEvent(int i2) {
        switch (i2) {
            case 1:
                return DeviceEventType.FRAME_ACCEPTED;
            case 2:
                return DeviceEventType.FRAME_REJECTED;
            case 3:
                return DeviceEventType.INVALID_STATE;
            case 4:
                return DeviceEventType.DOOR_OPEN_START;
            case 5:
                return DeviceEventType.OPEN_DOOR_SLIP_DETECTED;
            case 6:
                return DeviceEventType.DOOR_OPEN_SUCCESS;
            case 7:
                return DeviceEventType.LATCH_OUTSIDE_WHILE_OPENING;
            case 8:
                return DeviceEventType.OPEN_MOTION_NOT_DETECTED;
            case 9:
                return DeviceEventType.DOOR_OPEN_ERROR;
            case 10:
                return DeviceEventType.DOOR_CLOSE_SUCCESS;
            case 11:
                return DeviceEventType.CLOSE_SLIP_REMAINING_INSIDE;
            case 12:
                return DeviceEventType.CLOSE_HIT_NOT_DETECTED;
            case 13:
                return DeviceEventType.CLOSE_SLIP_DETECTED;
            case 14:
                return DeviceEventType.CLOSE_TIMEOUT;
            case 15:
                return DeviceEventType.CLOSE_ERROR;
            default:
                switch (i2) {
                    case 105:
                        return DeviceEventType.DOOR_OPEN_SUCCESS;
                    case 106:
                        return DeviceEventType.DOOR_OPEN_INCORRECT;
                    case 107:
                        return DeviceEventType.DOOR_OPEN_ERROR;
                    default:
                        return DeviceEventType.UNKNOWN;
                }
        }
    }

    public static final FinishedReason toFinishReason(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof SecurityException) {
            return FinishedReason.ErrorPermissions.INSTANCE;
        }
        boolean z2 = th instanceof NetworkException;
        String str = UNKNOWN_ERROR;
        if (z2) {
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            return new FinishedReason.ErrorConnection(str, ((NetworkException) th).getCode());
        }
        if (th instanceof NoPermissionsException) {
            String message2 = th.getMessage();
            if (message2 != null) {
                str = message2;
            }
            return new FinishedReason.ErrorConnection(str, ((NoPermissionsException) th).getCode());
        }
        if (th instanceof MalformedHttpErrorException) {
            String message3 = th.getMessage();
            if (message3 != null) {
                str = message3;
            }
            return new FinishedReason.ErrorConnection(str, ((MalformedHttpErrorException) th).getCode());
        }
        if (th instanceof ValidationException) {
            String message4 = th.getMessage();
            if (message4 != null) {
                str = message4;
            }
            return new FinishedReason.ErrorConnection(str, ((ValidationException) th).getCode());
        }
        if (th instanceof OpenException ? true : th instanceof MalformedOperationException ? true : th instanceof MalformedFrameException ? true : th instanceof OperationException) {
            String message5 = th.getMessage();
            if (message5 != null) {
                str = message5;
            }
            return new FinishedReason.ErrorDevice(str);
        }
        String message6 = th.getMessage();
        if (message6 != null) {
            str = message6;
        }
        return new FinishedReason.UnknownError(str);
    }

    public static final String toHex(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.citibox.devices.domain.mappers.Domain2DomainMappersKt.toHex.1
            public final CharSequence invoke(byte b2) {
                return DatePickerDefaults$$ExternalSyntheticOutline0.m("%02X", "format(...)", 1, new Object[]{Byte.valueOf(b2)});
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b2) {
                return invoke(b2.byteValue());
            }
        }, 30, (Object) null);
    }
}
