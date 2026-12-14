package aws.sdk.kotlin.runtime.auth.credentials;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonCredentialsDeserializer.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/JsonCredentialsResponse;", "", "<init>", "()V", "SessionCredentials", "Error", "Laws/sdk/kotlin/runtime/auth/credentials/JsonCredentialsResponse$Error;", "Laws/sdk/kotlin/runtime/auth/credentials/JsonCredentialsResponse$SessionCredentials;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JsonCredentialsResponse {

    /* JADX INFO: compiled from: JsonCredentialsDeserializer.kt */
    public static final class Error extends JsonCredentialsResponse {
        public final String code;
        public final String message;

        public Error(String str, String str2) {
            super(0);
            this.code = str;
            this.message = str2;
        }

        public static Error copy$default(Error error, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.code;
            }
            if ((i2 & 2) != 0) {
                str2 = error.message;
            }
            error.getClass();
            return new Error(str, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return Intrinsics.areEqual(this.code, error.code) && Intrinsics.areEqual(this.message, error.message);
        }

        public final int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Error(code=");
            sb.append(this.code);
            sb.append(", message=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.message, sb);
        }
    }

    /* JADX INFO: compiled from: JsonCredentialsDeserializer.kt */
    public static final class SessionCredentials extends JsonCredentialsResponse {
        public final String accessKeyId;
        public final String accountId;
        public final Instant expiration;
        public final String secretAccessKey;
        public final String sessionToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionCredentials(String accessKeyId, String secretAccessKey, String sessionToken, Instant instant, String str) {
            super(0);
            Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
            Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            this.accessKeyId = accessKeyId;
            this.secretAccessKey = secretAccessKey;
            this.sessionToken = sessionToken;
            this.expiration = instant;
            this.accountId = str;
        }

        public static SessionCredentials copy$default(SessionCredentials sessionCredentials, String accessKeyId, String secretAccessKey, String sessionToken, Instant instant, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                accessKeyId = sessionCredentials.accessKeyId;
            }
            if ((i2 & 2) != 0) {
                secretAccessKey = sessionCredentials.secretAccessKey;
            }
            if ((i2 & 4) != 0) {
                sessionToken = sessionCredentials.sessionToken;
            }
            if ((i2 & 8) != 0) {
                instant = sessionCredentials.expiration;
            }
            if ((i2 & 16) != 0) {
                str = sessionCredentials.accountId;
            }
            String str2 = str;
            sessionCredentials.getClass();
            Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
            Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            String str3 = sessionToken;
            return new SessionCredentials(accessKeyId, secretAccessKey, str3, instant, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionCredentials)) {
                return false;
            }
            SessionCredentials sessionCredentials = (SessionCredentials) obj;
            return Intrinsics.areEqual(this.accessKeyId, sessionCredentials.accessKeyId) && Intrinsics.areEqual(this.secretAccessKey, sessionCredentials.secretAccessKey) && Intrinsics.areEqual(this.sessionToken, sessionCredentials.sessionToken) && Intrinsics.areEqual(this.expiration, sessionCredentials.expiration) && Intrinsics.areEqual(this.accountId, sessionCredentials.accountId);
        }

        public final int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessKeyId.hashCode() * 31, 31, this.secretAccessKey), 31, this.sessionToken);
            Instant instant = this.expiration;
            int iHashCode = (iM + (instant == null ? 0 : instant.value.hashCode())) * 31;
            String str = this.accountId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SessionCredentials(accessKeyId=");
            sb.append(this.accessKeyId);
            sb.append(", secretAccessKey=");
            sb.append(this.secretAccessKey);
            sb.append(", sessionToken=");
            sb.append(this.sessionToken);
            sb.append(", expiration=");
            sb.append(this.expiration);
            sb.append(", accountId=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.accountId, sb);
        }
    }

    private JsonCredentialsResponse() {
    }

    public /* synthetic */ JsonCredentialsResponse(int i2) {
        this();
    }
}
