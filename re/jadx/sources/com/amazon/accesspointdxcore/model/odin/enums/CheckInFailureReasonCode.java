package com.amazon.accesspointdxcore.model.odin.enums;

import com.amazon.accesspointdxcore.model.common.enums.RetryableNature;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INVALID_REQUEST' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes22.dex */
public final class CheckInFailureReasonCode {
    private static final /* synthetic */ CheckInFailureReasonCode[] $VALUES;
    public static final CheckInFailureReasonCode BLUETOOTH_NOT_ENABLED;
    public static final CheckInFailureReasonCode INVALID_REQUEST;
    public static final CheckInFailureReasonCode LOCKER_ALREADY_FULL;
    public static final CheckInFailureReasonCode LOCKER_BUSY;
    public static final CheckInFailureReasonCode LOCKER_NOT_DISCOVERABLE;
    public static final CheckInFailureReasonCode ODIN_ERROR;
    public static final CheckInFailureReasonCode SESSION_ALREADY_ACTIVE;
    private final RetryableNature retryableNature;

    private static /* synthetic */ CheckInFailureReasonCode[] $values() {
        return new CheckInFailureReasonCode[]{INVALID_REQUEST, LOCKER_ALREADY_FULL, ODIN_ERROR, BLUETOOTH_NOT_ENABLED, LOCKER_NOT_DISCOVERABLE, LOCKER_BUSY, SESSION_ALREADY_ACTIVE};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        INVALID_REQUEST = new CheckInFailureReasonCode("INVALID_REQUEST", 0, retryableNature);
        LOCKER_ALREADY_FULL = new CheckInFailureReasonCode("LOCKER_ALREADY_FULL", 1, retryableNature);
        ODIN_ERROR = new CheckInFailureReasonCode("ODIN_ERROR", 2, retryableNature);
        RetryableNature retryableNature2 = RetryableNature.RETRYABLE_WITH_CONTEXT;
        BLUETOOTH_NOT_ENABLED = new CheckInFailureReasonCode("BLUETOOTH_NOT_ENABLED", 3, retryableNature2);
        LOCKER_NOT_DISCOVERABLE = new CheckInFailureReasonCode("LOCKER_NOT_DISCOVERABLE", 4, retryableNature2);
        LOCKER_BUSY = new CheckInFailureReasonCode("LOCKER_BUSY", 5, RetryableNature.RETRYABLE);
        SESSION_ALREADY_ACTIVE = new CheckInFailureReasonCode("SESSION_ALREADY_ACTIVE", 6, retryableNature2);
        $VALUES = $values();
    }

    private CheckInFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static CheckInFailureReasonCode valueOf(String str) {
        return (CheckInFailureReasonCode) Enum.valueOf(CheckInFailureReasonCode.class, str);
    }

    public static CheckInFailureReasonCode[] values() {
        return (CheckInFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
