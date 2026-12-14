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
public final class ResetConnectionTimeoutFailureReasonCode {
    private static final /* synthetic */ ResetConnectionTimeoutFailureReasonCode[] $VALUES;
    public static final ResetConnectionTimeoutFailureReasonCode BLUETOOTH_NOT_ENABLED;
    public static final ResetConnectionTimeoutFailureReasonCode INVALID_REQUEST;
    public static final ResetConnectionTimeoutFailureReasonCode NO_ACTIVE_SESSION;
    public static final ResetConnectionTimeoutFailureReasonCode ODIN_ERROR;
    private final RetryableNature retryableNature;

    private static /* synthetic */ ResetConnectionTimeoutFailureReasonCode[] $values() {
        return new ResetConnectionTimeoutFailureReasonCode[]{ODIN_ERROR, INVALID_REQUEST, NO_ACTIVE_SESSION, BLUETOOTH_NOT_ENABLED};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        ODIN_ERROR = new ResetConnectionTimeoutFailureReasonCode("ODIN_ERROR", 0, retryableNature);
        INVALID_REQUEST = new ResetConnectionTimeoutFailureReasonCode("INVALID_REQUEST", 1, retryableNature);
        RetryableNature retryableNature2 = RetryableNature.RETRYABLE_WITH_CONTEXT;
        NO_ACTIVE_SESSION = new ResetConnectionTimeoutFailureReasonCode("NO_ACTIVE_SESSION", 2, retryableNature2);
        BLUETOOTH_NOT_ENABLED = new ResetConnectionTimeoutFailureReasonCode("BLUETOOTH_NOT_ENABLED", 3, retryableNature2);
        $VALUES = $values();
    }

    private ResetConnectionTimeoutFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static ResetConnectionTimeoutFailureReasonCode valueOf(String str) {
        return (ResetConnectionTimeoutFailureReasonCode) Enum.valueOf(ResetConnectionTimeoutFailureReasonCode.class, str);
    }

    public static ResetConnectionTimeoutFailureReasonCode[] values() {
        return (ResetConnectionTimeoutFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
