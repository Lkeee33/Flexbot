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
public final class GeneratePackagePickUpSequenceFailureReasonCode {
    private static final /* synthetic */ GeneratePackagePickUpSequenceFailureReasonCode[] $VALUES;
    public static final GeneratePackagePickUpSequenceFailureReasonCode INVALID_REQUEST;
    public static final GeneratePackagePickUpSequenceFailureReasonCode NO_ACTIVE_SESSION;
    public static final GeneratePackagePickUpSequenceFailureReasonCode ODIN_ERROR;
    private final RetryableNature retryableNature;

    private static /* synthetic */ GeneratePackagePickUpSequenceFailureReasonCode[] $values() {
        return new GeneratePackagePickUpSequenceFailureReasonCode[]{ODIN_ERROR, NO_ACTIVE_SESSION, INVALID_REQUEST};
    }

    static {
        RetryableNature retryableNature = RetryableNature.NON_RETRYABLE;
        ODIN_ERROR = new GeneratePackagePickUpSequenceFailureReasonCode("ODIN_ERROR", 0, retryableNature);
        NO_ACTIVE_SESSION = new GeneratePackagePickUpSequenceFailureReasonCode("NO_ACTIVE_SESSION", 1, RetryableNature.RETRYABLE_WITH_CONTEXT);
        INVALID_REQUEST = new GeneratePackagePickUpSequenceFailureReasonCode("INVALID_REQUEST", 2, retryableNature);
        $VALUES = $values();
    }

    private GeneratePackagePickUpSequenceFailureReasonCode(String str, int i2, RetryableNature retryableNature) {
        super(str, i2);
        this.retryableNature = retryableNature;
    }

    public static GeneratePackagePickUpSequenceFailureReasonCode valueOf(String str) {
        return (GeneratePackagePickUpSequenceFailureReasonCode) Enum.valueOf(GeneratePackagePickUpSequenceFailureReasonCode.class, str);
    }

    public static GeneratePackagePickUpSequenceFailureReasonCode[] values() {
        return (GeneratePackagePickUpSequenceFailureReasonCode[]) $VALUES.clone();
    }

    public RetryableNature getRetryableNature() {
        return this.retryableNature;
    }
}
