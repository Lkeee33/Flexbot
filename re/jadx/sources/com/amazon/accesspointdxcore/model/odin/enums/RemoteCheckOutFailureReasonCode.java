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
public final class RemoteCheckOutFailureReasonCode {
    private static final /* synthetic */ RemoteCheckOutFailureReasonCode[] $VALUES;
    public static final RemoteCheckOutFailureReasonCode INVALID_REQUEST;
    public static final RemoteCheckOutFailureReasonCode ODIN_ERROR;
    public static final RemoteCheckOutFailureReasonCode SESSION_ALREADY_ACTIVE;
    private final RetryableNature retryableNature;

    private static /* synthetic */ RemoteCheckOutFailureReasonCode[] $values() {
        return new RemoteCheckOutFailureReasonCode[]{INVALID_REQUEST, ODIN_ERROR, SESSION_ALREADY_ACTIVE};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        INVALID_REQUEST = new RemoteCheckOutFailureReasonCode("INVALID_REQUEST", 0, retryableNature);
        ODIN_ERROR = new RemoteCheckOutFailureReasonCode("ODIN_ERROR", 1, retryableNature);
        SESSION_ALREADY_ACTIVE = new RemoteCheckOutFailureReasonCode("SESSION_ALREADY_ACTIVE", 2, RetryableNature.RETRYABLE_WITH_CONTEXT);
        $VALUES = $values();
    }

    private RemoteCheckOutFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static RemoteCheckOutFailureReasonCode valueOf(String str) {
        return (RemoteCheckOutFailureReasonCode) Enum.valueOf(RemoteCheckOutFailureReasonCode.class, str);
    }

    public static RemoteCheckOutFailureReasonCode[] values() {
        return (RemoteCheckOutFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
