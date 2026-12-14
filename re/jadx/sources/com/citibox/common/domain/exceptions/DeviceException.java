package com.citibox.common.domain.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceExceptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\r\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/citibox/common/domain/exceptions/DeviceException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/citibox/common/domain/exceptions/APIErrorCode;", "cbCode", "Lcom/citibox/common/domain/exceptions/APIErrorCode;", "getCbCode", "()Lcom/citibox/common/domain/exceptions/APIErrorCode;", "", "cbMessage", "Ljava/lang/String;", "getCbMessage", "()Ljava/lang/String;", "InvalidDeviceModel", "StatusFailed", "Lcom/citibox/common/domain/exceptions/DeviceException$InvalidDeviceModel;", "Lcom/citibox/common/domain/exceptions/DeviceException$StatusFailed;", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class DeviceException extends RuntimeException {
    public final APIErrorCode cbCode;
    public final String cbMessage;

    /* JADX INFO: compiled from: DeviceExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/common/domain/exceptions/DeviceException$InvalidDeviceModel;", "Lcom/citibox/common/domain/exceptions/DeviceException;", "cbCode", "Lcom/citibox/common/domain/exceptions/APIErrorCode;", "apiMessage", "", "(Lcom/citibox/common/domain/exceptions/APIErrorCode;Ljava/lang/String;)V", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvalidDeviceModel extends DeviceException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidDeviceModel(APIErrorCode cbCode, String str) {
            super(cbCode, str, null);
            Intrinsics.checkNotNullParameter(cbCode, "cbCode");
        }

        public /* synthetic */ InvalidDeviceModel(APIErrorCode aPIErrorCode, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(aPIErrorCode, (i2 & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: DeviceExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/common/domain/exceptions/DeviceException$StatusFailed;", "Lcom/citibox/common/domain/exceptions/DeviceException;", "cbCode", "Lcom/citibox/common/domain/exceptions/APIErrorCode;", "apiMessage", "", "(Lcom/citibox/common/domain/exceptions/APIErrorCode;Ljava/lang/String;)V", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StatusFailed extends DeviceException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusFailed(APIErrorCode cbCode, String str) {
            super(cbCode, str, null);
            Intrinsics.checkNotNullParameter(cbCode, "cbCode");
        }

        public /* synthetic */ StatusFailed(APIErrorCode aPIErrorCode, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(aPIErrorCode, (i2 & 2) != 0 ? null : str);
        }
    }

    public DeviceException(APIErrorCode aPIErrorCode, String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("cbCode: " + aPIErrorCode + "; apiMessage: " + str);
        this.cbCode = aPIErrorCode;
        this.cbMessage = str;
    }

    public final APIErrorCode getCbCode() {
        return this.cbCode;
    }

    public final String getCbMessage() {
        return this.cbMessage;
    }
}
