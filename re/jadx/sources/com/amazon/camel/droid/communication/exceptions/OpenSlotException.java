package com.amazon.camel.droid.communication.exceptions;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class OpenSlotException extends Exception {
    private OpenSlotErrorCode openSlotErrorCode;

    public enum OpenSlotErrorCode {
        COMMAND_PAYLOAD_DESERIALIZATION_FAILED(32),
        COMMAND_EXECUTION_FAILED_INVALID_SLOT_ID(33),
        COMMAND_EXECUTION_FAILED_INVALID_RETRIEVAL_KEY(34),
        COMMAND_EXECUTION_FAILED_INVALID_SLOT_STATUS(35),
        COMMAND_EXECUTION_FAILED_DOOR_OPEN_EVENT_TIMEDOUT(36),
        COMMAND_ARGUMENT_INVALID(37);

        private Integer value;

        OpenSlotErrorCode(Integer num) {
            this.value = num;
        }

        public static OpenSlotErrorCode get(Integer num) {
            for (OpenSlotErrorCode openSlotErrorCode : values()) {
                if (openSlotErrorCode.getValue().equals(num)) {
                    return openSlotErrorCode;
                }
            }
            return null;
        }

        public Integer getValue() {
            return this.value;
        }
    }

    public OpenSlotException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OpenSlotException(String str, OpenSlotErrorCode openSlotErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(openSlotErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString());
        this.openSlotErrorCode = openSlotErrorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OpenSlotException(String str, Throwable th, OpenSlotErrorCode openSlotErrorCode) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " (ErrorCode: ");
        sbM.append(openSlotErrorCode.toString());
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        super(sbM.toString(), th);
        this.openSlotErrorCode = openSlotErrorCode;
    }

    public OpenSlotErrorCode getOpenSlotErrorCode() {
        return this.openSlotErrorCode;
    }
}
