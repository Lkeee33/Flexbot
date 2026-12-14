package com.amazon.accesspointdxcore.model.odin.enums;

import com.amazon.accesspointdxcore.model.common.enums.RetryableNature;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PACKAGE_TOO_BIG' uses external variables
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
public final class OpenSlotFailureReasonCode {
    private static final /* synthetic */ OpenSlotFailureReasonCode[] $VALUES;
    public static final OpenSlotFailureReasonCode BLUETOOTH_NOT_ENABLED;
    public static final OpenSlotFailureReasonCode FAILED_ITINERARY;
    public static final OpenSlotFailureReasonCode INVALID_REQUEST;
    public static final OpenSlotFailureReasonCode MULTIPLE_PACKAGES_INSIDE;
    public static final OpenSlotFailureReasonCode NO_ACTIVE_SESSION;
    public static final OpenSlotFailureReasonCode NO_FREE_LOCKER;
    public static final OpenSlotFailureReasonCode ODIN_ERROR;
    public static final OpenSlotFailureReasonCode PACKAGE_ALREADY_DELIVERED;
    public static final OpenSlotFailureReasonCode PACKAGE_ALREADY_PICKED;
    public static final OpenSlotFailureReasonCode PACKAGE_NOT_FOR_THIS_LOCKER;
    public static final OpenSlotFailureReasonCode PACKAGE_NOT_FOUND_IN_ITINERARY;
    public static final OpenSlotFailureReasonCode PACKAGE_TOO_BIG;
    public static final OpenSlotFailureReasonCode SKIP_PACKAGE;
    public static final OpenSlotFailureReasonCode SLOT_ALREADY_EMPTY;
    private final RetryableNature retryableNature;

    private static /* synthetic */ OpenSlotFailureReasonCode[] $values() {
        return new OpenSlotFailureReasonCode[]{PACKAGE_TOO_BIG, NO_FREE_LOCKER, SKIP_PACKAGE, ODIN_ERROR, PACKAGE_ALREADY_PICKED, PACKAGE_ALREADY_DELIVERED, PACKAGE_NOT_FOUND_IN_ITINERARY, PACKAGE_NOT_FOR_THIS_LOCKER, INVALID_REQUEST, FAILED_ITINERARY, NO_ACTIVE_SESSION, MULTIPLE_PACKAGES_INSIDE, SLOT_ALREADY_EMPTY, BLUETOOTH_NOT_ENABLED};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        PACKAGE_TOO_BIG = new OpenSlotFailureReasonCode("PACKAGE_TOO_BIG", 0, retryableNature);
        NO_FREE_LOCKER = new OpenSlotFailureReasonCode("NO_FREE_LOCKER", 1, retryableNature);
        SKIP_PACKAGE = new OpenSlotFailureReasonCode("SKIP_PACKAGE", 2, retryableNature);
        ODIN_ERROR = new OpenSlotFailureReasonCode("ODIN_ERROR", 3, retryableNature);
        PACKAGE_ALREADY_PICKED = new OpenSlotFailureReasonCode("PACKAGE_ALREADY_PICKED", 4, retryableNature);
        PACKAGE_ALREADY_DELIVERED = new OpenSlotFailureReasonCode("PACKAGE_ALREADY_DELIVERED", 5, retryableNature);
        PACKAGE_NOT_FOUND_IN_ITINERARY = new OpenSlotFailureReasonCode("PACKAGE_NOT_FOUND_IN_ITINERARY", 6, retryableNature);
        PACKAGE_NOT_FOR_THIS_LOCKER = new OpenSlotFailureReasonCode("PACKAGE_NOT_FOR_THIS_LOCKER", 7, retryableNature);
        INVALID_REQUEST = new OpenSlotFailureReasonCode("INVALID_REQUEST", 8, retryableNature);
        FAILED_ITINERARY = new OpenSlotFailureReasonCode("FAILED_ITINERARY", 9, retryableNature);
        RetryableNature retryableNature2 = RetryableNature.RETRYABLE_WITH_CONTEXT;
        NO_ACTIVE_SESSION = new OpenSlotFailureReasonCode("NO_ACTIVE_SESSION", 10, retryableNature2);
        MULTIPLE_PACKAGES_INSIDE = new OpenSlotFailureReasonCode("MULTIPLE_PACKAGES_INSIDE", 11, retryableNature2);
        SLOT_ALREADY_EMPTY = new OpenSlotFailureReasonCode("SLOT_ALREADY_EMPTY", 12, retryableNature);
        BLUETOOTH_NOT_ENABLED = new OpenSlotFailureReasonCode("BLUETOOTH_NOT_ENABLED", 13, retryableNature2);
        $VALUES = $values();
    }

    private OpenSlotFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static OpenSlotFailureReasonCode valueOf(String str) {
        return (OpenSlotFailureReasonCode) Enum.valueOf(OpenSlotFailureReasonCode.class, str);
    }

    public static OpenSlotFailureReasonCode[] values() {
        return (OpenSlotFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
