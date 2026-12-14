package com.amazon.rabbit.doorstepservices.business.otp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OTPStateMachineWorkflowResult.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/otp/OTPResult;", "", "<init>", "(Ljava/lang/String;I)V", "PASSWORD_VALIDATION_SUCCEEDED", "PASSWORD_VALIDATION_FAILED", "PASSWORD_VALIDATION_BYPASSED", "PASSWORD_VALIDATION_DISABLED", "PASSWORD_NOT_AVAILABLE", "PIN_VALIDATION_SUCCEEDED", "PIN_VALIDATION_FAILED", "PIN_VALIDATION_DISABLED", "PIN_VALIDATION_BYPASSED", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OTPResult {
    PASSWORD_VALIDATION_SUCCEEDED,
    PASSWORD_VALIDATION_FAILED,
    PASSWORD_VALIDATION_BYPASSED,
    PASSWORD_VALIDATION_DISABLED,
    PASSWORD_NOT_AVAILABLE,
    PIN_VALIDATION_SUCCEEDED,
    PIN_VALIDATION_FAILED,
    PIN_VALIDATION_DISABLED,
    PIN_VALIDATION_BYPASSED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<OTPResult> getEntries() {
        return $ENTRIES;
    }
}
