package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.shared.inquiry_session.InquirySessionConfig;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryApiHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface RedeemRelaySessionResult {

    /* JADX INFO: compiled from: InquiryApiHelper.kt */
    public static final class Error implements RedeemRelaySessionResult {
        public final InternalErrorInfo cause;

        public Error(InternalErrorInfo cause) {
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
    public static final class Success implements RedeemRelaySessionResult {
        public final String inquiryId;
        public final InquirySessionConfig inquirySessionConfig;
        public final String sessionToken;

        public Success(String inquiryId, String str, InquirySessionConfig inquirySessionConfig) {
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            this.inquiryId = inquiryId;
            this.sessionToken = str;
            this.inquirySessionConfig = inquirySessionConfig;
        }

        public static Success copy$default(Success success, String inquiryId, String str, InquirySessionConfig inquirySessionConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inquiryId = success.inquiryId;
            }
            if ((i2 & 2) != 0) {
                str = success.sessionToken;
            }
            if ((i2 & 4) != 0) {
                inquirySessionConfig = success.inquirySessionConfig;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            return new Success(inquiryId, str, inquirySessionConfig);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return Intrinsics.areEqual(this.inquiryId, success.inquiryId) && Intrinsics.areEqual(this.sessionToken, success.sessionToken) && Intrinsics.areEqual(this.inquirySessionConfig, success.inquirySessionConfig);
        }

        public final int hashCode() {
            int iHashCode = this.inquiryId.hashCode() * 31;
            String str = this.sessionToken;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            InquirySessionConfig inquirySessionConfig = this.inquirySessionConfig;
            return iHashCode2 + (inquirySessionConfig != null ? inquirySessionConfig.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Success(inquiryId=", this.inquiryId, ", sessionToken=", this.sessionToken, ", inquirySessionConfig=");
            sbM.append(this.inquirySessionConfig);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }
}
