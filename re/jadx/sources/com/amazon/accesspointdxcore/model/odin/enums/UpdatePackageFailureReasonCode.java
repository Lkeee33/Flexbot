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
public final class UpdatePackageFailureReasonCode {
    private static final /* synthetic */ UpdatePackageFailureReasonCode[] $VALUES;
    public static final UpdatePackageFailureReasonCode INVALID_REQUEST;
    public static final UpdatePackageFailureReasonCode INVALID_SESSION;
    public static final UpdatePackageFailureReasonCode ODIN_ERROR;
    private final RetryableNature retryableNature;

    private static /* synthetic */ UpdatePackageFailureReasonCode[] $values() {
        return new UpdatePackageFailureReasonCode[]{ODIN_ERROR, INVALID_REQUEST, INVALID_SESSION};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        ODIN_ERROR = new UpdatePackageFailureReasonCode("ODIN_ERROR", 0, retryableNature);
        INVALID_REQUEST = new UpdatePackageFailureReasonCode("INVALID_REQUEST", 1, retryableNature);
        INVALID_SESSION = new UpdatePackageFailureReasonCode("INVALID_SESSION", 2, RetryableNature.RETRYABLE_WITH_CONTEXT);
        $VALUES = $values();
    }

    private UpdatePackageFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static UpdatePackageFailureReasonCode valueOf(String str) {
        return (UpdatePackageFailureReasonCode) Enum.valueOf(UpdatePackageFailureReasonCode.class, str);
    }

    public static UpdatePackageFailureReasonCode[] values() {
        return (UpdatePackageFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
