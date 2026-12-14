package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryApiHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityResult$Error;", "Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityResult$Success;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VerifyDeviceIntegrityResult {

    /* JADX INFO: compiled from: InquiryApiHelper.kt */
    public static final class Error extends VerifyDeviceIntegrityResult {
        public final InternalErrorInfo cause;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(InternalErrorInfo cause) {
            super(0);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        public static Error copy$default(Error error, InternalErrorInfo cause, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cause = error.cause;
            }
            error.getClass();
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Error(cause);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.cause, ((Error) obj).cause);
        }

        public final int hashCode() {
            return this.cause.hashCode();
        }

        public final String toString() {
            return "Error(cause=" + this.cause + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InquiryApiHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityResult$Success;", "Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityResult;", "<init>", "()V", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Success extends VerifyDeviceIntegrityResult {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Success);
        }

        public final int hashCode() {
            return -888968121;
        }

        public final String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }

    private VerifyDeviceIntegrityResult() {
    }

    public /* synthetic */ VerifyDeviceIntegrityResult(int i2) {
        this();
    }
}
