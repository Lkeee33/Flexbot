package com.amazon.accesspointdxcore.model.odin.enums;

import com.amazon.accesspointdxcore.model.common.enums.RetryableNature;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ODIN_ERROR' uses external variables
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
public final class VerifyPackagesInLockerFailureReasonCode {
    private static final /* synthetic */ VerifyPackagesInLockerFailureReasonCode[] $VALUES;
    public static final VerifyPackagesInLockerFailureReasonCode INVALID_REQUEST;
    public static final VerifyPackagesInLockerFailureReasonCode NO_ACTIVE_SESSION;
    public static final VerifyPackagesInLockerFailureReasonCode ODIN_ERROR;
    public static final VerifyPackagesInLockerFailureReasonCode PACKAGE_NOT_FOUND_IN_ITINERARY;
    public static final VerifyPackagesInLockerFailureReasonCode UNABLE_TO_VERIFY;
    private final RetryableNature retryableNature;

    private static /* synthetic */ VerifyPackagesInLockerFailureReasonCode[] $values() {
        return new VerifyPackagesInLockerFailureReasonCode[]{ODIN_ERROR, PACKAGE_NOT_FOUND_IN_ITINERARY, INVALID_REQUEST, NO_ACTIVE_SESSION, UNABLE_TO_VERIFY};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        ODIN_ERROR = new VerifyPackagesInLockerFailureReasonCode("ODIN_ERROR", 0, retryableNature);
        PACKAGE_NOT_FOUND_IN_ITINERARY = new VerifyPackagesInLockerFailureReasonCode("PACKAGE_NOT_FOUND_IN_ITINERARY", 1, retryableNature);
        INVALID_REQUEST = new VerifyPackagesInLockerFailureReasonCode("INVALID_REQUEST", 2, retryableNature);
        NO_ACTIVE_SESSION = new VerifyPackagesInLockerFailureReasonCode("NO_ACTIVE_SESSION", 3, RetryableNature.RETRYABLE_WITH_CONTEXT);
        UNABLE_TO_VERIFY = new VerifyPackagesInLockerFailureReasonCode("UNABLE_TO_VERIFY", 4, retryableNature);
        $VALUES = $values();
    }

    private VerifyPackagesInLockerFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static VerifyPackagesInLockerFailureReasonCode valueOf(String str) {
        return (VerifyPackagesInLockerFailureReasonCode) Enum.valueOf(VerifyPackagesInLockerFailureReasonCode.class, str);
    }

    public static VerifyPackagesInLockerFailureReasonCode[] values() {
        return (VerifyPackagesInLockerFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
