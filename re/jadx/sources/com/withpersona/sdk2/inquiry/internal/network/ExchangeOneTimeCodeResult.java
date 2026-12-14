package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.shared.inquiry_session.InquirySessionConfig;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryApiHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeCodeResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeCodeResult$Error;", "Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeCodeResult$Success;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ExchangeOneTimeCodeResult {

    /* JADX INFO: compiled from: InquiryApiHelper.kt */
    public static final class Error extends ExchangeOneTimeCodeResult {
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
    public static final class Success extends ExchangeOneTimeCodeResult {
        public final String inquiryId;
        public final InquirySessionConfig inquirySessionConfig;
        public final String sessionToken;
        public final String trackingEventsUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(InquirySessionConfig inquirySessionConfig, String inquiryId, String str, String str2) {
            super(0);
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            this.inquiryId = inquiryId;
            this.sessionToken = str;
            this.inquirySessionConfig = inquirySessionConfig;
            this.trackingEventsUrl = str2;
        }

        public static Success copy$default(Success success, String inquiryId, String str, InquirySessionConfig inquirySessionConfig, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inquiryId = success.inquiryId;
            }
            if ((i2 & 2) != 0) {
                str = success.sessionToken;
            }
            if ((i2 & 4) != 0) {
                inquirySessionConfig = success.inquirySessionConfig;
            }
            if ((i2 & 8) != 0) {
                str2 = success.trackingEventsUrl;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            return new Success(inquirySessionConfig, inquiryId, str, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return Intrinsics.areEqual(this.inquiryId, success.inquiryId) && Intrinsics.areEqual(this.sessionToken, success.sessionToken) && Intrinsics.areEqual(this.inquirySessionConfig, success.inquirySessionConfig) && Intrinsics.areEqual(this.trackingEventsUrl, success.trackingEventsUrl);
        }

        public final int hashCode() {
            int iHashCode = this.inquiryId.hashCode() * 31;
            String str = this.sessionToken;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            InquirySessionConfig inquirySessionConfig = this.inquirySessionConfig;
            int iHashCode3 = (iHashCode2 + (inquirySessionConfig == null ? 0 : inquirySessionConfig.hashCode())) * 31;
            String str2 = this.trackingEventsUrl;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Success(inquiryId=", this.inquiryId, ", sessionToken=", this.sessionToken, ", inquirySessionConfig=");
            sbM.append(this.inquirySessionConfig);
            sbM.append(", trackingEventsUrl=");
            sbM.append(this.trackingEventsUrl);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    private ExchangeOneTimeCodeResult() {
    }

    public /* synthetic */ ExchangeOneTimeCodeResult(int i2) {
        this();
    }
}
