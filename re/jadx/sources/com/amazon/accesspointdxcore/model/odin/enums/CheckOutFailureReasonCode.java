package com.amazon.accesspointdxcore.model.odin.enums;

import com.amazon.accesspointdxcore.model.common.enums.RetryableNature;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ACTIVE_SESSION' uses external variables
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
public final class CheckOutFailureReasonCode {
    private static final /* synthetic */ CheckOutFailureReasonCode[] $VALUES;
    public static final CheckOutFailureReasonCode ITINERARY_NOT_COMPLETED;
    public static final CheckOutFailureReasonCode NO_ACTIVE_SESSION;
    public static final CheckOutFailureReasonCode ODIN_ERROR = new CheckOutFailureReasonCode("ODIN_ERROR", 0, RetryableNature.NON_RETRYABLE);
    private final RetryableNature retryableNature;

    private static /* synthetic */ CheckOutFailureReasonCode[] $values() {
        return new CheckOutFailureReasonCode[]{ODIN_ERROR, NO_ACTIVE_SESSION, ITINERARY_NOT_COMPLETED};
    }

    static {
        RetryableNature retryableNature = RetryableNature.RETRYABLE_WITH_CONTEXT;
        NO_ACTIVE_SESSION = new CheckOutFailureReasonCode("NO_ACTIVE_SESSION", 1, retryableNature);
        ITINERARY_NOT_COMPLETED = new CheckOutFailureReasonCode("ITINERARY_NOT_COMPLETED", 2, retryableNature);
        $VALUES = $values();
    }

    private CheckOutFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static CheckOutFailureReasonCode valueOf(String str) {
        return (CheckOutFailureReasonCode) Enum.valueOf(CheckOutFailureReasonCode.class, str);
    }

    public static CheckOutFailureReasonCode[] values() {
        return (CheckOutFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
