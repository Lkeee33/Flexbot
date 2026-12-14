package com.withpersona.sdk2.inquiry.internal.network;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.shared.inquiry_session.InquirySessionConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryApiHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionResult$Error;", "Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionResult$Success;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CreateInquirySessionResult {

    /* JADX INFO: compiled from: InquiryApiHelper.kt */
    public static final class Error extends CreateInquirySessionResult {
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
    public static final class Success extends CreateInquirySessionResult {
        public final InquirySessionConfig inquirySessionConfig;
        public final String sessionToken;
        public final String trackingEventsUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String sessionToken, String str, InquirySessionConfig inquirySessionConfig) {
            super(0);
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
            this.sessionToken = sessionToken;
            this.inquirySessionConfig = inquirySessionConfig;
            this.trackingEventsUrl = str;
        }

        public static Success copy$default(Success success, String sessionToken, InquirySessionConfig inquirySessionConfig, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sessionToken = success.sessionToken;
            }
            if ((i2 & 2) != 0) {
                inquirySessionConfig = success.inquirySessionConfig;
            }
            if ((i2 & 4) != 0) {
                str = success.trackingEventsUrl;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
            return new Success(sessionToken, str, inquirySessionConfig);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return Intrinsics.areEqual(this.sessionToken, success.sessionToken) && Intrinsics.areEqual(this.inquirySessionConfig, success.inquirySessionConfig) && Intrinsics.areEqual(this.trackingEventsUrl, success.trackingEventsUrl);
        }

        public final int hashCode() {
            int iHashCode = (this.inquirySessionConfig.hashCode() + (this.sessionToken.hashCode() * 31)) * 31;
            String str = this.trackingEventsUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Success(sessionToken=");
            sb.append(this.sessionToken);
            sb.append(", inquirySessionConfig=");
            sb.append(this.inquirySessionConfig);
            sb.append(", trackingEventsUrl=");
            return G$$ExternalSyntheticOutline0.m(sb, this.trackingEventsUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private CreateInquirySessionResult() {
    }

    public /* synthetic */ CreateInquirySessionResult(int i2) {
        this();
    }
}
